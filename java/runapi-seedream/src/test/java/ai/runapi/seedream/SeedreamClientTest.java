package ai.runapi.seedream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import ai.runapi.core.RequestOptions;
import ai.runapi.core.errors.ValidationException;
import ai.runapi.core.http.HttpRequest;
import ai.runapi.core.http.HttpResponse;
import ai.runapi.core.http.HttpTransport;
import ai.runapi.core.http.JsonRequestBody;
import ai.runapi.core.json.Json;
import ai.runapi.seedream.types.CompletedTextToImageResponse;
import ai.runapi.seedream.types.TextToImageResponse;
import ai.runapi.seedream.types.CompletedEditImageResponse;
import ai.runapi.seedream.types.CompletedTextToImageResponse;
import ai.runapi.seedream.types.EditImageModel;
import ai.runapi.seedream.types.EditImageParams;
import ai.runapi.seedream.types.EditImageResponse;
import ai.runapi.seedream.types.DecomposeLayersModel;
import ai.runapi.seedream.types.DecomposeLayersParams;
import ai.runapi.seedream.types.DecomposeLayersResponse;
import ai.runapi.seedream.types.TextToImageModel;
import ai.runapi.seedream.types.TextToImageParams;
import ai.runapi.seedream.types.TextToImageResponse;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.ByteArrayOutputStream;
import java.time.Duration;
import java.util.Collections;
import org.junit.jupiter.api.Test;

class SeedreamClientTest {
  @Test
  void seedream55RequestsUsePublicFields() throws Exception {
    CapturingTransport transport = new CapturingTransport("{\"id\":\"task-55\"}");
    SeedreamClient client = SeedreamClient.builder().apiKey("sk-test").transport(transport).build();
    client.textToImage().create(TextToImageParams.builder()
        .model("seedream-5.5-text-to-image").prompt("A glass teapot").aspectRatio("1:1")
        .outputResolution("1.5k").outputFormat("png").background("transparent").build());
    assertEquals("/api/v1/seedream/text_to_image", transport.request.getPath());
    assertEquals(Json.mapper().readTree("{\"model\":\"seedream-5.5-text-to-image\",\"prompt\":\"A glass teapot\",\"aspect_ratio\":\"1:1\",\"output_resolution\":\"1.5k\",\"output_format\":\"png\",\"background\":\"transparent\"}"), bodyJson(transport.request));

    client.editImage().create(EditImageParams.builder()
        .model("seedream-5.5-edit").prompt("Restyle the teapot")
        .sourceImageUrls(java.util.Arrays.asList("https://cdn.runapi.ai/public/samples/image.jpg"))
        .aspectRatio("auto").outputResolution("2k").background("opaque").build());
    assertEquals("/api/v1/seedream/edit_image", transport.request.getPath());
    assertEquals(Json.mapper().readTree("{\"model\":\"seedream-5.5-edit\",\"prompt\":\"Restyle the teapot\",\"source_image_urls\":[\"https://cdn.runapi.ai/public/samples/image.jpg\"],\"aspect_ratio\":\"auto\",\"output_resolution\":\"2k\",\"background\":\"opaque\"}"), bodyJson(transport.request));

    client.decomposeLayers().create(DecomposeLayersParams.builder()
        .model("seedream-5.5-layer-decomposition").imageUrl("https://cdn.runapi.ai/public/samples/image.jpg")
        .size("1.5K").maxImages(100).textRecognition(false).build());
    assertEquals("/api/v1/seedream/decompose_layers", transport.request.getPath());
    assertEquals(Json.mapper().readTree("{\"model\":\"seedream-5.5-layer-decomposition\",\"image_url\":\"https://cdn.runapi.ai/public/samples/image.jpg\",\"size\":\"1.5K\",\"max_images\":100,\"text_recognition\":false}"), bodyJson(transport.request));
  }

  @Test
  void builderCreatesClientAndUniversalResources() {
    SeedreamClient client = SeedreamClient.builder().apiKey("sk-test").build();

    assertNotNull(client.textToImage());
    assertNotNull(client.files());
    assertNotNull(client.account());
    assertNotNull(client.decomposeLayers());
  }

