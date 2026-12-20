package com.example.hideplayers.mixin;

import com.example.hideplayers.HidePlayersClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityMixin {
    @Inject(method = "collidesWith", at = @At("HEAD"), cancellable = true)
    private void hideplayers$noCollide(Entity other, CallbackInfoReturnable<Boolean> cir) {
        if (HidePlayersClient.shouldIgnore(other)) {
            cir.setReturnValue(false);
        }
    }
}
