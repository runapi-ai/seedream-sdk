# Changelog

## [java/v0.6.1](https://github.com/runapi-ai/seedream-sdk/releases/tag/java%2Fv0.6.1) - 2027-01-01

### Removed
- Remove the retired enable_safety_checker option from request parameter types and comments.
  Migration: Omit enable_safety_checker from requests; the API silently ignores it for existing callers.


## [java/v0.6.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/java%2Fv0.6.0) - 2026-12-21

### Removed
- Remove the retired enable_safety_checker option from request parameter types and comments.
  Migration: Omit enable_safety_checker from requests; the API silently ignores it for existing callers.


## [js/v0.7.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/js%2Fv0.7.0), [go/v0.7.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/go%2Fv0.7.0) - 2026-12-17

### Removed
- Remove the retired enable_safety_checker option from request parameter types and comments.
  Migration: Omit enable_safety_checker from requests; the API silently ignores it for existing callers.


## [python/v0.7.1](https://github.com/runapi-ai/seedream-sdk/releases/tag/python%2Fv0.7.1) - 2026-11-30

### Fixed
- Require runapi-core~=0.12.0 so the package installs cleanly alongside current RunAPI Python SDKs.


## [python/v0.7.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/python%2Fv0.7.0) - 2026-11-30

### Breaking
- Require Python 3.10 or newer.
  Migration: Upgrade the Python runtime to 3.10 or newer before installing or upgrading this package.

### Added
- Support the three public Seedream 5.5 model IDs, output resolution and background controls, and layer decomposition image limits and text recognition.

## [js/v0.6.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/js%2Fv0.6.0), [ruby/v0.6.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/ruby%2Fv0.6.0), [go/v0.6.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/go%2Fv0.6.0), [java/v0.5.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/java%2Fv0.5.0) - 2026-11-30

### Added
- Support the three public Seedream 5.5 model IDs, output resolution and background controls, and layer decomposition image limits and text recognition.


## [python/v0.6.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/python%2Fv0.6.0) - 2026-11-04

### Breaking
- Require Python 3.10 or newer.
  Migration: Upgrade the Python runtime to 3.10 or newer before installing or upgrading this package.


## [js/v0.5.1](https://github.com/runapi-ai/seedream-sdk/releases/tag/js%2Fv0.5.1) - 2026-10-28

### Changed
- Update development test tooling to Vitest 3 with Vite 6.
- Update development test tooling to Vitest 4.1.11 with Vite 6.4.4.


## [js/v0.5.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/js%2Fv0.5.0), [ruby/v0.5.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/ruby%2Fv0.5.0), [go/v0.5.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/go%2Fv0.5.0), [python/v0.5.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/python%2Fv0.5.0), [java/v0.4.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/java%2Fv0.4.0) - 2026-10-22

### Added
- Seedream 5 Pro edit accepts an optional background field; transparent keeps the transparent background of exactly one PNG source image and requires output_format png. Other Seedream edit models reject background.

### Changed
- Seedream 5 Lite prompts accept 4-2995 characters, Seedream 5 Pro prompts need at least 4 characters, and Seedream v4 seed is at most 1000000.


## [js/v0.4.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/js%2Fv0.4.0), [ruby/v0.4.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/ruby%2Fv0.4.0), [go/v0.4.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/go%2Fv0.4.0), [python/v0.4.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/python%2Fv0.4.0), [java/v0.3.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/java%2Fv0.3.0) - 2026-09-30

### Changed
- Send request parameters to the service without local validation. Model ids and parameter values the service supports work without an SDK upgrade; static types and enum constants remain for completion.
  Migration: Invalid parameters now fail with the validation error built from the service's 400 response, including its status and message, instead of a validation error raised locally before the request. The error type is unchanged: `ValidationError` in JavaScript, Python, and Ruby, `ValidationException` in Java and PHP, and `ErrValidation` in Go.