  @Test
  void decomposeLayersCreatesAndGetsExpectedShape() throws Exception {
    CapturingTransport createTransport = new CapturingTransport("{\"id\":\"layers_1\",\"status\":\"processing\"}");
    SeedreamClient createClient = SeedreamClient.builder().apiKey("sk-test").transport(createTransport).build();
    createClient.decomposeLayers().create(
        DecomposeLayersParams.builder()
            .model(DecomposeLayersModel.SEEDREAM_5_PRO_LAYER_DECOMPOSITION)
            .imageUrl("https://cdn.runapi.ai/public/samples/image.jpg")
            .size("1K")
            .outputFormat("png")
            .build());

    assertEquals("POST", createTransport.request.getMethod().name());
    assertEquals("/api/v1/seedream/decompose_layers", createTransport.request.getPath());
    assertEquals("seedream-5-pro-layer-decomposition", bodyJson(createTransport.request).get("model").asText());

    CapturingTransport getTransport = new CapturingTransport(
        "{\"id\":\"layers_1\",\"status\":\"completed\",\"base_image\":{\"url\":\"https://file.runapi.ai/base.jpeg\"},\"layers\":[{\"url\":\"https://file.runapi.ai/layer.png\",\"z_index\":1}],\"usage\":{\"cost\":0.05,\"generated_images\":2}}");
    DecomposeLayersResponse response = SeedreamClient.builder().apiKey("sk-test").transport(getTransport).build()
        .decomposeLayers().get("layers_1");
    assertNotNull(response.getBaseImage());
    assertEquals(1, response.getLayers().size());
    assertEquals(Integer.valueOf(2), response.getUsage().getGeneratedImages());
  }

  @Test
  void openValueClassesSerializeAsScalarStrings() throws Exception {
    String json = Json.mapper().writeValueAsString(new TextToImageModel("seedream-4.5-text-to-image"));

    assertEquals("\"seedream-4.5-text-to-image\"", json);
    assertEquals(new TextToImageModel("seedream-4.5-text-to-image"), Json.mapper().readValue(json, TextToImageModel.class));
  }

  @Test
  void createSendsExpectedRequestShape() throws Exception {
    CapturingTransport transport = new CapturingTransport("{\"id\":\"task_123\",\"status\":\"processing\"}");
    SeedreamClient client = SeedreamClient.builder().apiKey("sk-test").transport(transport).build();

    client.textToImage().create(
        TextToImageParams.builder()
            .model(TextToImageModel.SEEDREAM_4_5_TEXT_TO_IMAGE)
            .prompt("A small red cube on a plain white table, studio product photo")
            .aspectRatio("1:1")
            .outputQuality("basic")
            .build()
    );

    assertEquals("POST", transport.request.getMethod().name());
    assertEquals("/api/v1/seedream/text_to_image", transport.request.getPath());
    JsonNode body = bodyJson(transport.request);
    assertNotNull(body);
  }

  @Test
  void createSendsLiteOutputFormat() throws Exception {
    CapturingTransport transport = new CapturingTransport("{\"id\":\"task_lite\",\"status\":\"processing\"}");
    SeedreamClient client = SeedreamClient.builder().apiKey("sk-test").transport(transport).build();

    client.textToImage().create(
        TextToImageParams.builder()
            .model(TextToImageModel.SEEDREAM_5_LITE_TEXT_TO_IMAGE)
            .prompt("A bright editorial photo of a modern bookstore cafe")
            .aspectRatio("4:3")
            .outputQuality("basic")
            .outputFormat("jpeg")
            .build()
    );

    JsonNode body = bodyJson(transport.request);
    assertEquals("jpeg", body.get("output_format").asText());
    assertEquals(false, body.has("outputFormat"));
  }

  @Test
  void createSendsSeedream5ProModels() throws Exception {
    CapturingTransport transport = new CapturingTransport("{\"id\":\"task_pro\",\"status\":\"processing\"}");
    SeedreamClient client = SeedreamClient.builder().apiKey("sk-test").transport(transport).build();

    client.textToImage().create(
        TextToImageParams.builder()
            .model(TextToImageModel.SEEDREAM_5_PRO_TEXT_TO_IMAGE)
            .prompt("A photorealistic rooftop cafe at sunrise")
            .aspectRatio("21:9")
            .outputQuality("high")
            .outputFormat("jpeg")
            .build()
    );
    assertEquals("seedream-5-pro-text-to-image", bodyJson(transport.request).get("model").asText());

    client.editImage().create(
        EditImageParams.builder()
            .model(EditImageModel.SEEDREAM_5_PRO_EDIT)
            .prompt("Turn the material into transparent glass")
            .sourceImageUrls(java.util.Arrays.asList("https://cdn.runapi.ai/public/samples/image.jpg"))
            .aspectRatio("3:2")
            .outputQuality("basic")
            .outputFormat("png")
            .background("transparent")
            .build()
    );
    JsonNode editBody = bodyJson(transport.request);
    assertEquals("seedream-5-pro-edit", editBody.get("model").asText());
    assertEquals("transparent", editBody.get("background").asText());
  }

