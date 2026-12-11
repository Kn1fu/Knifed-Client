package dev.knifed.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class KnifedClient implements ClientModInitializer {
    public static final String MOD_ID = "knifed";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("Knifed Client initialized — Emerald Edition");
        // Next: register the ClickGUI keybind and HUD modules.
    }
}
