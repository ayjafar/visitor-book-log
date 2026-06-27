# Audit trail for the reception

_Working notes for a small project. Work in progress. Things move around between releases._

## Where it is at

Logs every decision for the visitors to an append-only file, with no images, and can purge by age. The use case I had in mind: records which approved visitors came and went without anyone writing in a book.

Built on the on-device FaceOnLive SDK ([Android SDK](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness SDK](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)). Nothing is uploaded for the check itself.

## What I learned

- The log is private to the app, but it is still personal data. Treat retention as a requirement.
- Writes are synchronised so two decisions cannot interleave a line.
- Rotation keeps one previous file. Ship it elsewhere if you need longer history.
- Residents' families are not technical. Make the screen large, slow and forgiving.

## Rough edges

- No instrumented tests that need a licence, so the SDK calls are only exercised by hand.
- The UI is deliberately plain.
- Thresholds (0.80 match, 0.50 liveness) are a first guess, not a measurement.

## Next

- [x] Append-only JSON-lines decision log
- [ ] Daily summary screen
- [ ] Share the log as a file
- [ ] Hash-chain entries so tampering shows up
- [ ] Configurable retention in settings

## Running it

- [ ] Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`.
- [ ] Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
- [ ] Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
- [ ] Run it on a real arm64 phone. The emulator camera is not good enough for liveness.
- [ ] Identify a few photos, then watch the history fill. *Purge* removes old entries.

## See also

Part of a bigger sign-up flow? There is a server-side agent for the whole thing: [FaceOnLive/idv-agent](https://github.com/faceonlive/idv-agent).
