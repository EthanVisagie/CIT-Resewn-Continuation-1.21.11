package shcm.shsupercm.fabric.citresewn.platform;

import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.fml.loading.FMLPaths;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Everything the shared code needs from the mod loader.<br>
 * This is the NeoForge version. It replaces the Fabric class with the same name, so keep both in sync.
 */
public final class Platform { private Platform() {}
    /**
     * An extension object registered by a mod.
     * @param namespace the mod's id, with CIT Resewn's own modules sharing "citresewn"
     */
    public record Provided<T>(String namespace, T entrypoint) {}

    public static boolean isModLoaded(String modId) {
        return getLoadedModIds().contains(toNeoForgeId(modId));
    }

    public static boolean isDevelopmentEnvironment() {
        return !FMLEnvironment.isProduction();
    }

    public static Path getConfigDir() {
        return FMLPaths.CONFIGDIR.get();
    }

    public static String getModVersion(String modId) {
        return ModList.get().getModContainerById(toNeoForgeId(modId)).orElseThrow().getModInfo().getVersion().toString();
    }

    /**
     * Safe to call while mixins are still being set up, when {@link ModList} doesn't exist yet.
     */
    public static Set<String> getLoadedModIds() {
        return FMLLoader.getCurrent().getLoadingModList().getMods().stream().map(mod -> mod.getModId()).collect(Collectors.toSet());
    }

    // Reuse the same service on reload so cleanup reaches the instance that handled the pack.
    private static final Map<Class<?>, List<?>> SERVICES = new HashMap<>();

    /**
     * NeoForge has no named entrypoints, so mods provide these as Java services instead.
     */
    @SuppressWarnings("unchecked") // Each entry is populated only with providers of its key type.
    public static synchronized <T> List<Provided<T>> getEntrypoints(String key, Class<T> type) {
        if (!type.getName().startsWith("shcm.shsupercm.fabric.citresewn."))
            return List.of();

        List<?> cached = SERVICES.get(type);
        if (cached != null)
            return (List<Provided<T>>) cached;

        List<Provided<T>> services = ServiceLoader.load(type, Platform.class.getClassLoader()).stream()
                .map(provider -> new Provided<>(namespaceOf(provider.type()), provider.get()))
                .toList();
        SERVICES.put(type, services);
        return services;
    }

    private static String namespaceOf(Class<?> type) {
        String module = type.getModule().getName();
        return module == null || module.startsWith("citresewn") ? "citresewn" : module;
    }

    private static String toNeoForgeId(String fabricId) {
        return fabricId.equals("cloth-config2") ? "cloth_config" : fabricId.replace('-', '_');
    }
}
