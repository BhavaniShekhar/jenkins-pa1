# 07 - Pipeline and Step Timeout

## What you learn

- `options.timeout(...)` protects the complete pipeline.
- `timeout(...)` inside `steps` protects only a specific block.
- A timeout prevents a hung command from occupying an agent forever.
- The pipeline becomes aborted when the limit is exceeded.

## Real-time example

A deployment job runs a health check that should finish quickly. A step-level timeout prevents a hanging service check from blocking the agent.

## Run on Killercoda

1. Create a Jenkins **Pipeline** item.
2. Paste this directory's `Jenkinsfile`.
3. Choose **Save**, then **Build Now**.

## Expected result

The pipeline completes in a few seconds and prints `Health check completed within the limit`.

## Try it

- Change `sleep 2` to `sleep 70` to trigger the one-minute timeout.
- Change the step timeout to `time: 10, unit: 'SECONDS'`.
- Add a timeout to a deployment stage instead of a health check.
