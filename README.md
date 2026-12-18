# Geomancy Plus Legacy SpellLib Compat

A server-side compatibility shim for **GTBC's Geomancy Plus 1.1.0** when used with
**GTBC's SpellLib 3.x** on Minecraft 1.21.1 / NeoForge.

| | |
| --- | --- |
| **Mod id** | `geomancylegacycompat` |
| **Version** | 1.0.0 |
| **Artifact** | `geomancylegacycompat-1.21.1-1.0.0.jar` |
| **Minecraft** | 1.21.1 |
| **Loader** | NeoForge 21.1.x |
| **Host mods** | GTBC's SpellLib 3.x + GTBC's Geomancy Plus 1.1.0 (required, never bundled) |
| **Side** | Server-side — clients never need this jar |
| **License** | MIT |

## The crash

SpellLib 3.x moved `GSLScreenShakeEntity` from the old package
`com.gametechbc.spelllib.entity` to `com.gametechbc.spelllib.entity.misc`.
Geomancy Plus 1.1.0 (the latest 1.21.1 release) was compiled against the older package
path, so its affected spells fail at runtime with:

```
java.lang.NoClassDefFoundError: com/gametechbc/spelllib/entity/GSLScreenShakeEntity
  at ResonatePillarEntity.performOwnShockwave(ResonatePillarEntity.java:351)
  at ResonatePillarEntity.tick(ResonatePillarEntity.java:251)
```

The same legacy call is present in five other Geomancy Plus spells/entities:

- Pillar of the Resounding Earth
- Chunker
- Fissure
- Petrivise
- Tremor Spike
- Seismic Surf

## What the fix does

The mod redirects every legacy
`com.gametechbc.spelllib.entity.GSLScreenShakeEntity.createScreenShake(...)` call site in
Geomancy Plus 1.1.0 to
`com.gametechbc.spelllib.entity.misc.GSLScreenShakeEntity.createScreenShake(...)`.

- No gameplay values, damage, cooldowns, or visuals are changed.
- No SpellLib or Geomancy Plus jar is edited or replaced.
- No other mod is patched.
- Server-side only. Clients can stay on the pack-shipped jars.

## Requirements

- Minecraft 1.21.1
- NeoForge 21.1.x
- GTBC's SpellLib 3.1.x–3.x (`gtbcs_spell_lib`)
- GTBC's Geomancy Plus 1.1.0 (`gtbcs_geomancy_plus`)

## Install

1. Copy `geomancylegacycompat-1.21.1-1.0.0.jar` into the server's `mods/` directory.
2. Restart the server.
3. Verify the log contains:

   ```
   [geomancylegacycompat] active: legacy GSLScreenShakeEntity calls redirected to SpellLib 3.x (9 targets verified)
   ```

If that line is missing, check for a mod-loading error from `geomancylegacycompat` before
continuing.

## Remove when

- Geomancy Plus is updated to a build compiled against SpellLib 3.x, or
- SpellLib is rolled back to 2.2.0 on both server and clients.

Do not use this mod with SpellLib 2.x — the legacy class is still present there and the
redirect is unnecessary.

## Verification

Built with Java 21 / NeoForge 21.1.268 against the pinned jars:
`gtbcs_spell_lib-3.1.2-1.21.1.jar`, `gtbcs_geomancy_plus-1.1.0-1.21.1.jar`,
`irons_spellbooks-1.21.1-3.16.4.jar`.

Local dedicated-server testbed with Geomancy Plus 1.1.0 + SpellLib 3.1.2 + Iron's
Spellbooks 3.16.4 + its required libraries (GeckoLib 4.9.6, Player Animator 2.0.4,
Curios 9.6.1, Iron's Lib 2.4.0, Mowzie's Mobs 1.8.2):

- **Control without this jar:** `/summon gtbcs_geomancy_plus:resonate_pillar` in a force-loaded
  chunk reproduced the exact `NoClassDefFoundError: com/gametechbc/spelllib/entity/GSLScreenShakeEntity`
  at `ResonatePillarEntity.performOwnShockwave(ResonatePillarEntity.java:351)`.
- **With this jar:** clean boot, `[geomancylegacycompat] active: ... (9 targets verified)`,
  the pillar entity ticked through multiple shockwaves (NBT `Age` 60 → 120 → 180), no
  exceptions, no crash reports.
- Also loaded/ticked `chunker`, `seismic_ride`, and `petrivise_pillar` entities without
  errors.

Not exercised: a live player casting the spells through Iron's Spellbooks (the mixin targets
were all loaded and verified at startup, and the ResonatePillarEntity server tick path was
exercised directly).

## Build

The build expects the pinned third-party jars in `libs/` (they are not committed):

```bash
mkdir -p libs
# place gtbcs_spell_lib-3.1.2-1.21.1.jar, gtbcs_geomancy_plus-1.1.0-1.21.1.jar,
# and irons_spellbooks-1.21.1-3.16.4.jar here
JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64 \
PATH=/usr/lib/jvm/java-21-openjdk-amd64/bin:$PATH \
./gradlew build
```

Output: `build/libs/geomancylegacycompat-1.21.1-1.0.0.jar`.

## Notes

Not affiliated with GTBC. No upstream code is redistributed. MIT licensed.
