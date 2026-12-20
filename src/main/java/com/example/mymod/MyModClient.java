package com.example.mymod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class MyModClient implements ClientModInitializer {
    public static KeyBinding openMenuKey;
    public static boolean nightVisionEnabled = false;
    private static Double originalGamma = null;

    @Override
    public void onInitializeClient() {
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.mymod.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_J,
                "category.mymod"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new MyModScreen());
                }
            }
        });
    }

    public static void toggleNightVision(net.minecraft.client.MinecraftClient client) {
        if (client == null || client.options == null) return;

        if (!nightVisionEnabled) {
            originalGamma = client.options.getGamma().getValue();
            client.options.getGamma().setValue(10.0);
            nightVisionEnabled = true;
        } else {
            if (originalGamma != null) {
                client.options.getGamma().setValue(originalGamma);
            }
            originalGamma = null;
            nightVisionEnabled = false;
        }
    }
}
