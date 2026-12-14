# 04 - Files and Build Artifacts

## What you learn

- `writeFile` creates a text file in the workspace.
- `sh` can create and inspect files.
- `archiveArtifacts` saves files on the Jenkins controller.
- `fingerprint: true` records a checksum for artifact traceability.
- Artifact patterns such as `release/*.txt` select multiple files.

## Real-time example

A release job creates:

- A release manifest containing the build number and Jenkins build ID.
- An application package placeholder.

The files are archived so a reviewer can download them from the build page.

## Run on Killercoda

1. Create a Jenkins **Pipeline** item.
2. Paste this directory's `Jenkinsfile`.
3. Choose **Save**, then **Build Now**.
4. Open the build page and choose **Artifacts**.

## Expected result

The build has `manifest.txt` and `application.txt` under its archived artifacts.

## Try it

- Add `release/checksums.txt`.
- Change the artifact pattern to `release/manifest.txt`.
- Add `allowEmptyArchive: true` and observe the behavior with a missing file.
