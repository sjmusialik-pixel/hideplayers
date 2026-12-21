package com.example.hideplayers.mixin;

import com.example.hideplayers.HidePlayersClient;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.function.Predicate;

@Mixin(World.class)
public class WorldMixin {
    @ModifyVariable(method = "getOtherEntities", at = @At("HEAD"), argsOnly = true)
    private Predicate<? super Entity> hideplayers$filter(Predicate<? super Entity> predicate) {
        if (predicate == null) {
            return e -> !HidePlayersClient.shouldIgnore(e);
        }
        return e -> predicate.test(e) && !HidePlayersClient.shouldIgnore(e);
    }
}
