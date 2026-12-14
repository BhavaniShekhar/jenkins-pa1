# 01 - Basic Stages and Steps

## What you learn

- A declarative pipeline begins with `pipeline`.
- `agent any` selects an available Jenkins agent.
- `stages` contains ordered stages.
- `steps` contains the commands that run inside each stage.
- A later stage runs only when the earlier stage succeeds.

## Real-time example

The pipeline models a small release:

1. Checkout source.
2. Build an application package.
3. Run a basic test.
4. Create a compressed release package.

## Run on Killercoda

1. Create a Jenkins **Pipeline** item.
2. Choose **Pipeline script**.
3. Paste this directory's `Jenkinsfile`.
4. Choose **Save**, then **Build Now**.

## Expected result

The Stage View shows four stages in sequence. The console output confirms that the application file was built, tested, and packaged.

## Try it

- Change `Package Release` to `Publish Release`.
- Add a stage named `Deploy to DEV`.
- Add `sh 'echo "..."'` inside one of the existing stages.
