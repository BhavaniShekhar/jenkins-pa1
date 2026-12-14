# 06 - Retry for Transient Failures

## What you learn

- `retry(count)` repeats a block after a failure.
- Retry is useful for temporary network, service, or infrastructure problems.
- A retry should not hide a permanent error.
- The pipeline continues only after the retry succeeds.

## Real-time example

A deployment pipeline checks application health. The first check simulates a temporary outage, and the second attempt succeeds.

## Run on Killercoda

1. Create a Jenkins **Pipeline** item.
2. Paste this directory's `Jenkinsfile`.
3. Choose **Save**, then **Build Now**.
4. Inspect the console to see the first failure and the successful retry.

## Expected result

The console shows `Service is temporarily unavailable...`, followed by `Service health check passed.` The pipeline then continues to the deployment stage.

## Try it

- Change `retry(2)` to `retry(3)`.
- Replace `touch health-check-ready` with a permanent failure.
- Add `sleep 2` before the retry command to simulate a waiting period.
