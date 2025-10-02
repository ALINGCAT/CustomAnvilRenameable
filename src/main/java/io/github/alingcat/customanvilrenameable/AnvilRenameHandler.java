package io.github.alingcat.customanvilrenameable;

import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CustomAnvilRenameableMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class AnvilRenameHandler {

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            var player = event.player;
            var uuid = player.getUUID();
            if (player.containerMenu instanceof AnvilMenu menu) {
                var left = menu.getSlot(0).getItem();
                if (isContained(left)) {
                    var name = left.getDisplayName().getString();
                    menu.setItemName(name.substring(1, name.length() - 1));
                }
            }
        }
    }

    @SubscribeEvent
    public static void onAnvilUpdate(AnvilUpdateEvent event) {
        ItemStack left = event.getLeft();
        var nameTxt = event.getName();
        if (left.isEmpty() || nameTxt == null || nameTxt.isEmpty()) return;
        var text = "[" + nameTxt + "]";
        if (Config.BlacklistMode.get() == isContained(left)) {
            if (!left.getDisplayName().getString().equals(text)) {
                event.setOutput(ItemStack.EMPTY);
                event.setCanceled(true);
            }
        }
    }

    private static boolean isContained(ItemStack stack) {
        var item = stack.getItem();
        var mod = item.getCreatorModId(stack);
        return Config.ModsList.get().contains(mod) ||
                Config.ItemsList.get().contains(mod + ":" + item);
    }
}