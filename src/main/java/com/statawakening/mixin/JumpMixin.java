package com.statawakening.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class JumpMixin {

    @Inject(method = "jump", at = @At("TAIL"))
    private void statawakening$onJump(CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (self instanceof PlayerEntity player && !player.getWorld().isClient()) {
            // TODO: Вставьте сюда вызов вашего метода начисления прыжков из Stats / StatData
            // Например: Stats.addJump(player);
        }
    }
}
