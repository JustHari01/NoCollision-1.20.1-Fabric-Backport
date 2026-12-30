package dev.justhari.nocollision.mixin;

import dev.justhari.nocollision.CollisionPolicy;
import java.util.function.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.predicate.entity.EntityPredicates;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityPredicates.class)
abstract class PushMixin {
    @Inject(method="canBePushedBy",at=@At("RETURN"),cancellable=true)
    private static void filterMobPushes(Entity source,CallbackInfoReturnable<Predicate<Entity>> result) {
        if(source.getWorld().isClient) return;
        if(CollisionPolicy.skip(source)) result.setReturnValue(other -> false);
        else result.setReturnValue(result.getReturnValue().and(other -> !CollisionPolicy.skip(other)));
    }
}
