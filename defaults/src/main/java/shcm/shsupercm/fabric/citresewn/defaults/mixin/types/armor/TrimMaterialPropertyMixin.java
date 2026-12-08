package shcm.shsupercm.fabric.citresewn.defaults.mixin.types.armor;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.select.TrimMaterialProperty;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import shcm.shsupercm.fabric.citresewn.defaults.cit.ArmorTrimRendering;

@Mixin(TrimMaterialProperty.class)
public class TrimMaterialPropertyMixin {
    @Inject(method = "get", at = @At("HEAD"), cancellable = true)
    private void citresewn$hideArmorTrimInItemModel(ItemStack stack, ClientLevel level, LivingEntity entity, int seed, ItemDisplayContext displayContext, CallbackInfoReturnable<ResourceKey<TrimMaterial>> cir) {
        if (!ArmorTrimRendering.shouldRenderTrims(stack))
            cir.setReturnValue(null);
    }
}