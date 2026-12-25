package shcm.shsupercm.fabric.citresewn.platform.neoforge;

import net.minecraft.commands.CommandSourceStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import shcm.shsupercm.fabric.citresewn.CITResewn;
import shcm.shsupercm.fabric.citresewn.CITResewnCommand;
import shcm.shsupercm.fabric.citresewn.config.CITResewnConfigScreenFactory;
import shcm.shsupercm.fabric.citresewn.defaults.CITResewnDefaults;
import shcm.shsupercm.fabric.citresewn.platform.Platform;

/**
 * NeoForge entrypoint.
 */
@Mod(value = "citresewn", dist = Dist.CLIENT)
public class CITResewnNeoForge {
    public CITResewnNeoForge(ModContainer container) {
        CITResewn.init();
        CITResewnDefaults.init();

        NeoForge.EVENT_BUS.addListener(RegisterClientCommandsEvent.class, event ->
                event.getDispatcher().register(CITResewnCommand.<CommandSourceStack>build((source, message) -> source.sendSuccess(() -> message, false))));

        if (Platform.isModLoaded("cloth-config2"))
            container.registerExtensionPoint(IConfigScreenFactory.class, (mod, parent) -> CITResewnConfigScreenFactory.create(parent));
    }
}
