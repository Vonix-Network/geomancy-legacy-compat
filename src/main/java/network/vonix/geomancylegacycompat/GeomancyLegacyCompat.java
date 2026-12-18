package network.vonix.geomancylegacycompat;

import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Server-side compatibility shim for GTBC's Geomancy Plus 1.1.0 on SpellLib 3.x.
 *
 * <p>SpellLib 3.x moved {@code com.gametechbc.spelllib.entity.GSLScreenShakeEntity}
 * to {@code com.gametechbc.spelllib.entity.misc.GSLScreenShakeEntity}. The mixins in
 * this mod redirect Geomancy Plus's legacy call sites to the relocated class. This
 * entrypoint intentionally registers no blocks, items, commands, or gameplay events.</p>
 */
@Mod(GeomancyLegacyCompat.MODID)
public final class GeomancyLegacyCompat {
    public static final String MODID = "geomancylegacycompat";
    private static final Logger LOGGER = LoggerFactory.getLogger(MODID);

    private static final String[] MIXIN_TARGETS = {
            "com.gametechbc.gtbcs_geomancy_plus.spells.geo.ChunkerSpell",
            "com.gametechbc.gtbcs_geomancy_plus.spells.geo.FissureSpell",
            "com.gametechbc.gtbcs_geomancy_plus.spells.geo.PetriviseSpell",
            "com.gametechbc.gtbcs_geomancy_plus.spells.geo.PillarOfTheResoundingEarthSpell",
            "com.gametechbc.gtbcs_geomancy_plus.spells.geo.TremorSpikeSpell",
            "com.gametechbc.gtbcs_geomancy_plus.entity.projectiles.petrivise_pillar.PetrivisePillarEntity",
            "com.gametechbc.gtbcs_geomancy_plus.entity.projectiles.chunker.ChunkerEntity",
            "com.gametechbc.gtbcs_geomancy_plus.entity.projectiles.seismic_ride.SeismicRideEntity",
            "com.gametechbc.gtbcs_geomancy_plus.entity.projectiles.resonate_pillar.ResonatePillarEntity"
    };

    public GeomancyLegacyCompat() {
        ClassLoader loader = GeomancyLegacyCompat.class.getClassLoader();
        for (String target : MIXIN_TARGETS) {
            try {
                Class.forName(target, false, loader);
            } catch (Throwable t) {
                throw new IllegalStateException("Failed to load Geomancy Plus mixin target " + target, t);
            }
        }
        LOGGER.info("[{}] active: legacy GSLScreenShakeEntity calls redirected to SpellLib 3.x ({} targets verified)",
                MODID, MIXIN_TARGETS.length);
    }
}
