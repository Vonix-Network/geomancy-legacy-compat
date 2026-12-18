# Geomancy Plus Legacy SpellLib Compat 1.0.0

Fixes `java.lang.NoClassDefFoundError: com/gametechbc/spelllib/entity/GSLScreenShakeEntity`
thrown by **GTBC's Geomancy Plus 1.1.0** when running with **GTBC's SpellLib 3.x** on
Minecraft 1.21.1 / NeoForge.

## Cause

SpellLib 3.x moved `GSLScreenShakeEntity` from `com.gametechbc.spelllib.entity` to
`com.gametechbc.spelllib.entity.misc`. Geomancy Plus 1.1.0 was compiled against the old
package path, so its affected spells fail when they cast or tick. This breaks Pillar of the
Resounding Earth, Chunker, Fissure, Petrivise, Tremor Spike, and Seismic Surf.

## Fix

A server-side compatibility mod redirects the legacy `createScreenShake` call sites in
Geomancy Plus to the relocated SpellLib 3.x class. No gameplay values are changed, no
upstream jar is edited or replaced, and no client install is required.

## Verified

- Control server (Geomancy Plus 1.1.0 + SpellLib 3.1.2 + Iron's Spellbooks 3.16.4, shim
  removed) reproduced the exact `NoClassDefFoundError` at
  `ResonatePillarEntity.performOwnShockwave(ResonatePillarEntity.java:351)`.
- With the shim: clean boot, `[geomancylegacycompat] active: legacy GSLScreenShakeEntity calls
  redirected to SpellLib 3.x (9 targets verified)`, ResonatePillarEntity ticked through
  multiple shockwaves with no exception and no crash reports.
- Not exercised: a live player casting each spell (all mixin target classes were loaded and
  verified at startup).

## Remove when

Geomancy Plus is updated to a build compiled against SpellLib 3.x, or SpellLib is rolled back
to 2.2.0 on both server and clients.

sha256: `fd23ebb59e01d8ab1dc98c0f31fb3f1d8953860f352743003709aa98374450fe`
