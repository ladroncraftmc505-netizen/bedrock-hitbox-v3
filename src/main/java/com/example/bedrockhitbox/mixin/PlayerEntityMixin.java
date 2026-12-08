package com.example.bedrockhitbox.mixin;

import com.example.bedrockhitbox.ElytraState;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
	@Inject(method = "getDimensions", at = @At("HEAD"), cancellable = true)
	private void bedrockhitbox$dimensions(EntityPose pose, CallbackInfoReturnable<EntityDimensions> cir) {
		if (ElytraState.enabled && pose == EntityPose.FALL_FLYING) {
			cir.setReturnValue(EntityDimensions.changing(0.6F, 1.8F));
		}
	}

	@Inject(method = "getActiveEyeHeight", at = @At("HEAD"), cancellable = true)
	private void bedrockhitbox$eyeHeight(EntityPose pose, EntityDimensions dimensions, CallbackInfoReturnable<Float> cir) {
		if (ElytraState.enabled && pose == EntityPose.FALL_FLYING) {
			cir.setReturnValue(1.62F);
		}
	}
}
