package net.mehvahdjukaar.heartstone.neoforge;

import net.mehvahdjukaar.heartstone.Heartstone;
import net.mehvahdjukaar.heartstone.HeartstoneItem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

public class HeartstoneCurio implements ICurioItem {

    public static void register() {
        CuriosApi.registerCurio(Heartstone.HEARTSTONE_ITEM.get(), new HeartstoneCurio());
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        if (slotContext.entity() instanceof Player p) HeartstoneItem.mendCrackIfBound(stack, p);
    }

}
