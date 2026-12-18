package network.vonix.geomancylegacycompat.mixin;

import com.gametechbc.spelllib.entity.misc.GSLScreenShakeEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "com.gametechbc.gtbcs_geomancy_plus.entity.projectiles.seismic_ride.SeismicRideEntity", remap = false)
public abstract class SeismicRideEntityShakeRedirectMixin {
    @Redirect(
            method = "tick()V",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/gametechbc/spelllib/entity/GSLScreenShakeEntity;createScreenShake(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/phys/Vec3;FFIIIZ)V",
                    ordinal = 0
            ),
            remap = false
    )
    private static void vonix$redirectTickCreateScreenShake0(Level level, Vec3 position, float radius,
                                                             float magnitude, int duration, int fadeDuration,
                                                             int fadeInDuration, boolean fadeOutInDistance) {
        GSLScreenShakeEntity.createScreenShake(level, position, radius, magnitude, duration, fadeDuration,
                fadeInDuration, fadeOutInDistance);
    }

    @Redirect(
            method = "tick()V",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/gametechbc/spelllib/entity/GSLScreenShakeEntity;createScreenShake(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/phys/Vec3;FFIIIZ)V",
                    ordinal = 1
            ),
            remap = false
    )
    private static void vonix$redirectTickCreateScreenShake1(Level level, Vec3 position, float radius,
                                                             float magnitude, int duration, int fadeDuration,
                                                             int fadeInDuration, boolean fadeOutInDistance) {
        GSLScreenShakeEntity.createScreenShake(level, position, radius, magnitude, duration, fadeDuration,
                fadeInDuration, fadeOutInDistance);
    }

    @Redirect(
            method = "tick()V",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/gametechbc/spelllib/entity/GSLScreenShakeEntity;createScreenShake(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/phys/Vec3;FFIIIZ)V",
                    ordinal = 2
            ),
            remap = false
    )
    private static void vonix$redirectTickCreateScreenShake2(Level level, Vec3 position, float radius,
                                                             float magnitude, int duration, int fadeDuration,
                                                             int fadeInDuration, boolean fadeOutInDistance) {
        GSLScreenShakeEntity.createScreenShake(level, position, radius, magnitude, duration, fadeDuration,
                fadeInDuration, fadeOutInDistance);
    }

    @Redirect(
            method = "tick()V",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/gametechbc/spelllib/entity/GSLScreenShakeEntity;createScreenShake(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/phys/Vec3;FFIIIZ)V",
                    ordinal = 3
            ),
            remap = false
    )
    private static void vonix$redirectTickCreateScreenShake3(Level level, Vec3 position, float radius,
                                                             float magnitude, int duration, int fadeDuration,
                                                             int fadeInDuration, boolean fadeOutInDistance) {
        GSLScreenShakeEntity.createScreenShake(level, position, radius, magnitude, duration, fadeDuration,
                fadeInDuration, fadeOutInDistance);
    }

    @Redirect(
            method = "onAntiMagic(Lio/redspace/ironsspellbooks/api/magic/MagicData;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/gametechbc/spelllib/entity/GSLScreenShakeEntity;createScreenShake(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/phys/Vec3;FFIIIZ)V"
            ),
            remap = false
    )
    private static void vonix$redirectAntiMagicCreateScreenShake(Level level, Vec3 position, float radius,
                                                                 float magnitude, int duration, int fadeDuration,
                                                                 int fadeInDuration, boolean fadeOutInDistance) {
        GSLScreenShakeEntity.createScreenShake(level, position, radius, magnitude, duration, fadeDuration,
                fadeInDuration, fadeOutInDistance);
    }
}
