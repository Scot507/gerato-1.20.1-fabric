package getta.gettaroo.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import getta.gettaroo.config.Configs;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.MiningToolItem;
import net.minecraft.item.PickaxeItem;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

@Mixin(MiningToolItem.class)
public class MiningToolItemMixin {

    @Inject(method = "getMiningSpeedMultiplier", at = @At("HEAD"), cancellable = true)
    private void instaMine(ItemStack stack, BlockState state, CallbackInfoReturnable<Float> cir) {
        if (!((Object) this instanceof PickaxeItem)) {
            return;
        }
        for (String block : Configs.Server.INSTA_MINE_BLOCKS.getStrings()) {
            Identifier id = Identifier.tryParse(block);
            if (id != null && state.isOf(Registries.BLOCK.get(id))) {
                cir.setReturnValue(38.28572F);
                return;
            }
        }
    }
}
