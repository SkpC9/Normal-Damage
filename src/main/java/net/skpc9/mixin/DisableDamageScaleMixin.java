package net.skpc9.mixin;

import net.minecraft.entity.damage.DamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DamageSource.class)
public class DisableDamageScaleMixin {
	@Inject(method = "isScaledWithDifficulty", at = @At("HEAD"), cancellable = true)
	private void injected(CallbackInfoReturnable<Boolean> cir) {
		cir.setReturnValue(false);
	}
}