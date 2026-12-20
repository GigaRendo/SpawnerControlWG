package dev.spawnercontrol.mixin;

import dev.spawnercontrol.SpawnerContext;
import net.minecraft.world.entity.monster.Monster;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Monster.class)
public abstract class MonsterMixin {
    /** Region option "ignorelight": the light check passes while a flagged spawner is ticking. */
    @Inject(method = "isDarkEnoughToSpawn", at = @At("HEAD"), cancellable = true, require = 0)
    private static void sc$dark(CallbackInfoReturnable<Boolean> cir) {
        if (SpawnerContext.ignoreLight) cir.setReturnValue(true);
    }
}
