package com.solventj.meatblocks;

import com.solventj.meatblocks.block.FabricModBlocks;
import com.solventj.meatblocks.item.FabricModCreativeModeTabs;
import net.fabricmc.api.ModInitializer;

public class MeatBlocks implements ModInitializer {
    
    @Override
    public void onInitialize() {
        
        // This method is invoked by the Fabric mod loader when it is ready
        // to load your mod. You can access Fabric and Common code in this
        // project.

        // Use Fabric to bootstrap the Common mod.
        Constants.LOG.info("Hello Fabric world!");
        CommonClass.init();

        FabricModCreativeModeTabs.register();
        FabricModBlocks.register();
    }
}