  @Test
  void getDecodesTaskResponseAndExtraFields() {
    CapturingTransport transport = new CapturingTransport("{\"id\":\"task_456\",\"status\":\"completed\",\"images\":[{\"url\":\"https://file.runapi.ai/generated\"}],\"custom\":\"kept\"}");
    SeedreamClient client = SeedreamClient.builder().apiKey("sk-test").transport(transport).build();

    TextToImageResponse response = client.textToImage().get("task_456");

    assertEquals("GET", transport.request.getMethod().name());
    assertEquals("/api/v1/seedream/text_to_image/task_456", transport.request.getPath());
    assertEquals("completed", response.getStatus().value());
    assertNotNull(response.getImages());
    assertEquals("kept", response.extraFields().get("custom").asText());
  }

  @Test
  void runPollsUntilCompletedAndKeepsExtraFields() {
    SequenceTransport transport = new SequenceTransport(
        "{\"id\":\"task_789\",\"status\":\"processing\"}",
        "{\"id\":\"task_789\",\"status\":\"completed\",\"images\":[{\"url\":\"https://file.runapi.ai/generated\"}],\"custom\":\"kept\"}");
    SeedreamClient client = SeedreamClient.builder().apiKey("sk-test").transport(transport).build();

    CompletedTextToImageResponse response = client.textToImage().run(
        TextToImageParams.builder()
            .model(TextToImageModel.SEEDREAM_4_5_TEXT_TO_IMAGE)
            .prompt("A small red cube on a plain white table, studio product photo")
            .aspectRatio("1:1")
            .outputQuality("basic")
            .build(),
        RequestOptions.builder().pollingInterval(Duration.ofMillis(1)).pollingMaxWait(Duration.ofSeconds(1)).build());

    assertEquals("completed", response.getStatus().value());
    assertNotNull(response.getImages());
    assertEquals("kept", response.extraFields().get("custom").asText());
    assertEquals(2, transport.calls);
  }

  @Test
  void runRejectsCompletedResponseMissingResultField() {
    SequenceTransport transport = new SequenceTransport(
        "{\"id\":\"task_missing\",\"status\":\"processing\"}",
        "{\"id\":\"task_missing\",\"status\":\"completed\"}");
    SeedreamClient client = SeedreamClient.builder().apiKey("sk-test").transport(transport).build();

    assertThrows(
        ValidationException.class,
        () -> client.textToImage().run(
                TextToImageParams.builder()
                    .model(TextToImageModel.SEEDREAM_4_5_TEXT_TO_IMAGE)
                    .prompt("A small red cube on a plain white table, studio product photo")
                    .aspectRatio("1:1")
                    .outputQuality("basic")
                    .build(),
            RequestOptions.builder().pollingInterval(Duration.ofMillis(1)).pollingMaxWait(Duration.ofSeconds(1)).build()));
  }

