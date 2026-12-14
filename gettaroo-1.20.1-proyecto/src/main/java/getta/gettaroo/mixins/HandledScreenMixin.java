package getta.gettaroo.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import getta.gettaroo.config.Configs;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.registry.Registries;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Identifier;

@Mixin(HandledScreen.class)
public class HandledScreenMixin {

    @Shadow protected Slot focusedSlot;

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void stopDropping(int keyCode, int scanCode, int modifiers, CallbackInfoReturnable<Boolean> cir) {
        if (focusedSlot == null || !MinecraftClient.getInstance().options.dropKey.matchesKey(keyCode, scanCode)) {
            return;
        }
        Identifier id = Registries.ITEM.getId(focusedSlot.getStack().getItem());
        for (String item : Configs.Lists.PREVENT_DROPPING_LIST.getStrings()) {
            if (id.equals(Identifier.tryParse(item))) {
                cir.setReturnValue(true);
                return;
            }
        }
    }
}
