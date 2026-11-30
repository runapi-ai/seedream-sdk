# frozen_string_literal: true

require "spec_helper"

RSpec.describe "Seedream 5.5 requests" do
  [
    [RunApi::Seedream::Resources::TextToImage, "text_to_image", {
      model: "seedream-5.5-text-to-image", prompt: "A glass teapot", aspect_ratio: "1:1",
      output_resolution: "1.5k", output_format: "png", background: "transparent"
    }],
    [RunApi::Seedream::Resources::EditImage, "edit_image", {
      model: "seedream-5.5-edit", prompt: "Restyle the teapot",
      source_image_urls: ["https://cdn.runapi.ai/public/samples/image.jpg"],
      aspect_ratio: "auto", output_resolution: "2k", background: "opaque"
    }],
    [RunApi::Seedream::Resources::DecomposeLayers, "decompose_layers", {
      model: "seedream-5.5-layer-decomposition", image_url: "https://cdn.runapi.ai/public/samples/image.jpg",
      size: "1.5K", max_images: 100, text_recognition: false
    }]
  ].each do |resource_class, action, params|
    it "sends the #{action} public request contract" do
      http = instance_double(RunApi::Core::HttpClient)
      expect(http).to receive(:request).with(:post, "/api/v1/seedream/#{action}", body: params)
        .and_return("id" => "task-55")
      expect(resource_class.new(http).create(**params).id).to eq("task-55")
    end
  end
end
