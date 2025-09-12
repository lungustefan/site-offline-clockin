# site-offline-clockin

_Working notes for a small project. Still being filled in. The roadmap below is what I intend to do next._

## Where it is at

Works with no signal at the site gate and syncs decision results to your server whenever a connection appears. The use case I had in mind: clocks workers in at the site gate and gives the safety officer a roll of who is on site.

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

## What I learned

- Set `sync.url` in `local.properties`. With it empty the worker does nothing, which is the safe default.
- Delivery is at-least-once. Make your endpoint idempotent on the event id.
- There is no auth header here. Add the one your server expects before you use it for real.
- Dust on the lens will quietly ruin your accuracy. Put a wipe on the cleaning checklist.

## Rough edges

- No instrumented tests that need a licence, so the SDK calls are only exercised by hand.
- The UI is deliberately plain.
- Thresholds (0.78 match, 0.50 liveness) are a first guess, not a measurement.

## Next

- [x] Works fully offline
- [ ] Signed payloads
- [ ] Per-row retry counter and dead-letter state
- [ ] Sync status screen
- [ ] Batch posting

## Running it

Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`. Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`. Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24. Deploy to a phone, not an emulator. Identify a photo with airplane mode on, then turn it off and watch the queue drain.

## See also

For the server-side version of this whole flow, see https://github.com/faceonlive/idv-agent.
