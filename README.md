# Crystal Optimizer

![build](https://github.com/YOUR_NAME/crystal-optimizer/actions/workflows/build.yml/badge.svg)

Client-side Fabric mod for **Minecraft Java 1.21.8**.

When you hit an end crystal, it is removed on your client immediately instead of
waiting for the server round-trip, so you can place the next crystal sooner
(most noticeable at higher ping).

## Behavior

- Only reacts to **your own** attack. It never attacks or places anything by itself.
- Skips the prediction when your hit would deal 0 damage (e.g. Weakness with no tool),
  so no ghost-breaks.
- Requires only Fabric Loader (no Fabric API).

## Install

1. Install [Fabric Loader](https://fabricmc.net/use/) for 1.21.8 and Java 21.
2. Download the jar from the [Releases](../../releases) page.
3. Put it in `.minecraft/mods`.

## Build from source

```bash
git clone https://github.com/YOUR_NAME/crystal-optimizer.git
cd crystal-optimizer
gradle wrapper --gradle-version 8.14   # once, then commit the generated wrapper files
./gradlew build
```

Output: `build/libs/crystal-optimizer-<version>.jar`

## Releasing

```bash
git tag v1.0.0
git push origin v1.0.0
```

The `release` workflow builds the jar and attaches it to a GitHub Release.

## Server rules

Some servers ban or detect crystal optimizers. Check the server's rules before using it.

## License

MIT
