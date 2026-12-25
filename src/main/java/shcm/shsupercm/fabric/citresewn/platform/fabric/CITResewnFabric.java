package shcm.shsupercm.fabric.citresewn.platform.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.loader.api.FabricLoader;
import shcm.shsupercm.fabric.citresewn.CITResewn;
import shcm.shsupercm.fabric.citresewn.CITResewnCommand;

/**
 * Fabric entrypoint.
 */
public class CITResewnFabric implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        CITResewn.init();

        if (FabricLoader.getInstance().isModLoaded("fabric-command-api-v2"))
            Commands.register();
    }

    /**
     * Kept apart so Fabric API classes only load when it's present.
     */
    private static class Commands {
        static void register() {
            ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
                    dispatcher.register(CITResewnCommand.<FabricClientCommandSource>build(FabricClientCommandSource::sendFeedback)));
        }
    }
}
