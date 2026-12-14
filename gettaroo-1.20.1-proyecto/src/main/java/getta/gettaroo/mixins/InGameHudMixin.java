package getta.gettaroo.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import getta.gettaroo.config.FeatureToggle;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.scoreboard.ScoreboardObjective;

@Mixin(InGameHud.class)
public class InGameHudMixin {

    @Inject(method = "renderScoreboardSidebar", at = @At("HEAD"), cancellable = true)
    private void hideScoreBoard(DrawContext context, ScoreboardObjective objective, CallbackInfo ci) {
        if (FeatureToggle.HIDE_SCOREBOARD.getBooleanValue()) {
            ci.cancel();
        }
    }
}
