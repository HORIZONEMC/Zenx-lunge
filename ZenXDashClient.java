package dev.zenx.dash;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class ZenXDashClient implements ClientModInitializer {
    private static KeyBinding dashKey;
    private static long nextDashTimeMs = 0L;

    @Override
    public void onInitializeClient() {
        DashConfig.load();

        dashKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.zenx_dash.dash",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_V,
                KeyBinding.Category.MOVEMENT
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (dashKey.wasPressed()) {
                tryDash(client);
            }
        });
    }

    private static void tryDash(MinecraftClient client) {
        if (client.player == null || client.world == null || client.currentScreen != null) return;
        if (client.player.isSpectator() || client.player.isSleeping() || client.player.isUsingItem()) return;

        long now = System.currentTimeMillis();
        if (now < nextDashTimeMs) return;

        var player = client.player;
        var look = player.getRotationVector();
        double horizontalLength = Math.sqrt(look.x * look.x + look.z * look.z);
        if (horizontalLength < 0.001) return;

        double strength = DashConfig.get().strength;
        double x = (look.x / horizontalLength) * strength;
        double z = (look.z / horizontalLength) * strength;

        player.addVelocity(x, DashConfig.get().verticalBoost, z);
        player.velocityModified = true;

        nextDashTimeMs = now + DashConfig.get().cooldownMs;
    }
}
