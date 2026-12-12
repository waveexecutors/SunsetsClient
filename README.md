# Sunsets Client — Forge 1.8.9

Client-side Forge modification. OptiFine is not required.

## Build
JDK 8 + Gradle 2.14.1:
`gradle setupDecompWorkspace`
`gradle build`

GitHub Actions builds on every push to main and uploads the JAR as an artifact.

## Controls
- J: open/close Sunsets menu
- Pause menu → Sunsets Client

## Implemented in this starter
- Dark client-style module menu and category navigation
- 80+ module registry entries
- FPS HUD and display-only random/fixed FPS spoofer
- Server Address HUD with server name, address and server favicon when supplied by the server list
- Auto360 under Mid-Cheat with humanized easing, duration and cooldown settings
- JSON config persistence

Some registry entries are placeholders pending individual implementation. Android PojavLauncher/MojoLauncher support is intended but requires real-device testing. Motion blur is a placeholder until renderer-specific implementation is validated.

The interface uses original Sunsets branding and does not include Lunar Client assets or proprietary code.