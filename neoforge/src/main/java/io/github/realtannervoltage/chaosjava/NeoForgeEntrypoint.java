package io.github.realtannervoltage.chaosjava;

import net.neoforged.fml.common.Mod;
import org.slf4j.LoggerFactory;

@Mod(ChaosLoader.MOD_ID)
public final class NeoForgeEntrypoint {
    public NeoForgeEntrypoint() {
        LoggerFactory.getLogger(ChaosLoader.MOD_NAME).info(ChaosLoader.LOADED_MESSAGE);
    }
}
