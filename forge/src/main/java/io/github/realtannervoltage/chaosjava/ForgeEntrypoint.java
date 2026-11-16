package io.github.realtannervoltage.chaosjava;

import net.minecraftforge.fml.common.Mod;
import org.slf4j.LoggerFactory;

@Mod(ChaosLoader.MOD_ID)
public final class ForgeEntrypoint {
    public ForgeEntrypoint() {
        LoggerFactory.getLogger(ChaosLoader.MOD_NAME).info(ChaosLoader.LOADED_MESSAGE);
    }
}
