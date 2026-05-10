package wdfeer.adamantite.datagen

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider
import wdfeer.adamantite.*

class BlockLootTableProvider(
    dataOutput: FabricDataOutput
) : FabricBlockLootTableProvider(dataOutput) {
    override fun generate() {
        addDrop(deepslateAdamantiteOre, adamantiteNugget)
        addDrop(deepslateTitaniumOre, titaniumNugget)
        addDrop(adamantiteBlock, adamantiteBlock)
        addDrop(titaniumBlock, titaniumBlock)
    }
}