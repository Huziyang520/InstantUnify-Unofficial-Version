package com.huziyang520.instantunify;

import com.huziyang.neoconfigurationscreenport.api.ListElements;
import com.huziyang.neoconfigurationscreenport.forge.ConfigScreenRegistration;
import net.minecraftforge.common.MinecraftForge;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;

/**
 * Client only entry point of the native configuration screen.
 */
public final class ClientSetup {

    /** The section path the port resolves a list element factory by; it must include the section. */
    private static final String[] LIST_PATHS = {
            "lists.blacklist", "lists.whitelist",
            "mods.preferredMods", "mods.blacklistMods", "mods.exemptMods", "mods.blacklistItems",
            "mods.alternatives", "mods.namespaceAliases"
    };

    private ClientSetup() {
    }

    public static void init() {
        for (String path : LIST_PATHS) {
            ListElements.register(InstantUnify.MOD_ID, path, () -> "");
        }
        ConfigScreenRegistration.register(InstantUnify.MOD_ID, ConfigurationScreen::new);
        MinecraftForge.EVENT_BUS.register(new ConfigScreenRefreshHandler());
    }
}
