package getta.gettaroo.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import getta.gettaroo.config.Configs;
import getta.gettaroo.config.FeatureToggle;
import net.minecraft.client.MinecraftClient;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {

    @Inject(method = "getWindowTitle", at = @At("HEAD"), cancellable = true)
    private void changeWindowTitle(CallbackInfoReturnable<String> cir) {
        if (FeatureToggle.WINDOW_NAME.getBooleanValue()) {
            cir.setReturnValue(Configs.Utils.WINDOW_NAME.getStringValue());
        }
    }
}
