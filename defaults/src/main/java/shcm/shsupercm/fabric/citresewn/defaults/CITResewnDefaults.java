package shcm.shsupercm.fabric.citresewn.defaults;

public class CITResewnDefaults {
    /**
     * Shared client setup, called by each loader's entrypoint.
     */
    public static void init() {
        CITResewnDefaultsCompatAPI.initAll();
    }
}
