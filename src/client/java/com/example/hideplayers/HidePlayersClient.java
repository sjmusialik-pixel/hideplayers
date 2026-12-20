package com.example.hideplayers;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import org.lwjgl.glfw.GLFW;

public class HidePlayersClient implements ClientModInitializer {
    public static boolean hidden = false;
    private static KeyBinding toggleKey;

    /** Czy ten byt ma być niewidoczny i pomijany w interakcjach. */
    public static boolean shouldIgnore(Entity e) {
        if (!hidden) return false;
        // działamy tylko na bytach po stronie klienta (nie na serwerze wewnętrznym)
        if (!e.getWorld().isClient) return false;

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || e == mc.player) return false;

        if (e instanceof PlayerEntity) return true;

        if (e.getType().isIn(EntityTypeTags.BOATS)) {
            // własna łódź zostaje widoczna
            if (mc.player.getVehicle() == e) return false;
            for (Entity passenger : e.getPassengerList()) {
                if (passenger instanceof PlayerEntity && passenger != mc.player) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.hideplayers.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_M,
                "category.hideplayers"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                hidden = !hidden;
                if (client.player != null) {
                    client.player.sendMessage(
                            Text.literal("Gracze: " + (hidden ? "UKRYCI" : "widoczni")), true);
                }
            }
        });

        AttackEntityCallback.EVENT.register((player, world, hand, entity, hit) ->
                shouldIgnore(entity) ? ActionResult.FAIL : ActionResult.PASS);
        UseEntityCallback.EVENT.register((player, world, hand, entity, hit) ->
                shouldIgnore(entity) ? ActionResult.FAIL : ActionResult.PASS);
    }
}
