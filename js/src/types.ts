import type { AsyncTaskStatus, TaskResponse } from '@runapi.ai/core';

/** Union of all Seedream model identifiers across text-to-image and edit endpoints. */
export type SeedreamModel =
  | 'seedream-4.5-text-to-image'
  | 'seedream-4.5-edit'
  | 'seedream-5-lite-text-to-image'
  | 'seedream-5-lite-edit'
  | 'seedream-5-pro-text-to-image'
  | 'seedream-5-pro-edit'
  | 'seedream-5-pro-layer-decomposition'
  | 'seedream-5.5-text-to-image'
  | 'seedream-5.5-edit'
  | 'seedream-5.5-layer-decomposition'
  | 'seedream-v4-text-to-image'
  | 'seedream-v4-edit';

/** Models accepted by the text-to-image endpoint. */
export type TextToImageModel =
  | 'seedream-5.5-text-to-image'
  | 'seedream-4.5-text-to-image'
  | 'seedream-5-lite-text-to-image'
  | 'seedream-5-pro-text-to-image'
  | 'seedream-v4-text-to-image';

/** Models accepted by the edit-image endpoint. */
export type EditImageModel =
  | 'seedream-5.5-edit'
  | 'seedream-4.5-edit'
  | 'seedream-5-lite-edit'
  | 'seedream-5-pro-edit'
  | 'seedream-v4-edit';

export type DecomposeLayersModel = 'seedream-5-pro-layer-decomposition' | 'seedream-5.5-layer-decomposition';

export type AspectRatio = '1:1' | '4:3' | '3:4' | '16:9' | '9:16' | '2:3' | '3:2' | '21:9';
/** Quality preset for 4.5, 5-Lite, and 5 Pro models. */
export type OutputQuality = 'basic' | 'high';
/** Output image format for 5-Lite and 5 Pro models. */
export type OutputFormat = 'png' | 'jpeg';
export type Background = 'transparent';
/** Pixel resolution tier for V4 models. */
export type V4OutputResolution = '1k' | '2k' | '4k';

/**
 * Shared parameters for 4.5, 5-Lite, and 5 Pro models.
 * Both `aspect_ratio` and `output_quality` are required for these model families.
 */
interface ImageGenerationBaseParams {
  prompt: string;
  aspect_ratio: AspectRatio;
  output_quality: OutputQuality;
  /** Toggle content safety filtering. */
  enable_safety_checker?: boolean;
  callback_url?: string;
}

/**
 * Shared parameters for V4 models.
 * Uses `output_resolution` instead of `output_quality`, and supports
 * reproducible generation via `seed` and batch output via `output_count`.
 */
interface V4GenerationBaseParams {
  prompt: string;
  aspect_ratio?: AspectRatio;
  /** Output resolution tier (default: "1k"). */
  output_resolution?: V4OutputResolution;
  /** Number of images to generate (default: 1). */
  output_count?: number;
  /** Fixed seed for reproducible generation. */
  seed?: number;
  /** Toggle content safety filtering. */
  enable_safety_checker?: boolean;
  callback_url?: string;
}

export interface Generation45TextParams extends ImageGenerationBaseParams {
  model: 'seedream-4.5-text-to-image';
}

export interface Generation45EditImageParams extends ImageGenerationBaseParams {
  model: 'seedream-4.5-edit';
  /** Source image URLs to edit (up to 14 for 4.5 models). */
  source_image_urls: string[];
}

export interface Generation5LiteTextParams extends ImageGenerationBaseParams {
  model: 'seedream-5-lite-text-to-image';
  /** Output image format (default: "png"). */
  output_format?: OutputFormat;
}

export interface Generation5LiteEditParams extends ImageGenerationBaseParams {
  model: 'seedream-5-lite-edit';
  /** Source image URLs to edit (up to 14 for 5-lite models). */
  source_image_urls: string[];
  /** Output image format (default: "png"). */
  output_format?: OutputFormat;
}

export interface Generation5ProTextParams extends ImageGenerationBaseParams {
  model: 'seedream-5-pro-text-to-image';
  /** Output image format (default: "png"). */
  output_format?: OutputFormat;
}

