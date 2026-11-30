package seedream

import "github.com/runapi-ai/core-sdk/go/core"

// SeedreamModel constrains the model parameter to valid Seedream variants.
type SeedreamModel string

// AspectRatio constrains the output aspect ratio to accepted values.
type AspectRatio string

// OutputQuality constrains the quality preset for Seedream 4.5, 5-Lite, and 5 Pro models.
type OutputQuality string

// OutputFormat constrains the image format for Seedream 5-Lite, 5 Pro, and 5.5 models.
type OutputFormat string

// Background constrains the Seedream 5 Pro edit and 5.5 background modes.
type Background string

// V4OutputResolution constrains the output resolution tier for Seedream V4 and 5.5 models.
type V4OutputResolution string

// LayerDecompositionSize constrains the requested output resolution tier.
type LayerDecompositionSize string

// TaskStatus represents the lifecycle state of an async task.
type TaskStatus string

const (
	// Model45TextToImage is Seedream 4.5 text-to-image generation.
	Model45TextToImage SeedreamModel = "seedream-4.5-text-to-image"
	// Model45Edit is Seedream 4.5 image editing.
	Model45Edit SeedreamModel = "seedream-4.5-edit"
	// Model5LiteT2I is Seedream 5 Lite text-to-image, a lightweight faster variant.
	Model5LiteT2I SeedreamModel = "seedream-5-lite-text-to-image"
	// Model5LiteEdit is Seedream 5 Lite image editing.
	Model5LiteEdit SeedreamModel = "seedream-5-lite-edit"
	// Model5ProT2I is Seedream 5 Pro text-to-image generation.
	Model5ProT2I SeedreamModel = "seedream-5-pro-text-to-image"
	// Model5ProEdit is Seedream 5 Pro image editing.
	Model5ProEdit SeedreamModel = "seedream-5-pro-edit"
	// ModelV4TextToImage is Seedream V4 text-to-image with seed and multi-output support.
	ModelV4TextToImage SeedreamModel = "seedream-v4-text-to-image"
	// ModelV4Edit is Seedream V4 image editing with seed and multi-output support.
	ModelV4Edit SeedreamModel = "seedream-v4-edit"
	// Model5ProLayerDecomposition separates one image into independent layers.
	Model5ProLayerDecomposition SeedreamModel = "seedream-5-pro-layer-decomposition"
	Model55TextToImage          SeedreamModel = "seedream-5.5-text-to-image"
	Model55Edit                 SeedreamModel = "seedream-5.5-edit"
	Model55LayerDecomposition   SeedreamModel = "seedream-5.5-layer-decomposition"
)

// TextToImageParams configures a generation request. AspectRatio and OutputQuality
// are required for 4.5, 5-Lite, and 5 Pro models but optional for V4, which uses
// OutputResolution instead.
type TextToImageParams struct {
	Model               SeedreamModel      `json:"model" help:"required; model slug"`
	Prompt              string             `json:"prompt" help:"required; 4.5 models allow 1-3000 chars, 5-lite models allow 4-2995 chars, 5 Pro models allow 4-5000 chars, 5.5 models allow 5-5000 chars, v4 models allow 1-5000 chars"`
	AspectRatio         AspectRatio        `json:"aspect_ratio,omitempty" help:"required for 4.5/5-lite/5 Pro/5.5; optional for v4; output aspect ratio"`
	OutputQuality       OutputQuality      `json:"output_quality,omitempty" help:"required for 4.5/5-lite/5 Pro only; output quality preset"`
	OutputFormat        OutputFormat       `json:"output_format,omitempty" help:"optional for 5-lite/5 Pro/5.5; output image format. Default: png"`
	Background          Background         `json:"background,omitempty" help:"optional for 5.5; auto/transparent/opaque. Default: auto; transparent requires output_format png"`
	OutputResolution    V4OutputResolution `json:"output_resolution,omitempty" help:"optional; v4 uses 1k/2k/4k (default 1k); 5.5 uses 1k/1.5k/2k (default 2k)"`
	OutputCount         *int               `json:"output_count,omitempty" help:"optional for v4; number of generated images. Default: 1"`
	Seed                *int               `json:"seed,omitempty" help:"optional for v4; integer seed for reproducibility, up to 1000000"`
	EnableSafetyChecker *bool              `json:"enable_safety_checker,omitempty" help:"optional; content safety check toggle"`
	CallbackURL         string             `json:"callback_url,omitempty" help:"optional; webhook URL"`
}

