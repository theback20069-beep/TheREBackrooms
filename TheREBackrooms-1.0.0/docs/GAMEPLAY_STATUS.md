# Gameplay status — expanded prototype 1.0.0

## Implemented in source
- Forge 1.21.4 / Forge 54.1.16 mod entry point and registries.
- Four custom items and the Unmarked Door block.
- Two data-driven dimensions: Backrooms and Flower Garden.
- Seven themed Backrooms level layouts: 0, 1, 2, 3, 4, 6, 8.
- Five main entity classes: The Closer, The Neighbor, Static Walker, Lights Flicker, The Peeker.
- Flower Eye watcher/support entity.
- Giant Bloom final-stage boss with melee AI, 180 health, armor, and health-based Flower Eye summons.
- Custom low-poly renderer layers, creature textures, and idle motion.
- Server-side sanity value and REDUX REDUX timed random jumps.
- REDUX+ route and five Flower Garden stages/checkpoints.
- Return-to-origin command and campaign progression messages.
- Client-side VHS scanline/static HUD overlay.
- GitHub Actions build workflow.

## Known unfinished features
- Giant Bloom has a basic two-phase fight; advanced attack patterns and cinematic defeat sequence remain unfinished.
- No full NPC dialogue/quest system.
- No full-screen VHS post-processing shader or cinematic camera sequence.
- No custom soundtrack or recorded ambience assets.
- No complete death/ending cinematic set.
- Level layouts are finite room builds, not infinite procedural generation.

## Verification
The project source has not yet been confirmed by a Forge compile or Minecraft runtime test in this environment. Build it with JDK 21 and Gradle 8.12.1, then test in a disposable world before using it in a main save.
