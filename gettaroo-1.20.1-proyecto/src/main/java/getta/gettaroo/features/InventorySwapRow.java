package getta.gettaroo.features;

import getta.gettaroo.Constants;
import getta.gettaroo.config.Configs;
import net.minecraft.client.MinecraftClient;
import net.minecraft.screen.slot.SlotActionType;

public class InventorySwapRow {

    public static void swapRouletteCurrent(MinecraftClient client, boolean reverse) {
        int[] rows = reverse ? new int[]{9, 18, 27} : new int[]{27, 18, 9};
        for (int i = 0; i < Constants.INVENTORY_ROW_SLOTS; i++) {
            for (int row : rows) {
                swap(client, row + i, i);
            }
        }
    }

    public static void swapCustomRow(MinecraftClient client) {
        String value = Configs.Utils.CUSTOM_SWAP_ROW.getStringValue();
        int row = value.equals("3") ? 18 : value.equals("4") ? 9 : 27;
        for (int i = 0; i < Constants.INVENTORY_ROW_SLOTS; i++) {
            swap(client, row + i, i);
        }
    }

    private static void swap(MinecraftClient client, int slot, int hotbarIndex) {
        client.interactionManager.clickSlot(client.player.playerScreenHandler.syncId, slot, hotbarIndex, SlotActionType.SWAP, client.player);
    }
}
