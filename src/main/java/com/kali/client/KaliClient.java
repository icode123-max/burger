package com.kali.client;

import com.kali.client.config.KaliConfig;
import com.kali.client.gui.KaliClickGui;
import com.kali.client.module.ModuleManager;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public final class KaliClient implements ClientModInitializer {
    private static KeyMapping openGui;

    @Override
    public void onInitializeClient() {
        KaliConfig.load();

        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath("kali", "main"));
        openGui = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.kali.open_gui",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.consumeClick()) {
                if (client.screen instanceof KaliClickGui) client.setScreen(null);
                else client.setScreen(new KaliClickGui());
            }
        });

        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("kali", "hud"), (graphics, deltaTracker) -> {
            if (ModuleManager.byName("HUD Editor").map(m -> !m.enabled()).orElse(true)) return;
            if (ModuleManager.byName("Watermark").map(m -> m.enabled()).orElse(false)) {
                graphics.fill(8, 8, 112, 27, 0xAA090A10);
                graphics.fill(8, 8, 11, 27, 0xFFE33B50);
                graphics.drawString(clientFont(), "KALI CLIENT", 17, 14, 0xFFF2F2F7, false);
            }
            if (ModuleManager.byName("FPS Display").map(m -> m.enabled()).orElse(false)) {
                var client = net.minecraft.client.Minecraft.getInstance();
                graphics.drawString(clientFont(), "FPS: " + client.getFps(), 8, 34, 0xFFF2F2F7, true);
            }
            if (ModuleManager.byName("Coordinates").map(m -> m.enabled()).orElse(false)) {
                var client = net.minecraft.client.Minecraft.getInstance();
                if (client.player != null) {
                    String coords = String.format("XYZ: %.1f / %.1f / %.1f",
                            client.player.getX(), client.player.getY(), client.player.getZ());
                    graphics.drawString(clientFont(), coords, 8, 46, 0xFFF2F2F7, true);
                }
            }
            if (ModuleManager.byName("Array List").map(m -> m.enabled()).orElse(false)) {
                var enabled = ModuleManager.all().stream().filter(m -> m.enabled()).toList();
                int y = 8;
                for (var module : enabled) {
                    graphics.drawString(clientFont(), module.name(), 8, y, 0xFFE9A0AA, true);
                    y += 11;
                }
            }
        });
    }

    private static net.minecraft.client.gui.Font clientFont() {
        return net.minecraft.client.Minecraft.getInstance().font;
    }
}
