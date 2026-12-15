# TheREBackrooms 1.0.0 — expanded prototype

**Minecraft Java 1.21.4 · Forge 54.1.16 · Java 21**

## Build

On a PC with JDK 21 and Gradle 8.12.1:

```bash
gradle build --no-daemon
```

The JAR is written to `build/libs/`. A GitHub Actions workflow is included: upload this project to a GitHub repository, open **Actions → Build TheREBackrooms → Run workflow**, and download the build artifact if the job succeeds.

## Commands

- `/backrooms campaign` — start Level 0.
- `/backrooms level 0..6` — jump to a level.
- `/backrooms next` — advance the campaign or REDUX+.
- `/backrooms redux` — start REDUX+.
- `/backrooms reduxredux` — start random level jumps every 2 minutes.
- `/backrooms stopredux` — stop REDUX REDUX random jumps.
- `/backrooms return` — return to the position and dimension where the campaign began.
- `/backrooms sanity 0..100` — set sanity for testing.
- `/backrooms garden` — enter Flower Garden.
- `/backrooms garden next|save|load|return` — test Flower Garden progression.
- `/backrooms spawn closer|neighbor|static_walker|lights_flicker|peeker|flower_eye|giant_bloom` — spawn a test creature or boss.
- `/backrooms dimension backrooms|flower_garden` — enter a dimension.

## Added in this update

- Backrooms and Flower Garden use separate flat dimension generators instead of the overworld noise generator.
- Backrooms levels use deterministic wall partitions to create distinct corridor layouts.
- The unmarked door block advances the campaign/REDUX+ or the Flower Garden stages.
- Flower Eye entities track nearby players, apply Darkness nearby, and give nearby mobs Speed and Strength. Truth Glasses can suppress the player's Darkness effect.
- The final Flower Garden stage now creates a Giant Bloom boss with a large model, health/armor stats, melee AI, and two health-based phases that summon Flower Eyes.
- Backrooms encounters can now spawn near the player according to the current level, with a nearby-entity cap to limit crowding.
- `/backrooms return` restores the saved pre-campaign position and dimension; `/backrooms stopredux` disables REDUX REDUX random jumps.
- Client-only VHS scanlines and intermittent signal noise render in the two custom dimensions. Three or more nearby Flower Eyes intensify the signal glitches.
- Each visible creature now has its own low-poly model geometry, texture, proportions, and idle animation. The Flower Eye has animated petals and a turning eye; the Peeker still uses its blink/visibility behavior.

## Current implementation status

This package is an expanded playable prototype, not a finished commercial-quality release. It includes two data-driven dimensions, seven themed Backrooms level layouts, five main entity behaviors plus Flower Eye, custom low-poly entity renderers, a VHS HUD overlay, a door-based progression loop, REDUX+ / REDUX REDUX test modes, sanity, and a five-stage Flower Garden route.

Known limitations to test or complete:
- The levels are generated as themed rooms with deterministic partitions, not an endless noise-based procedural world.
- The VHS effect is a HUD overlay, not a full-screen post-processing shader or camera cutscene.
- The unmarked door is a single interactable block, not a multi-block animated door.
- Giant Bloom has a basic two-phase boss encounter; it is not yet a cinematic multi-stage boss with bespoke attacks and ending sequences.
- There are no bundled music/ambience recordings yet. The `sounds` folders contain notes for adding original audio.
- NPC dialogue trees, full cinematic endings, and a dedicated quest journal are not implemented.

## Build and report bugs

Use JDK 21 and Gradle 8.12.1, then run `gradle build --no-daemon`. If the build or game reports an error, send the complete `latest.log` or the full Gradle error output together with the ZIP/project version. Do not mix files from older builds into this project before testing.
