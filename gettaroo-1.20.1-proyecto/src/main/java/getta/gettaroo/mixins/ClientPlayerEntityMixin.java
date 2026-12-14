package getta.gettaroo.mixins;

import net.minecraft.registry.Registries;

import getta.gettaroo.config.Cheats;
import getta.gettaroo.config.Configs;
import getta.gettaroo.config.FeatureToggle;
import getta.gettaroo.features.MovementSpeed;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {

    @Shadow @Final protected MinecraftClient client;


    @Inject(method = "dropSelectedItem", at=@At("HEAD"), cancellable = true)
    public void cancelDrop(boolean dropEntireStack, CallbackInfoReturnable<Boolean> cir){

        Identifier held = Registries.ITEM.getId(client.player.getInventory().getMainHandStack().getItem());
        for (String item : Configs.Lists.PREVENT_DROPPING_LIST.getStrings()) {
            if (held.equals(Identifier.tryParse(item))) {
                cir.setReturnValue(false);
                return;
            }
        }
    }




    

    

    @Inject(method = "shouldSlowDown", at = @At("HEAD"), cancellable = true)
    public void shouldSlowDown(CallbackInfoReturnable<Boolean> cir){
        if(FeatureToggle.FAST_SHIFT.getBooleanValue()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "showsDeathScreen", at = @At("HEAD"),cancellable = true)
    public void showsDeathScreen(CallbackInfoReturnable<Boolean> cir){
        if(FeatureToggle.SHOW_DEATH_SCREEN.getBooleanValue()) {
            cir.setReturnValue(false);
        }
    }
    int i = 0;
    @Inject(method = "tickMovement", at = @At("HEAD"))
    public void spider(CallbackInfo ci){

        if(Cheats.JETPACK.getBooleanValue()) {
            if(client.player.input.jumping) {
                int amount = (int) Configs.Utils.JETPACK_SPEED.getDoubleValue();
                for(int i = 0; i < amount; i++) {
                    client.player.jump();
                }
            }
        }

        if(Cheats.GIGAJUMP.getBooleanValue()) {
            if (client.player.isFallFlying()) {

                Vec3d velocity = client.player.getVelocity();

                client.player.setVelocity(velocity.x, MovementSpeed.checkMovement(client.player).y, velocity.z);
            }
        }

        if(Cheats.SPIDER.getBooleanValue()) {

            ClientPlayerEntity player = client.player;
            if (!player.horizontalCollision)
                return;

            Vec3d velocity = player.getVelocity();
            if (velocity.y >= 0.2)
                return;

            player.setVelocity(velocity.x, 0.2, velocity.z);
        }

    }

    @Inject(method = "tickMovement", at = @At("HEAD"))
    public void removeFall(CallbackInfo ci){

        if(Cheats.FALL_DAMAGE.getBooleanValue()) {

            ClientPlayerEntity player = client.player;
            if (player.fallDistance <= (player.isFallFlying() ? 1 : 2))
                return;
            if (player.isFallFlying() && player.isSneaking()
                    && !isFallingFastEnoughToCauseDamage(player))
                return;

            player.networkHandler.sendPacket(new PlayerMoveC2SPacket.OnGroundOnly(true));
        }
    }

    private boolean isFallingFastEnoughToCauseDamage(ClientPlayerEntity player)
    {
        return player.getVelocity().y < -0.5;
    }
}


