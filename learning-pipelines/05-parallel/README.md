# 05 - Parallel Execution

## What you learn

- `parallel` starts multiple branches together.
- Each branch is a nested `stage`.
- `failFast true` stops remaining branches after a failure.
- A stage after `parallel` runs only when all branches succeed.

## Real-time example

A CI job runs three quality gates at the same time:

- Unit tests.
- Security scan.
- Style check.

Running them in parallel reduces the total wait time.

## Run on Killercoda

1. Create a Jenkins **Pipeline** item.
2. Paste this directory's `Jenkinsfile`.
3. Choose **Save**, then **Build Now**.
4. Watch the parallel branches in Stage View and the console.

## Expected result

The three branches start together. The pipeline completes after the slowest branch finishes.

## Try it

- Change `sleep 3` to `exit 1` in the security branch.
- Remove `failFast true` and compare the behavior.
- Add a fourth branch named `Dependency Scan`.
