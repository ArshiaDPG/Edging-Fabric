package org.digitalpear.edging.client;

import me.shedaniel.autoconfig.AutoConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.digitalpear.edging.EdgingConfig;

public class EdgingClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        UseItemCallback.EVENT.register((player, level, interactionHand) -> {
            EdgingConfig config = AutoConfig.getConfigHolder(EdgingConfig.class).getConfig();
            if (!config.modEvenEnabled){
                return InteractionResult.PASS;
            }
            ItemStack stack = player.getItemInHand(interactionHand);
            if (stack.is(Items.TROPICAL_FISH_BUCKET)){
                return InteractionResult.FAIL;
            }
            return InteractionResult.PASS;
        });

        UseEntityCallback.EVENT.register((player, level, interactionHand, entity, entityHitResult) -> {
            EdgingConfig config = AutoConfig.getConfigHolder(EdgingConfig.class).getConfig();
            if (!config.modEvenEnabled){
                return InteractionResult.PASS;
            }
            ItemStack stack = player.getItemInHand(interactionHand);
            return stack.is(Items.TROPICAL_FISH_BUCKET) ? InteractionResult.FAIL : InteractionResult.PASS;
        });
    }
}
