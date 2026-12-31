package com.pulsevisual.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class PulseVisualClient implements ClientModInitializer {

    private static KeyBinding openMenu;

    @Override
    public void onInitializeClient() {

        System.out.println("[PULSE VISUAL] Client initialized!");

        PulseConfig.load();

        openMenu = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.pulsevisual.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.MISC
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            if (client.player == null) {
                return;
            }

            while (openMenu.wasPressed()) {

                if (client.currentScreen instanceof PulseScreen) {
                    client.setScreen(null);
                } else {
                    client.setScreen(new PulseScreen());
                }

                System.out.println("[PULSE VISUAL] Menu key pressed!");
            }
        });
    }
}
