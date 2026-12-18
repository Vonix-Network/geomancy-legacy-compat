# Changelog

## 1.0.0 — 2026-12-17

- Initial release.
- Redirects Geomancy Plus 1.1.0's legacy `GSLScreenShakeEntity` calls to SpellLib 3.x's
  relocated `com.gametechbc.spelllib.entity.misc.GSLScreenShakeEntity`.
- Fixes `NoClassDefFoundError: com/gametechbc/spelllib/entity/GSLScreenShakeEntity` in
  Pillar of the Resounding Earth, Chunker, Fissure, Petrivise, Tremor Spike, and
  Seismic Surf.
- Server-side only; no client install required.