## [js/v0.3.1](https://github.com/runapi-ai/seedream-sdk/releases/tag/js%2Fv0.3.1), [go/v0.3.1](https://github.com/runapi-ai/seedream-sdk/releases/tag/go%2Fv0.3.1) - 2026-09-28

### Added
- Return usage.cost as a float USD amount on completed async Task query and webhook envelopes.

### Removed
- Remove the public Task billing object from Task envelopes.
  Migration: Read usage.cost on completed Task envelopes. Create, processing, and failed envelopes omit usage.


## [js/v0.3.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/js%2Fv0.3.0), [ruby/v0.3.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/ruby%2Fv0.3.0), [go/v0.3.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/go%2Fv0.3.0), [python/v0.3.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/python%2Fv0.3.0), [java/v0.2.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/java%2Fv0.2.0) - 2026-09-04

### Added
- Add Layer and BoundingBox types for decompose_layers responses. Layers now include z_index, bounding_box, name, and description when the model returns them.


## [ruby/v0.2.13](https://github.com/runapi-ai/seedream-sdk/releases/tag/ruby%2Fv0.2.13) - 2026-08-18

### Changed
- Allow Ruby clients to install the core SDK release that adds persistent Files and multipart Uploads alongside this model SDK.


## [js/v0.2.13](https://github.com/runapi-ai/seedream-sdk/releases/tag/js%2Fv0.2.13), [ruby/v0.2.12](https://github.com/runapi-ai/seedream-sdk/releases/tag/ruby%2Fv0.2.12), [go/v0.2.13](https://github.com/runapi-ai/seedream-sdk/releases/tag/go%2Fv0.2.13), [python/v0.2.3](https://github.com/runapi-ai/seedream-sdk/releases/tag/python%2Fv0.2.3), [java/v0.1.3](https://github.com/runapi-ai/seedream-sdk/releases/tag/java%2Fv0.1.3) - 2026-08-12

### Added
- Add typed create, query, and polling support for Seedream layer decomposition tasks.


## [js/v0.2.12](https://github.com/runapi-ai/seedream-sdk/releases/tag/js%2Fv0.2.12), [ruby/v0.2.11](https://github.com/runapi-ai/seedream-sdk/releases/tag/ruby%2Fv0.2.11), [go/v0.2.12](https://github.com/runapi-ai/seedream-sdk/releases/tag/go%2Fv0.2.12), [python/v0.2.2](https://github.com/runapi-ai/seedream-sdk/releases/tag/python%2Fv0.2.2) - 2026-08-10

### Changed
- Accept basic, high, and ultra output quality values for Seedream 5 Lite generation and editing requests.


## [python/v0.2.1](https://github.com/runapi-ai/seedream-sdk/releases/tag/python%2Fv0.2.1) - 2026-07-29

### Fixed
- Point package documentation metadata to the current RunAPI Developer Docs.


## [go/v0.2.11](https://github.com/runapi-ai/seedream-sdk/releases/tag/go%2Fv0.2.11) - 2026-07-28

### Added
- Expose persisted billing facts on task responses.

## [js/v0.2.11](https://github.com/runapi-ai/seedream-sdk/releases/tag/js%2Fv0.2.11) - 2026-07-28

### Added
- Type task billing facts on task responses.

## [ruby/v0.2.10](https://github.com/runapi-ai/seedream-sdk/releases/tag/ruby%2Fv0.2.10) - 2026-07-28

### Added
- Expose live pricing through the shared core SDK.


## [python/v0.2.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/python%2Fv0.2.0) - 2026-07-24

### Added
- Expose shared Files, Account, and Pricing resources plus typed Task Billing Facts through the Provider Client.


## [js/v0.2.10](https://github.com/runapi-ai/seedream-sdk/releases/tag/js%2Fv0.2.10), [ruby/v0.2.9](https://github.com/runapi-ai/seedream-sdk/releases/tag/ruby%2Fv0.2.9), [go/v0.2.10](https://github.com/runapi-ai/seedream-sdk/releases/tag/go%2Fv0.2.10), [python/v0.1.2](https://github.com/runapi-ai/seedream-sdk/releases/tag/python%2Fv0.1.2) - 2026-07-20

