package com.example.hideplayers.mixin;

import com.example.hideplayers.HidePlayersClient;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Inject(method = "canHit", at = @At("HEAD"), cancellable = true)
    private void hideplayers$noHit(CallbackInfoReturnable<Boolean> cir) {
        if (HidePlayersClient.shouldIgnore((LivingEntity) (Object) this)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "isPushable", at = @At("HEAD"), cancellable = true)
    private void hideplayers$noPush(CallbackInfoReturnable<Boolean> cir) {
        if (HidePlayersClient.shouldIgnore((LivingEntity) (Object) this)) {
            cir.setReturnValue(false);
        }
    }
}
