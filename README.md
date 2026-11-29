# WorldMind AI — Forge 1.21.1

Early source scaffold for a Minecraft Forge mod targeting Minecraft 1.21.1.

## Included
- Forge mod entry point and server-side TOML configuration for Groq/Gemini.
- K key mapping and first AI creation-screen prototype.
- Physical/bodyless mode selector, basic/medium/high permission selector, and role text field.
- Turkish and English key translations.

**Prototype status:** The screen currently collects choices locally only. It does not yet save profiles, spawn entities, call AI APIs, execute commands, or provide voice chat.

## Requirements
- Minecraft Java Edition 1.21.1
- Minecraft Forge 1.21.1 (52.1.20)
- Java 21
- Gradle

## Build
Run with Java 21:
```bash
gradle build
```
The JAR will be in `build/libs/`. A Gradle wrapper is not included yet.

## API keys
The server config provides Groq/Gemini key and model settings. Never commit real API keys or publish the generated server config. API routing is not implemented yet.

## Multiplayer design
The intended architecture is server-authoritative: server-owned profiles, memory, observations, permissions and world actions; clients provide UI and microphone capture. API keys stay server-side.

## Planned stages
1. Persist AI profiles and add validated network packets.
2. Spawn a first companion entity.
3. Add provider clients, memory and action validation.
4. Evaluate optional Baritone/navigation and Simple Voice Chat/STT/TTS integrations.

Baritone is primarily client-side and does not itself provide independent server-side NPCs. Simple Voice Chat provides voice transport, not speech recognition or speech synthesis.

Routine movement should use local game logic rather than per-tick LLM calls. Add batching, caching, request limits, timeouts and bounded retries before enabling live AI behavior.