### Changed
- Validate model-specific source image counts for Seedream edit requests.


## [js/v0.2.9](https://github.com/runapi-ai/seedream-sdk/releases/tag/js%2Fv0.2.9), [ruby/v0.2.8](https://github.com/runapi-ai/seedream-sdk/releases/tag/ruby%2Fv0.2.8), [go/v0.2.9](https://github.com/runapi-ai/seedream-sdk/releases/tag/go%2Fv0.2.9), [python/v0.1.1](https://github.com/runapi-ai/seedream-sdk/releases/tag/python%2Fv0.1.1), [java/v0.1.2](https://github.com/runapi-ai/seedream-sdk/releases/tag/java%2Fv0.1.2) - 2026-07-20

### Added
- Add optional Seedream 5-Lite `output_format` support with `png` and `jpeg` validation.
- Add Seedream 5 Pro text-to-image and edit-image support with contract validation and typed request examples.


## [js/v0.2.8](https://github.com/runapi-ai/seedream-sdk/releases/tag/js%2Fv0.2.8), [go/v0.2.8](https://github.com/runapi-ai/seedream-sdk/releases/tag/go%2Fv0.2.8) - 2026-07-17

### Fixed
- Align JavaScript and Go with the current RunAPI core parameter validation APIs.

## [java/v0.1.1](https://github.com/runapi-ai/seedream-sdk/releases/tag/java%2Fv0.1.1) - 2026-06-25

### Fixed
- Fixed Java retry handling for Retry-After response headers.
- Fixed Java contract validation for action-level conditional rules.
- Refreshed Java SDK metadata for v0.1.1.

## [java/v0.1.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/java%2Fv0.1.0) - 2026-06-24

### Added
- Publish `ai.runapi:runapi-seedream` for Java SDK consumers.
- Include typed Java builders, synchronous client resources, sources, and Javadocs.

## [js/v0.2.7](https://github.com/runapi-ai/seedream-sdk/releases/tag/js%2Fv0.2.7), [ruby/v0.2.7](https://github.com/runapi-ai/seedream-sdk/releases/tag/ruby%2Fv0.2.7), [go/v0.2.7](https://github.com/runapi-ai/seedream-sdk/releases/tag/go%2Fv0.2.7), [python/v0.1.0](https://github.com/runapi-ai/seedream-sdk/releases/tag/python%2Fv0.1.0) - 2026-06-18

### Changed
- Per-method documentation for all resource methods

## [js/v0.2.6](https://github.com/runapi-ai/seedream-sdk/releases/tag/js%2Fv0.2.6), [ruby/v0.2.6](https://github.com/runapi-ai/seedream-sdk/releases/tag/ruby%2Fv0.2.6), [go/v0.2.6](https://github.com/runapi-ai/seedream-sdk/releases/tag/go%2Fv0.2.6) - 2026-06-01

### Changed
- Align SDK with upstream Input Contract and public API vocabulary changes
- Update endpoint definitions and field constraints

## [js/v0.2.4](https://github.com/runapi-ai/seedream-sdk/releases/tag/js%2Fv0.2.4), [ruby/v0.2.4](https://github.com/runapi-ai/seedream-sdk/releases/tag/ruby%2Fv0.2.4), [go/v0.2.4](https://github.com/runapi-ai/seedream-sdk/releases/tag/go%2Fv0.2.4) - 2026-05-22

### Changed
- Publish JavaScript, Ruby, and Go SDK artifacts for seedream with per-language GitHub release tags.
- Refresh public README metadata.

## [v0.2.1](https://github.com/runapi-ai/seedream-sdk/releases/tag/v0.2.1) - 2026-05-19

Initial release.
