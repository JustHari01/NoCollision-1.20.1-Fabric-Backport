package dev.justhari.nocollision.mixin;

import dev.justhari.nocollision.CollisionPolicy;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
abstract class CrammingMixin {
    @Inject(method="tickCramming",at=@At("HEAD"),cancellable=true)
    private void skipNearbySearch(CallbackInfo ci) {
        if(CollisionPolicy.skip((LivingEntity)(Object)this)) ci.cancel();
    }
}
