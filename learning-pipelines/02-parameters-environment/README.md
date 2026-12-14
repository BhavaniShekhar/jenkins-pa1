# 02 - Parameters and Environment Variables

## What you learn

- `parameters` creates build-time inputs.
- `choice` provides a fixed list of values.
- `string` accepts free text.
- `environment` defines values shared by all stages.
- Jenkins built-in values include `BUILD_NUMBER` and `WORKSPACE`.

## Real-time example

A release team chooses:

- A target environment such as `DEV`, `QA`, or `PRODUCTION`.
- An application version such as `1.0.0`.

The pipeline creates a release name from those inputs.

## Run on Killercoda

1. Create a Jenkins **Pipeline** item.
2. Paste this directory's `Jenkinsfile`.
3. Choose **Save**.
4. Choose **Build with Parameters**.
5. Select an environment and enter a version.

## Expected result

The console prints a release name such as `app-1.0.0-dev`. The pipeline creates `release/release-name.txt` in its workspace.

## Try it

- Add a `booleanParam` called `DEPLOY`.
- Add a parameter for a Git branch.
- Change `RELEASE_NAME` to include the build number.
