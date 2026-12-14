package getta.gettaroo;

import fi.dy.masa.malilib.event.InitializationHandler;
import net.fabricmc.api.ClientModInitializer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Gettaroo implements ClientModInitializer {

    public static final Logger logger = LogManager.getLogger(Constants.MOD_ID);

    @Override
    public void onInitializeClient() {
        InitializationHandler.getInstance().registerInitializationHandler(new InitHandler());
        logger.info("onInitializeClient(): Mod initialized");
    }
}