export interface Generation5ProEditParams extends ImageGenerationBaseParams {
  model: 'seedream-5-pro-edit';
  /** Source image URLs to edit (up to 10 for 5 Pro models). */
  source_image_urls: string[];
  /** Output image format (default: "png"). */
  output_format?: OutputFormat;
  /** Keep the transparent background of the source image. Requires exactly one PNG source image with an alpha channel and output_format "png". */
  background?: Background;
}

export interface GenerationV4TextParams extends V4GenerationBaseParams {
  model: 'seedream-v4-text-to-image';
}

export interface GenerationV4EditParams extends V4GenerationBaseParams {
  model: 'seedream-v4-edit';
  /** Source image URLs to edit (up to 10 for V4 models). */
  source_image_urls: string[];
}

type Generation55OutputParams =
  | { background?: 'auto' | 'opaque'; output_format?: OutputFormat }
  | { background: 'transparent'; output_format?: 'png' };

interface Generation55BaseParams {
  /** Prompt of 5-5000 characters. */
  prompt: string;
  /** Output resolution tier (default: "2k"). */
  output_resolution?: '1k' | '1.5k' | '2k';
  enable_safety_checker?: boolean;
  callback_url?: string;
}

export type Generation55TextParams = Generation55BaseParams & Generation55OutputParams & {
  model: 'seedream-5.5-text-to-image';
  aspect_ratio: AspectRatio;
};

export type Generation55EditParams = Generation55BaseParams & Generation55OutputParams & {
  model: 'seedream-5.5-edit';
  aspect_ratio?: AspectRatio | 'auto';
  /** One to ten JPEG, PNG, or WebP source images, each up to 10 MB. */
  source_image_urls: string[];
};

export type TextToImageParams =
  | Generation45TextParams
  | Generation5LiteTextParams
  | Generation5ProTextParams
  | Generation55TextParams
  | GenerationV4TextParams;

export type EditImageParams =
  | Generation45EditImageParams
  | Generation5LiteEditParams
  | Generation5ProEditParams
  | Generation55EditParams
  | GenerationV4EditParams;

interface DecomposeLayersBaseParams {
  image_url: string;
  prompt?: string;
  size?: 'auto' | '1K' | '1.5K' | '2K';
  output_format?: OutputFormat;
  callback_url?: string;
}

export type DecomposeLayersParams = DecomposeLayersBaseParams & (
  | { model: 'seedream-5-pro-layer-decomposition' }
  | {
      model: 'seedream-5.5-layer-decomposition';
      /** Maximum images including the base image, 2-100 (default: 30). */
      max_images?: number;
      text_recognition?: boolean;
    }
);

export interface TaskCreateResponse {
  id: string;
}

/** A generated image with its CDN URL. */
export interface Image {
  url: string;
}

/** Bounding box describing a layer's position within the base image. */
export interface BoundingBox {
  absolute?: number[];
  normalized?: number[];
}

/** A decomposed layer with its position and metadata. */
export interface Layer {
  url: string;
  z_index: number;
  bounding_box?: BoundingBox;
  name?: string;
  description?: string;
}

export interface TextToImageResponse extends TaskResponse {
  id: string;
  status: AsyncTaskStatus;
  images?: Image[];
  error?: string;
  [key: string]: unknown;
}

export type EditImageResponse = TextToImageResponse;

export interface DecomposeLayersResponse extends TaskResponse {
  id: string;
  status: AsyncTaskStatus;
  base_image?: Image;
  layers?: Layer[];
  error?: string;
  [key: string]: unknown;
}

/**
 * Resolved response returned by the `run()` method after polling sees
 * `status: 'completed'`. Narrows the base response so `images` is
 * guaranteed non-optional in user code.
 */
export type CompletedTextToImageResponse = TextToImageResponse & {
  status: 'completed';
  images: Image[];
};

export type CompletedEditImageResponse = EditImageResponse & {
  status: 'completed';
  images: Image[];
};

export type CompletedDecomposeLayersResponse = DecomposeLayersResponse & {
  status: 'completed';
  base_image: Image;
  layers: Layer[];
};
