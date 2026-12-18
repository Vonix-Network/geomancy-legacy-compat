package network.vonix.geomancylegacycompat.mixin;

import com.gametechbc.spelllib.entity.misc.GSLScreenShakeEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "com.gametechbc.gtbcs_geomancy_plus.entity.projectiles.petrivise_pillar.PetrivisePillarEntity", remap = false)
public abstract class PetrivisePillarEntityShakeRedirectMixin {
    @Redirect(
            method = "dealCollisionDamage()V",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/gametechbc/spelllib/entity/GSLScreenShakeEntity;createScreenShake(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/phys/Vec3;FFIIIZ)V"
            ),
            remap = false
    )
    private static void vonix$redirectCreateScreenShake(Level level, Vec3 position, float radius, float magnitude,
                                                        int duration, int fadeDuration, int fadeInDuration,
                                                        boolean fadeOutInDistance) {
        GSLScreenShakeEntity.createScreenShake(level, position, radius, magnitude, duration, fadeDuration,
                fadeInDuration, fadeOutInDistance);
    }
}
