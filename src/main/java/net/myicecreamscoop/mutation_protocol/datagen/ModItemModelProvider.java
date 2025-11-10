package net.myicecreamscoop.mutation_protocol.datagen;

import net.minecraft.world.item.Item;
import net.myicecreamscoop.mutation_protocol.MutationProtocol;
import net.myicecreamscoop.mutation_protocol.block.ModBlocks;
import net.myicecreamscoop.mutation_protocol.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.List;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MutationProtocol.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        // Regular items
        basicItem(ModItems.BIO_GEL.get());
        basicItem(ModItems.ANIMAL_MATERIAL.get());
        basicItem(ModItems.GENOME_EXTRACTOR_ITEM.get());

        // List of all DNA items
        List<DeferredItem<Item>> dnaItems = List.of(
                ModItems.COW_DNA,
                ModItems.ZOMBIE_DNA,
                ModItems.ALLAY_DNA,
                ModItems.ARMADILLO_DNA,
                ModItems.AXOLOTL_DNA,
                ModItems.BAT_DNA,
                ModItems.BEE_DNA,
                ModItems.BLAZE_DNA,
                ModItems.BOGGED_DNA,
                ModItems.BREEZE_DNA,
                ModItems.CAMEL_DNA,
                ModItems.CAT_DNA,
                ModItems.CAVE_SPIDER_DNA,
                ModItems.CHICKEN_DNA,
                ModItems.COD_DNA,
                ModItems.CREEPER_DNA,
                ModItems.DOLPHIN_DNA,
                ModItems.DONKEY_DNA,
                ModItems.DROWNING_DNA,
                ModItems.ELDER_GUARDIAN_DNA,
                ModItems.ENDER_DRAGON_DNA,
                ModItems.ENDERMAN_DNA,
                ModItems.EVOKER_DNA,
                ModItems.FOX_DNA,
                ModItems.FROG_DNA,
                ModItems.GHAST_DNA,
                ModItems.GLOW_SQUID_DNA,
                ModItems.GOAT_DNA,
                ModItems.GUARDIAN_DNA,
                ModItems.HOGLIN_DNA,
                ModItems.HORSE_DNA,
                ModItems.HUSK_DNA,
                ModItems.IRON_GOLEM_DNA,
                ModItems.LLAMA_DNA,
                ModItems.MAGMA_CUBE_DNA,
                ModItems.MOOSHROOM_DNA,
                ModItems.MULE_DNA,
                ModItems.OCELOT_DNA,
                ModItems.PANDA_DNA,
                ModItems.PARROT_DNA,
                ModItems.PHANTOM_DNA,
                ModItems.PIG_DNA,
                ModItems.PIGLIN_DNA,
                ModItems.PIGLIN_BRUTE_DNA,
                ModItems.PILLAGER_DNA,
                ModItems.POLAR_BEAR_DNA,
                ModItems.PUFFERFISH_DNA,
                ModItems.RABBIT_DNA,
                ModItems.RAVAGER_DNA,
                ModItems.SALMON_DNA,
                ModItems.SHEEP_DNA,
                ModItems.SHULKER_DNA,
                ModItems.SKELETON_DNA,
                ModItems.SKELETON_HORSE_DNA,
                ModItems.SLIME_DNA,
                ModItems.SNIFFER_DNA,
                ModItems.SNOW_GOLEM_DNA,
                ModItems.SPIDER_DNA,
                ModItems.SQUID_DNA,
                ModItems.STRAY_DNA,
                ModItems.STRIDER_DNA,
                ModItems.VEX_DNA,
                ModItems.VILLAGER_DNA,
                ModItems.VINDICATOR_DNA,
                ModItems.WARDEN_DNA,
                ModItems.WITCH_DNA,
                ModItems.WITHER_DNA,
                ModItems.WITHER_SKELETON_DNA,
                ModItems.WOLF_DNA,
                ModItems.ZOGLIN_DNA,
                ModItems.ZOMBIFIED_PIGLIN_DNA,
                ModItems.ZOMBIE_VILLAGER_DNA
        );

        // Register all DNA items to use the same texture
        dnaItems.forEach(item ->
                withExistingParent(item.getId().getPath(), mcLoc("item/generated"))
                        .texture("layer0", modLoc("item/dna"))
        );

    }


    public void buttonItem(DeferredBlock<Block> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(MutationProtocol.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void fenceItem(DeferredBlock<Block> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/fence_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(MutationProtocol.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void wallItem(DeferredBlock<Block> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  ResourceLocation.fromNamespaceAndPath(MutationProtocol.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }


}