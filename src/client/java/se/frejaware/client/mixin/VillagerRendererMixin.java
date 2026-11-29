package se.frejaware.client.mixin;

import net.minecraft.client.renderer.entity.VillagerRenderer;
import net.minecraft.client.renderer.entity.state.VillagerRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.npc.villager.Villager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import se.frejaware.client.Model.Villager.VillagerVariantHolder;
import se.frejaware.client.Model.Villager.VillagerVariants;

@Mixin(VillagerRenderer.class)
public abstract class VillagerRendererMixin {
	@Inject(method = "getTextureLocation(Lnet/minecraft/client/renderer/entity/state/VillagerRenderState;)Lnet/minecraft/resources/Identifier;", at = @At("HEAD"), cancellable = true)
	private void frejaware$texture(VillagerRenderState state, CallbackInfoReturnable<Identifier> callbackInfoReturnable) {
		Identifier texture = VillagerVariants.texture(state);
		if (texture != null) {
			callbackInfoReturnable.setReturnValue(texture);
		}
	}

	@Inject(method = "extractRenderState", at = @At("TAIL"))
	private void frejaware$extract(Villager entity, VillagerRenderState state, float partialTick, CallbackInfo ci) {
		((VillagerVariantHolder) state).frejaware$setVariant(entity.getUUID().hashCode());
	}
}