    @Test
    void coversEditimageResourceMethods() {
      CapturingTransport createTransport = new CapturingTransport("{\"id\":\"task_edit_image\",\"status\":\"processing\"}");
      SeedreamClient createClient = SeedreamClient.builder().apiKey("sk-test").transport(createTransport).build();
      assertNotNull(createClient.editImage().create(
              EditImageParams.builder()
                  .model(EditImageModel.SEEDREAM_4_5_EDIT)
                  .prompt("A small red cube on a plain white table, studio product photo")
                  .aspectRatio("1:1")
                  .outputQuality("basic")
                  .sourceImageUrls(java.util.Arrays.asList("https://cdn.runapi.ai/public/samples/image.jpg"))
                  .build()
      ));

      CapturingTransport createWithOptionsTransport = new CapturingTransport("{\"id\":\"task_edit_image_options\",\"status\":\"processing\"}");
      SeedreamClient createWithOptionsClient = SeedreamClient.builder().apiKey("sk-test").transport(createWithOptionsTransport).build();
      assertNotNull(createWithOptionsClient.editImage().create(
              EditImageParams.builder()
                  .model(EditImageModel.SEEDREAM_4_5_EDIT)
                  .prompt("A small red cube on a plain white table, studio product photo")
                  .aspectRatio("1:1")
                  .outputQuality("basic")
                  .sourceImageUrls(java.util.Arrays.asList("https://cdn.runapi.ai/public/samples/image.jpg"))
                  .build(),
          RequestOptions.none()));

      CapturingTransport getTransport = new CapturingTransport("{\"id\":\"task_edit_image\",\"status\":\"completed\",\"images\":[{\"url\":\"https://file.runapi.ai/generated\"}]}");
      SeedreamClient getClient = SeedreamClient.builder().apiKey("sk-test").transport(getTransport).build();
      assertNotNull(getClient.editImage().get("task_edit_image"));

      CapturingTransport getWithOptionsTransport = new CapturingTransport("{\"id\":\"task_edit_image_options\",\"status\":\"completed\",\"images\":[{\"url\":\"https://file.runapi.ai/generated\"}]}");
      SeedreamClient getWithOptionsClient = SeedreamClient.builder().apiKey("sk-test").transport(getWithOptionsTransport).build();
      assertNotNull(getWithOptionsClient.editImage().get("task_edit_image_options", RequestOptions.none()));

      SequenceTransport runTransport = new SequenceTransport(
          "{\"id\":\"task_edit_image_run\",\"status\":\"processing\"}",
          "{\"id\":\"task_edit_image_run\",\"status\":\"completed\",\"images\":[{\"url\":\"https://file.runapi.ai/generated\"}]}");
      SeedreamClient runClient = SeedreamClient.builder().apiKey("sk-test").transport(runTransport).build();
      CompletedEditImageResponse runResponse = runClient.editImage().run(
              EditImageParams.builder()
                  .model(EditImageModel.SEEDREAM_4_5_EDIT)
                  .prompt("A small red cube on a plain white table, studio product photo")
                  .aspectRatio("1:1")
                  .outputQuality("basic")
                  .sourceImageUrls(java.util.Arrays.asList("https://cdn.runapi.ai/public/samples/image.jpg"))
                  .build(),
          RequestOptions.builder().pollingInterval(Duration.ofMillis(1)).pollingMaxWait(Duration.ofSeconds(1)).build());
      assertNotNull(runResponse);

      SequenceTransport runWithOptionsTransport = new SequenceTransport(
          "{\"id\":\"task_edit_image_run_options\",\"status\":\"processing\"}",
          "{\"id\":\"task_edit_image_run_options\",\"status\":\"completed\",\"images\":[{\"url\":\"https://file.runapi.ai/generated\"}]}");
      SeedreamClient runWithOptionsClient = SeedreamClient.builder().apiKey("sk-test").transport(runWithOptionsTransport).build();
      assertNotNull(runWithOptionsClient.editImage().run(
              EditImageParams.builder()
                  .model(EditImageModel.SEEDREAM_4_5_EDIT)
                  .prompt("A small red cube on a plain white table, studio product photo")
                  .aspectRatio("1:1")
                  .outputQuality("basic")
                  .sourceImageUrls(java.util.Arrays.asList("https://cdn.runapi.ai/public/samples/image.jpg"))
                  .build(),
          RequestOptions.builder().pollingInterval(Duration.ofMillis(1)).pollingMaxWait(Duration.ofSeconds(1)).build()));
    }

