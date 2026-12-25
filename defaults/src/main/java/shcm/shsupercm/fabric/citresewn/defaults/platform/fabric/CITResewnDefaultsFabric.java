package shcm.shsupercm.fabric.citresewn.defaults.platform.fabric;

import net.fabricmc.api.ClientModInitializer;
import shcm.shsupercm.fabric.citresewn.defaults.CITResewnDefaults;

/**
 * Fabric entrypoint.
 */
public class CITResewnDefaultsFabric implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        CITResewnDefaults.init();
    }
}
