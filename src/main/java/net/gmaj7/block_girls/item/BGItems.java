package net.gmaj7.block_girls.item;

import net.gmaj7.block_girls.BlockGirls;
import net.gmaj7.block_girls.item.customItem.ChangeBook;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BGItems {
    public static final DeferredRegister.Items ITEM = DeferredRegister.createItems(BlockGirls.MODID);

    public static final DeferredItem<Item> CHANGE_BOOK = ITEM.registerItem("change_book",
            properties -> new ChangeBook(properties.stacksTo(1)));
}
