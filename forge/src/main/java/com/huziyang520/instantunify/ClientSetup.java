package com.huziyang520.instantunify;

import com.huziyang.neoconfigurationscreenport.api.ListElements;
import com.huziyang.neoconfigurationscreenport.forge.ConfigScreenRegistration;
import net.minecraftforge.common.MinecraftForge;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;

/**
 * Client only entry point of the native configuration screen.
 */
public final class ClientSetup {

    private ClientSetup() {
    }

    public static void init() {
        // The port looks a root-level list up as "<modId>.<key>", so the registration uses the bare key.
        for (String key : InstantUnifyConfig.LIST_KEYS) {
            ListElements.register(InstantUnify.MOD_ID, key, () -> "");
        }
        ConfigScreenRegistration.register(InstantUnify.MOD_ID, ConfigurationScreen::new);
        MinecraftForge.EVENT_BUS.register(new ConfigScreenRefreshHandler());
    }
}