// EditImageParams configures an editing request. The same model-dependent field
// requirements as TextToImageParams apply, plus SourceImageURLs is required.
type EditImageParams struct {
	Model               SeedreamModel      `json:"model" help:"required; model slug"`
	Prompt              string             `json:"prompt" help:"required; 4.5 models allow 1-3000 chars, 5-lite models allow 4-2995 chars, 5 Pro models allow 4-5000 chars, 5.5 models allow 5-5000 chars, v4 models allow 1-5000 chars"`
	AspectRatio         AspectRatio        `json:"aspect_ratio,omitempty" help:"required for 4.5/5-lite/5 Pro; optional for v4 and 5.5; 5.5 also accepts auto (default auto)"`
	OutputQuality       OutputQuality      `json:"output_quality,omitempty" help:"required for 4.5/5-lite/5 Pro only; output quality preset"`
	OutputFormat        OutputFormat       `json:"output_format,omitempty" help:"optional for 5-lite/5 Pro/5.5; output image format. Default: png"`
	SourceImageURLs     []string           `json:"source_image_urls" help:"required; source image URLs. 5 Pro/5.5/v4 edit allow up to 10 URLs, 4.5/5-lite edit allow up to 14"`
	Background          Background         `json:"background,omitempty" help:"optional; 5.5 uses auto/transparent/opaque (default auto), transparent requires output_format png; 5 Pro transparent requires exactly one PNG source with an alpha channel"`
	OutputResolution    V4OutputResolution `json:"output_resolution,omitempty" help:"optional; v4 uses 1k/2k/4k (default 1k); 5.5 uses 1k/1.5k/2k (default 2k)"`
	OutputCount         *int               `json:"output_count,omitempty" help:"optional for v4; number of generated images. Default: 1"`
	Seed                *int               `json:"seed,omitempty" help:"optional for v4; integer seed for reproducibility, up to 1000000"`
	EnableSafetyChecker *bool              `json:"enable_safety_checker,omitempty" help:"optional; content safety check toggle"`
	CallbackURL         string             `json:"callback_url,omitempty" help:"optional; webhook URL"`
}

// DecomposeLayersParams configures a layer decomposition request.
type DecomposeLayersParams struct {
	Model           SeedreamModel          `json:"model" help:"required; model slug"`
	ImageURL        string                 `json:"image_url" help:"required; source image URL"`
	Prompt          string                 `json:"prompt,omitempty" help:"optional; layer separation guidance, up to 5000 characters for 5 Pro, 2000 for 5.5"`
	Size            LayerDecompositionSize `json:"size,omitempty" help:"optional; output resolution tier. Default: auto"`
	OutputFormat    OutputFormat           `json:"output_format,omitempty" help:"optional; base image format. Default: jpeg for 5 Pro, png for 5.5"`
	MaxImages       *int                   `json:"max_images,omitempty" help:"optional for 5.5; maximum output images including base image, 2-100. Default: 30"`
	TextRecognition *bool                  `json:"text_recognition,omitempty" help:"optional for 5.5; recognize text in layers. Default: false"`
	CallbackURL     string                 `json:"callback_url,omitempty" help:"optional; webhook URL"`
}

// AsyncTaskResponse implements core.TaskResponse for async task polling.
type AsyncTaskResponse struct {
	Usage  *core.TaskUsage `json:"usage,omitempty"`
	ID     string          `json:"id"`
	Status TaskStatus      `json:"status"`
	Error  string          `json:"error,omitempty"`
}

func (r AsyncTaskResponse) GetID() string     { return r.ID }
func (r AsyncTaskResponse) GetStatus() string { return string(r.Status) }
func (r AsyncTaskResponse) GetError() string  { return r.Error }

// Image holds a CDN URL for a generated image.
type Image struct {
	URL string `json:"url"`
}

// TextToImageResponse contains the generated images from a text-to-image task.
type TextToImageResponse struct {
	AsyncTaskResponse
	Images []Image `json:"images,omitempty"`
}

// EditImageResponse is an alias for TextToImageResponse since edits return the same shape.
type EditImageResponse = TextToImageResponse

// Layer holds a decomposed layer with its position and metadata.
type Layer struct {
	URL         string       `json:"url"`
	ZIndex      int          `json:"z_index"`
	BoundingBox *BoundingBox `json:"bounding_box,omitempty"`
	Name        string       `json:"name,omitempty"`
	Description string       `json:"description,omitempty"`
}

// BoundingBox describes a layer's position within the base image.
type BoundingBox struct {
	Absolute   []int `json:"absolute,omitempty"`
	Normalized []int `json:"normalized,omitempty"`
}

// DecomposeLayersResponse contains the base image and independent layers.
type DecomposeLayersResponse struct {
	AsyncTaskResponse
	BaseImage *Image  `json:"base_image,omitempty"`
	Layers    []Layer `json:"layers,omitempty"`
}
