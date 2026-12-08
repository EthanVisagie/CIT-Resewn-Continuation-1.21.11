package shcm.shsupercm.fabric.citresewn.defaults.cit;

import net.minecraft.world.item.ItemStack;
import shcm.shsupercm.fabric.citresewn.cit.CIT;
import shcm.shsupercm.fabric.citresewn.cit.CITContext;
import shcm.shsupercm.fabric.citresewn.defaults.cit.types.TypeArmor;
import shcm.shsupercm.fabric.citresewn.defaults.cit.types.TypeItem;

public final class ArmorTrimRendering {
    private ArmorTrimRendering() {
    }

    public static boolean shouldRenderTrims(ItemStack stack) {
        CITContext context = new CITContext(stack, null, null);

        if (TypeArmor.CONTAINER.active()) {
            CIT<TypeArmor> armorCit = TypeArmor.CONTAINER.getCIT(context);
            if (armorCit != null && !armorCit.type.showTrims)
                return false;
        }

        if (TypeItem.CONTAINER.active()) {
            CIT<TypeItem> itemCit = TypeItem.CONTAINER.getCIT(context);
            if (itemCit != null && !itemCit.type.showTrims)
                return false;
        }

        return true;
    }
}