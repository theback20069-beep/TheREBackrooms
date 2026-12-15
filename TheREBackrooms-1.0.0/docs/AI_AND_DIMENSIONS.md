# AI, dimensions, portals, and VHS prototype

## Creatures

The five original Backrooms entities remain registered and have server-side behaviors:
- **The Closer** seeks the player and triggers a short visual interference/relocation effect at close range.
- **The Neighbor** whispers at range and vanishes when approached.
- **Static Walker** seeks the player and disappears when looked at.
- **Lights Flicker** is invisible and applies brief darkness/blindness effects.
- **The Peeker** blinks in and out of visibility.

The new **Flower Eye** is stationary, turns toward a nearby player, applies Darkness within five blocks, and grants nearby mobs Speed and Strength. Truth Glasses suppress the Darkness effect when toggled on.

Each visible creature has its own registered `ModelLayerLocation`, low-poly cube geometry, dedicated texture, and per-entity idle animation. The Flower Eye has four animated petals and a central eye; the Peeker combines its small silhouette with its server-side blink/visibility behavior. Lights Flicker intentionally remains invisible.

## Dimensions and generation

- `therebackrooms:backrooms` is a separate flat/void-style dimension. Campaign levels are built as themed room blocks with deterministic partition patterns, creating different corridor layouts per level.
- `therebackrooms:flower_garden` is a separate flat garden dimension. Each stage is built at its own checkpoint coordinates and uses different blocks/props.
- The dimensions are data-pack registered in `data/therebackrooms/dimension/`.

These are procedural room layouts built when a stage is entered, not a full noise-based biome/structure generation system.

## Door and VHS

The unmarked door is a registered custom block. Interacting with it advances the Backrooms campaign, REDUX+ route, or Flower Garden stage. The client HUD overlay adds subtle scanlines and random static in both dimensions; nearby clusters of Flower Eyes increase the static.

The overlay is a GUI effect rather than a post-processing shader. The door currently has no camera animation or VHS cutscene.

## Test commands

- `/backrooms spawn closer`
- `/backrooms spawn neighbor`
- `/backrooms spawn static_walker`
- `/backrooms spawn lights_flicker`
- `/backrooms spawn peeker`
- `/backrooms spawn flower_eye`
- `/backrooms dimension backrooms`
- `/backrooms dimension flower_garden`

## Build status

Forge compilation and in-game behavior have not been verified in this environment. Run the included GitHub Actions workflow or build locally with JDK 21 and Gradle 8.12.1. Fix any compiler/runtime errors before treating the JAR as a release.
