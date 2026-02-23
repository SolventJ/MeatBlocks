package com.solventj.meatblocks;

import com.solventj.meatblocks.block.NeoModBlocks;
import com.solventj.meatblocks.item.NeoModCreativeModeTabs;
import com.solventj.meatblocks.item.NeoModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class MeatBlocks {

    public MeatBlocks(IEventBus eventBus) {

        // This method is invoked by the NeoForge mod loader when it is ready
        // to load your mod. You can access NeoForge and Common code in this
        // project.

        // Use NeoForge to bootstrap the Common mod.
        Constants.LOG.info("Hello NeoForge world!");
        CommonClass.init();

        NeoModCreativeModeTabs.register(eventBus);
        NeoModItems.register(eventBus);
        NeoModBlocks.register(eventBus);
    }
}
