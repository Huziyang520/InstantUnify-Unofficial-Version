package com.huziyang520.instantunify;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/**
 * Rebuilds the derived state after the native configuration screen is left. The port saves through
 * ForgeConfigSpec.save(), which fires no ModConfigEvent, so the cache and the file layout are refreshed here.
 */
public final class ConfigScreenRefreshHandler {

    private static final String CONFIG_SCREEN_PACKAGE = "net.neoforged.neoforge.client.gui.ConfigurationScreen";
    private boolean inConfigScreen;

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Screen screen = Minecraft.getInstance().screen;
        boolean inConfig = screen != null && screen.getClass().getName().startsWith(CONFIG_SCREEN_PACKAGE);
        if (inConfigScreen && !inConfig) {
            ItemUnifier.reload();
            ConfigFileFormatter.format();
        }
        inConfigScreen = inConfig;
    }
}
