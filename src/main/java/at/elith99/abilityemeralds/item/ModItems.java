package at.elith99.abilityemeralds.item;

import at.elith99.abilityemeralds.AbilityEmeralds;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AbilityEmeralds.MOD_ID);

    public static final DeferredItem<Item> SPEED_EMERALD = ITEMS.register("speedemerald",
            ()-> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }

}
