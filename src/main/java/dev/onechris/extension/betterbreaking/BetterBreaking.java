package dev.onechris.extension.betterbreaking;


import org.geysermc.event.subscribe.Subscribe;
import org.geysermc.geyser.api.block.custom.CustomBlockData;
import org.geysermc.geyser.api.block.custom.component.BoxComponent;
import org.geysermc.geyser.api.block.custom.component.CustomBlockComponents;
import org.geysermc.geyser.api.block.custom.component.GeometryComponent;
import org.geysermc.geyser.api.block.custom.component.MaterialInstance;
import org.geysermc.geyser.api.event.lifecycle.GeyserDefineCustomBlocksEvent;
import org.geysermc.geyser.api.extension.Extension;

public class BetterBreaking implements Extension {

    @Subscribe
    public void onCustomBlocks(GeyserDefineCustomBlocksEvent event) {
        // Create custom block data: Obsidian, Crying Obsidian, Ancient Debris
        CustomBlockData obsidian = CustomBlockData.builder()
                .name("vanilla_obsidian")
                .includedInCreativeInventory(false)
                .components(CustomBlockComponents.builder()
                        .selectionBox(BoxComponent.fullBox())
                        .collisionBox(BoxComponent.fullBox())
                        .destructibleByMining(10F)
                        .lightDampening(15)
                        .geometry(GeometryComponent.builder()
                                .identifier("minecraft:geometry.full_block")
                                .build())
                        .materialInstance("*", MaterialInstance.builder()
                                .texture("obsidian")
                                .build())
                        .build())
                .build();

        CustomBlockData cryingObsidian = CustomBlockData.builder()
                .name("vanilla_crying_obsidian")
                .includedInCreativeInventory(false)
                .components(CustomBlockComponents.builder()
                        .selectionBox(BoxComponent.fullBox())
                        .collisionBox(BoxComponent.fullBox())
                        .destructibleByMining(10F)
                        .lightDampening(15)
                        .geometry(GeometryComponent.builder()
                                .identifier("minecraft:geometry.full_block")
                                .build())
                        .materialInstance("*", MaterialInstance.builder()
                                .texture("crying_obsidian")
                                .build())
                        .build())
                .build();

        event.register(obsidian);
        event.register(cryingObsidian);

        event.registerOverride("minecraft:obsidian", obsidian.defaultBlockState());
        event.registerOverride("minecraft:crying_obsidian", cryingObsidian.defaultBlockState());
    }

}