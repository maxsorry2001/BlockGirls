package net.gmaj7.block_girls.gui.menu;

import net.gmaj7.block_girls.entity.custom.customGirls.FletchingTable;
import net.gmaj7.block_girls.gui.BGMenuTypes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class FletchingTableMenu extends AbstractContainerMenu {
    private final Level level;
    private final FletchingTable girl;

    public FletchingTableMenu(int containerId, Inventory inventory, RegistryFriendlyByteBuf extraData) {
        this(containerId, inventory, extraData.readVarInt());
    }

    public FletchingTableMenu(int containerId, Inventory inventory, int girlId){
        super(BGMenuTypes.FLETCHING_TABLE_MENU.get(), containerId);
        this.level = inventory.player.level();
        this.girl = resolveGirl(level, girlId);
    }


    public boolean getFiredArrow(){
        return girl.getFiredArrow();
    }

    public void changeFiredArrow(){
        girl.changeFiredArrow();
    }

    @Override
    public ItemStack quickMoveStack(Player player, int slotIndex) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return girl.isAlive();
    }

    @Override
    public boolean clickMenuButton(Player player, int buttonId) {
        if(buttonId == 0) {
            changeFiredArrow();
            return true;
        }
        return false;
    }

    private static FletchingTable resolveGirl(Level level, int girlId) {
        Entity e = level.getEntity(girlId);
        return e instanceof FletchingTable g ? g : null;
    }
}
