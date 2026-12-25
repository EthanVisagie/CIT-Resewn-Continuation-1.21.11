package shcm.shsupercm.fabric.citresewn.defaults.mixin.types.enchantment;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.builders.UVPair;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import shcm.shsupercm.fabric.citresewn.cit.CIT;
import shcm.shsupercm.fabric.citresewn.defaults.cit.types.TypeEnchantment;

import java.util.List;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.resources.model.geometry.ItemQuads;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemDisplayContext;

@Mixin(targets = "net.minecraft.client.renderer.item.ItemStackRenderState$LayerRenderState")
public class ItemRenderStateLayerMixin {
    @Shadow @Final ItemStackRenderState this$0;

    @WrapOperation(
            method = "submit",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitItem(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/item/ItemDisplayContext;III[ILnet/minecraft/client/resources/model/geometry/ItemQuads;Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V"
            )
    )
    private void citresewn$submitEnchantmentGlint(
            SubmitNodeCollector commandQueue,
            PoseStack matrices,
            ItemDisplayContext displayContext,
            int light,
            int overlay,
            int batchingIndex,
            int[] tints,
            ItemQuads quads,
            ItemStackRenderState.FoilType glint,
            Operation<Void> original
    ) {
        List<CIT<TypeEnchantment>> enchantments = ((TypeEnchantment.CITEnchantmentRenderState) this.this$0).citresewn$getTypeEnchantments();
        if (enchantments.isEmpty()) {
            original.call(commandQueue, matrices, displayContext, light, overlay, batchingIndex, tints, quads, glint);
            return;
        }

        boolean keepVanillaGlint = glint != ItemStackRenderState.FoilType.NONE && enchantments.stream().anyMatch(cit -> cit.type.useGlint);
        original.call(commandQueue, matrices, displayContext, light, overlay, batchingIndex, tints, quads, keepVanillaGlint ? glint : ItemStackRenderState.FoilType.NONE);
        // World item displays can use the GUI context too. With improved transparency the level draws blended
        // geometry through OIT pipelines, which the glint pipeline does not have, and would crash.
        boolean levelUsesOit = RenderSystem.isRenderingLevel && Minecraft.getInstance().gameRenderer.useImprovedTransparency();
        if (displayContext == ItemDisplayContext.GUI && !levelUsesOit) {
            int order = 1;
            for (CIT<TypeEnchantment> cit : enchantments) {
                commandQueue.order(order++).submitCustomGeometry(matrices, cit.type.getItemGlintLayer(false), (pose, vertices) -> {
                    for (BakedQuad quad : quads.all()) {
                        for (int i = 0; i < 4; i++) {
                            long uv = quad.packedUV(i);
                            vertices.addVertex(pose, quad.position(i)).setUv(UVPair.unpackU(uv), UVPair.unpackV(uv));
                        }
                    }
                });
            }
        }
    }
}
