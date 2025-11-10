# Guests and faces: step-up check

_Working notes for a small project. Still being filled in. The roadmap below is what I intend to do next._

## Where it is at

Asks a guest for a face check only when a risk rule fires, so most sessions are never interrupted. The use case I had in mind: links a wristband to the face of the person it was issued to, so lost or swapped bands are caught.

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

## What I learned

- The rules are plain Kotlin on purpose. Read them, they are your policy.
- A match for a different person is a block, not a retry. That is the case the check exists for.
- Do not make the face check the only way out. People with injuries, new glasses or bad light need a fallback.
- Face paint, glitter and hats are the whole point of a festival. Be ready for a higher manual rate.

## Rough edges

- No instrumented tests that need a licence, so the SDK calls are only exercised by hand.
- The UI is deliberately plain.
- Thresholds (0.78 match, 0.50 liveness) are a first guess, not a measurement.

## Next

- [x] Readable risk rules in plain Kotlin
- [ ] Load rules from a JSON file so they can change without a release
- [ ] Add a velocity rule (too many events per hour)
- [ ] Log rule hits for tuning
- [ ] Unit tests for each rule

## Running it

1. Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
2. Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
3. Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
4. Use a physical device; liveness needs a real camera.
5. Press the two buttons: a small action clears at once, the big one from a new device asks for a face check.

## See also

For the server-side version of this whole flow, see https://github.com/faceonlive/idv-agent.