    @Test
    void coversTexttoimageResourceMethods() {
      CapturingTransport createTransport = new CapturingTransport("{\"id\":\"task_text_to_image\",\"status\":\"processing\"}");
      SeedreamClient createClient = SeedreamClient.builder().apiKey("sk-test").transport(createTransport).build();
      assertNotNull(createClient.textToImage().create(
              TextToImageParams.builder()
                  .model(TextToImageModel.SEEDREAM_4_5_TEXT_TO_IMAGE)
                  .prompt("A small red cube on a plain white table, studio product photo")
                  .aspectRatio("1:1")
                  .outputQuality("basic")
                  .build()
      ));

      CapturingTransport createWithOptionsTransport = new CapturingTransport("{\"id\":\"task_text_to_image_options\",\"status\":\"processing\"}");
      SeedreamClient createWithOptionsClient = SeedreamClient.builder().apiKey("sk-test").transport(createWithOptionsTransport).build();
      assertNotNull(createWithOptionsClient.textToImage().create(
              TextToImageParams.builder()
                  .model(TextToImageModel.SEEDREAM_4_5_TEXT_TO_IMAGE)
                  .prompt("A small red cube on a plain white table, studio product photo")
                  .aspectRatio("1:1")
                  .outputQuality("basic")
                  .build(),
          RequestOptions.none()));

      CapturingTransport getTransport = new CapturingTransport("{\"id\":\"task_text_to_image\",\"status\":\"completed\",\"images\":[{\"url\":\"https://file.runapi.ai/generated\"}]}");
      SeedreamClient getClient = SeedreamClient.builder().apiKey("sk-test").transport(getTransport).build();
      assertNotNull(getClient.textToImage().get("task_text_to_image"));

      CapturingTransport getWithOptionsTransport = new CapturingTransport("{\"id\":\"task_text_to_image_options\",\"status\":\"completed\",\"images\":[{\"url\":\"https://file.runapi.ai/generated\"}]}");
      SeedreamClient getWithOptionsClient = SeedreamClient.builder().apiKey("sk-test").transport(getWithOptionsTransport).build();
      assertNotNull(getWithOptionsClient.textToImage().get("task_text_to_image_options", RequestOptions.none()));

      SequenceTransport runTransport = new SequenceTransport(
          "{\"id\":\"task_text_to_image_run\",\"status\":\"processing\"}",
          "{\"id\":\"task_text_to_image_run\",\"status\":\"completed\",\"images\":[{\"url\":\"https://file.runapi.ai/generated\"}]}");
      SeedreamClient runClient = SeedreamClient.builder().apiKey("sk-test").transport(runTransport).build();
      CompletedTextToImageResponse runResponse = runClient.textToImage().run(
              TextToImageParams.builder()
                  .model(TextToImageModel.SEEDREAM_4_5_TEXT_TO_IMAGE)
                  .prompt("A small red cube on a plain white table, studio product photo")
                  .aspectRatio("1:1")
                  .outputQuality("basic")
                  .build(),
          RequestOptions.builder().pollingInterval(Duration.ofMillis(1)).pollingMaxWait(Duration.ofSeconds(1)).build());
      assertNotNull(runResponse);

      SequenceTransport runWithOptionsTransport = new SequenceTransport(
          "{\"id\":\"task_text_to_image_run_options\",\"status\":\"processing\"}",
          "{\"id\":\"task_text_to_image_run_options\",\"status\":\"completed\",\"images\":[{\"url\":\"https://file.runapi.ai/generated\"}]}");
      SeedreamClient runWithOptionsClient = SeedreamClient.builder().apiKey("sk-test").transport(runWithOptionsTransport).build();
      assertNotNull(runWithOptionsClient.textToImage().run(
              TextToImageParams.builder()
                  .model(TextToImageModel.SEEDREAM_4_5_TEXT_TO_IMAGE)
                  .prompt("A small red cube on a plain white table, studio product photo")
                  .aspectRatio("1:1")
                  .outputQuality("basic")
                  .build(),
          RequestOptions.builder().pollingInterval(Duration.ofMillis(1)).pollingMaxWait(Duration.ofSeconds(1)).build()));
    }

  private static JsonNode bodyJson(HttpRequest request) throws Exception {
    JsonRequestBody body = (JsonRequestBody) request.getBody();
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    body.writeTo(out);
    return Json.mapper().readTree(out.toByteArray());
  }

  private static final class CapturingTransport implements HttpTransport {
    private final String body;
    private HttpRequest request;

    private CapturingTransport(String body) {
      this.body = body;
    }

    public HttpResponse send(HttpRequest request) {
      this.request = request;
      return new HttpResponse(200, body, Collections.<String, java.util.List<String>>emptyMap());
    }

    public void close() {}
  }

  private static final class SequenceTransport implements HttpTransport {
    private final String[] responses;
    private int calls;

    private SequenceTransport(String... responses) {
      this.responses = responses;
    }

    public HttpResponse send(HttpRequest request) {
      String response = responses[Math.min(calls, responses.length - 1)];
      calls++;
      return new HttpResponse(200, response, Collections.<String, java.util.List<String>>emptyMap());
    }

    public void close() {}
  }
}
