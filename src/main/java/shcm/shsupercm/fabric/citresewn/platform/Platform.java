package shcm.shsupercm.fabric.citresewn.platform;

import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Everything the shared code needs from the mod loader.<br>
 * This is the Fabric version. The NeoForge build swaps it for the class with the same name in the neoforge module, so keep both in sync.
 */
public final class Platform { private Platform() {}
    /**
     * An extension object registered by a mod.
     * @param namespace the mod's id, with CIT Resewn's own modules sharing "citresewn"
     */
    public record Provided<T>(String namespace, T entrypoint) {}

    public static boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    public static boolean isDevelopmentEnvironment() {
        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }

    public static Path getConfigDir() {
        return FabricLoader.getInstance().getConfigDir();
    }

    public static String getModVersion(String modId) {
        return FabricLoader.getInstance().getModContainer(modId).orElseThrow().getMetadata().getVersion().getFriendlyString();
    }

    /**
     * Safe to call while mixins are still being set up.
     */
    public static Set<String> getLoadedModIds() {
        return FabricLoader.getInstance().getAllMods().stream().map(mod -> mod.getMetadata().getId()).collect(Collectors.toSet());
    }

    public static <T> List<Provided<T>> getEntrypoints(String key, Class<T> type) {
        return FabricLoader.getInstance().getEntrypointContainers(key, type).stream().map(container -> {
            String namespace = container.getProvider().getMetadata().getId();
            return new Provided<>(namespace.equals("citresewn-defaults") ? "citresewn" : namespace, container.getEntrypoint());
        }).toList();
    }
}
