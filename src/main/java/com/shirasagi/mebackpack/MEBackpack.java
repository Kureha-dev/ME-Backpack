package com.shirasagi.mebackpack;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import com.shirasagi.mebackpack.item.MEBackpackItem;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(MEBackpack.MODID)
public class MEBackpack {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "me_backpack";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

   public static final class ModItems {
       public static final DeferredRegister.Items ITEMS=
               DeferredRegister.createItems(MEBackpack.MODID);
       public static final DeferredItem<MEBackpackItem> ME_BACKPACK =
               ITEMS.register(
                       "me_backpack",
                       () -> new MEBackpackItem(new Item.Properties().stacksTo(1))
               );
       private ModItems() {}
   }


    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public MEBackpack(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.ITEMS.register(modEventBus);
        modEventBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.ME_BACKPACK);
        }
    }
}
