package getta.gettaroo.mixins;

import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.WorldRenderer;

import getta.gettaroo.config.FeatureToggle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin {

    @Inject(method = "renderWeather", at = @At("HEAD"), cancellable = true)
    public void removeWeatherRender(LightmapTextureManager manager, float f, double d, double e, double g, CallbackInfo ci) {
        if (FeatureToggle.WEATHER_RENDERER.getBooleanValue()) {
            ci.cancel();
        }
    }
}
