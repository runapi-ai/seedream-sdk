import { describe, expect, it, vi } from 'vitest';
import type { HttpClient } from '@runapi.ai/core';
import { TextToImage } from '../../src/resources/text-to-image';
import { EditImage } from '../../src/resources/edit-image';
import { DecomposeLayers } from '../../src/resources/decompose-layers';

describe('Seedream 5.5', () => {
  it('sends all three public request contracts without output_quality', async () => {
    const request = vi.fn().mockResolvedValue({ id: 'task-55' });
    const http: HttpClient = { request };
    await new TextToImage(http).create({
      model: 'seedream-5.5-text-to-image', prompt: 'A glass teapot', aspect_ratio: '1:1',
      output_resolution: '1.5k', output_format: 'png', background: 'transparent',
    });
    await new EditImage(http).create({
      model: 'seedream-5.5-edit', prompt: 'Restyle the teapot',
      source_image_urls: ['https://cdn.runapi.ai/public/samples/image.jpg'],
      aspect_ratio: 'auto', output_resolution: '2k', background: 'opaque',
    });
    await new DecomposeLayers(http).create({
      model: 'seedream-5.5-layer-decomposition', image_url: 'https://cdn.runapi.ai/public/samples/image.jpg',
      size: '1.5K', max_images: 100, text_recognition: false,
    });
    expect(request).toHaveBeenNthCalledWith(1, 'POST', '/api/v1/seedream/text_to_image', {
      body: { model: 'seedream-5.5-text-to-image', prompt: 'A glass teapot', aspect_ratio: '1:1',
        output_resolution: '1.5k', output_format: 'png', background: 'transparent' },
    });
    expect(request).toHaveBeenNthCalledWith(2, 'POST', '/api/v1/seedream/edit_image', {
      body: { model: 'seedream-5.5-edit', prompt: 'Restyle the teapot',
        source_image_urls: ['https://cdn.runapi.ai/public/samples/image.jpg'],
        aspect_ratio: 'auto', output_resolution: '2k', background: 'opaque' },
    });
    expect(request).toHaveBeenNthCalledWith(3, 'POST', '/api/v1/seedream/decompose_layers', {
      body: { model: 'seedream-5.5-layer-decomposition', image_url: 'https://cdn.runapi.ai/public/samples/image.jpg',
        size: '1.5K', max_images: 100, text_recognition: false },
    });
  });
});
