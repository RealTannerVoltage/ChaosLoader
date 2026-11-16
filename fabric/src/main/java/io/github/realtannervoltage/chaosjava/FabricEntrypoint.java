package io.github.realtannervoltage.chaosjava;

import net.fabricmc.api.ModInitializer;
import org.slf4j.LoggerFactory;

public final class FabricEntrypoint implements ModInitializer {
    @Override
    public void onInitialize() {
        LoggerFactory.getLogger(ChaosLoader.MOD_NAME).info(ChaosLoader.LOADED_MESSAGE);
    }
}
