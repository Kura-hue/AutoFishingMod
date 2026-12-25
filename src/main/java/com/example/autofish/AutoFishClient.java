package com.example.autofish;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class AutoFishClient implements ClientModInitializer {
    public static Config config;
    private static final Fisher FISHER = new Fisher();

    @Override
    public void onInitializeClient() {
        config = Config.load();

        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath("autofish", "main"));
        KeyMapping toggle = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.autofish.toggle", InputConstants.Type.KEYBOARD, InputConstants.KEY_G, category));
        KeyMapping menu = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.autofish.menu", InputConstants.Type.KEYBOARD, InputConstants.KEY_H, category));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggle.consumeClick()) toggle(client);
            while (menu.consumeClick()) client.gui.setScreen(new AutoFishScreen());
            FISHER.tick(client);
        });
    }

    public static void toggle(Minecraft client) {
        config.enabled = !config.enabled;
        config.save();
        FISHER.reset();
        if (client.player != null) {
            client.player.sendOverlayMessage(Component.literal(
                    config.enabled ? "§aAuto Fish: ON" : "§cAuto Fish: OFF"));
        }
    }
}
