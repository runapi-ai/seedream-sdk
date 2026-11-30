package ai.runapi.seedream.types;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Parameters for text to image operations. */
public final class TextToImageParams {
  private final String model;
  private final String prompt;
  private final String aspectRatio;
  private final String outputQuality;
  private final String outputFormat;
  private final String outputResolution;
  private final Integer outputCount;
  private final Integer seed;
  private final Boolean enableSafetyChecker;
  private final String background;
  private final String callbackUrl;

  private TextToImageParams(Builder builder) {
    this.model = builder.model;
    this.prompt = builder.prompt;
    this.aspectRatio = builder.aspectRatio;
    this.outputQuality = builder.outputQuality;
    this.outputFormat = builder.outputFormat;
    this.outputResolution = builder.outputResolution;
    this.outputCount = builder.outputCount;
    this.seed = builder.seed;
    this.enableSafetyChecker = builder.enableSafetyChecker;
    this.background = builder.background;
    this.callbackUrl = builder.callbackUrl;
  }

  /** Creates a new TextToImageParams builder. */
  public static Builder builder() {
    return new Builder();
  }

  /** Returns the RunAPI action key for this request. */
  public String action() {
    return "seedream/text-to-image";
  }

  /** Converts these parameters to the JSON request body shape. */
  public Map<String, Object> toMap() {
    Map<String, Object> raw = new LinkedHashMap<String, Object>();
    raw.put("model", SeedreamParamUtils.wireValue(model));
    raw.put("prompt", SeedreamParamUtils.wireValue(prompt));
    raw.put("aspect_ratio", SeedreamParamUtils.wireValue(aspectRatio));
    raw.put("output_quality", SeedreamParamUtils.wireValue(outputQuality));
    raw.put("output_format", SeedreamParamUtils.wireValue(outputFormat));
    raw.put("output_resolution", SeedreamParamUtils.wireValue(outputResolution));
    raw.put("output_count", SeedreamParamUtils.wireValue(outputCount));
    raw.put("seed", SeedreamParamUtils.wireValue(seed));
    raw.put("enable_safety_checker", SeedreamParamUtils.wireValue(enableSafetyChecker));
    raw.put("background", SeedreamParamUtils.wireValue(background));
    raw.put("callback_url", SeedreamParamUtils.wireValue(callbackUrl));
    return SeedreamParamUtils.compact(raw);
  }



  /** Builder for {@link TextToImageParams}. */
  public static final class Builder {
    private String model;
    private String prompt;
    private String aspectRatio;
    private String outputQuality;
    private String outputFormat;
    private String outputResolution;
    private Integer outputCount;
    private Integer seed;
    private Boolean enableSafetyChecker;
    private String background;
    private String callbackUrl;

    private Builder() {}

    /** Sets the model slug using a typed model value. */
    public Builder model(TextToImageModel value) {
      this.model = java.util.Objects.requireNonNull(value, "model").value();
      return this;
    }

    /** Sets the model slug using a string value. */
    public Builder model(String value) {
      this.model = value;
      return this;
    }


    /** Sets the text prompt. */
    public Builder prompt(String value) {
      this.prompt = value;
      return this;
    }

    /** Sets the output aspect ratio. */
    public Builder aspectRatio(String value) {
      this.aspectRatio = value;
      return this;
    }

    /** Sets the output quality. */
    public Builder outputQuality(String value) {
      this.outputQuality = value;
      return this;
    }

    /** Sets the output image format for Seedream 5 Lite, 5 Pro, and 5.5 (default: png). */
    public Builder outputFormat(String value) {
      this.outputFormat = value;
      return this;
    }

    /** Sets the output resolution. */
    public Builder outputResolution(String value) {
      this.outputResolution = value;
      return this;
    }

    /** Sets the number of generated outputs. */
    public Builder outputCount(int value) {
      this.outputCount = value;
      return this;
    }

    /** Sets the random seed. */
    public Builder seed(int value) {
      this.seed = value;
      return this;
    }

    /** Sets the content safety checker toggle. */
    public Builder enableSafetyChecker(boolean value) {
      this.enableSafetyChecker = value;
      return this;
    }

    /** Sets the Seedream 5.5 background mode: auto, transparent, or opaque. */
    public Builder background(String value) {
      this.background = value;
      return this;
    }

    /** Sets the webhook URL for task completion notifications. */
    public Builder callbackUrl(String value) {
      this.callbackUrl = value;
      return this;
    }

    /** Builds immutable text to image parameters. */
    public TextToImageParams build() {
      return new TextToImageParams(this);
    }
  }
}
