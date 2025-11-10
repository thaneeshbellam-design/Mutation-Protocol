package net.myicecreamscoop.mutation_protocol.item;


import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.myicecreamscoop.mutation_protocol.MutationProtocol;
import net.myicecreamscoop.mutation_protocol.item.custom.GenomeExtractorItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MutationProtocol.MOD_ID);

    public static final DeferredItem<Item> BIO_GEL = ITEMS.registerSimpleItem("bio_gel");
    public static final DeferredItem<Item> GENETIC_MATERIAL = ITEMS.registerSimpleItem("genetic_material");
    public static final DeferredItem<Item> ANIMAL_MATERIAL = ITEMS.registerSimpleItem("animal_material");
    public static final DeferredItem<Item> GENOME_EXTRACTOR_ITEM =
            ITEMS.registerItem("genome_extractor_item", GenomeExtractorItem::new, new Item.Properties().stacksTo(1).rarity(Rarity.EPIC));
    public static final DeferredItem<Item> COW_DNA =
            ITEMS.registerSimpleItem("cow_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> ZOMBIE_DNA =
            ITEMS.registerSimpleItem("zombie_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> ALLAY_DNA =
            ITEMS.registerSimpleItem("allay_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> ARMADILLO_DNA =
            ITEMS.registerSimpleItem("armadillo_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> AXOLOTL_DNA =
            ITEMS.registerSimpleItem("axolotl_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> BAT_DNA =
            ITEMS.registerSimpleItem("bat_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> BEE_DNA =
            ITEMS.registerSimpleItem("bee_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> BLAZE_DNA =
            ITEMS.registerSimpleItem("blaze_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> BOGGED_DNA =
            ITEMS.registerSimpleItem("bogged_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> BREEZE_DNA =
            ITEMS.registerSimpleItem("breeze_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> CAMEL_DNA =
            ITEMS.registerSimpleItem("camel_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> CAT_DNA =
            ITEMS.registerSimpleItem("cat_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> CAVE_SPIDER_DNA =
            ITEMS.registerSimpleItem("cave_spider_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> CHICKEN_DNA =
            ITEMS.registerSimpleItem("chicken_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> COD_DNA =
            ITEMS.registerSimpleItem("cod_dna", new Item.Properties().rarity(Rarity.UNCOMMON));



    public static final DeferredItem<Item> CREEPER_DNA =
            ITEMS.registerSimpleItem("creeper_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> DOLPHIN_DNA =
            ITEMS.registerSimpleItem("dolphin_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> DONKEY_DNA =
            ITEMS.registerSimpleItem("donkey_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> DROWNING_DNA =
            ITEMS.registerSimpleItem("drowned_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> ELDER_GUARDIAN_DNA =
            ITEMS.registerSimpleItem("elder_guardian_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> ENDER_DRAGON_DNA =
            ITEMS.registerSimpleItem("ender_dragon_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> ENDERMAN_DNA =
            ITEMS.registerSimpleItem("enderman_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> EVOKER_DNA =
            ITEMS.registerSimpleItem("evoker_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> FOX_DNA =
            ITEMS.registerSimpleItem("fox_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> FROG_DNA =
            ITEMS.registerSimpleItem("frog_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> GHAST_DNA =
            ITEMS.registerSimpleItem("ghast_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> GLOW_SQUID_DNA =
            ITEMS.registerSimpleItem("glow_squid_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> GOAT_DNA =
            ITEMS.registerSimpleItem("goat_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> GUARDIAN_DNA =
            ITEMS.registerSimpleItem("guardian_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> HOGLIN_DNA =
            ITEMS.registerSimpleItem("hoglin_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> HORSE_DNA =
            ITEMS.registerSimpleItem("horse_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> HUSK_DNA =
            ITEMS.registerSimpleItem("husk_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> IRON_GOLEM_DNA =
            ITEMS.registerSimpleItem("iron_golem_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> LLAMA_DNA =
            ITEMS.registerSimpleItem("llama_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> MAGMA_CUBE_DNA =
            ITEMS.registerSimpleItem("magma_cube_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> MOOSHROOM_DNA =
            ITEMS.registerSimpleItem("mooshroom_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> MULE_DNA =
            ITEMS.registerSimpleItem("mule_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> OCELOT_DNA =
            ITEMS.registerSimpleItem("ocelot_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> PANDA_DNA =
            ITEMS.registerSimpleItem("panda_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> PARROT_DNA =
            ITEMS.registerSimpleItem("parrot_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> PHANTOM_DNA =
            ITEMS.registerSimpleItem("phantom_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> PIG_DNA =
            ITEMS.registerSimpleItem("pig_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> PIGLIN_DNA =
            ITEMS.registerSimpleItem("piglin_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> PIGLIN_BRUTE_DNA =
            ITEMS.registerSimpleItem("piglin_brute_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> PILLAGER_DNA =
            ITEMS.registerSimpleItem("pillager_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> POLAR_BEAR_DNA =
            ITEMS.registerSimpleItem("polar_bear_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> PUFFERFISH_DNA =
            ITEMS.registerSimpleItem("pufferfish_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> RABBIT_DNA =
            ITEMS.registerSimpleItem("rabbit_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> RAVAGER_DNA =
            ITEMS.registerSimpleItem("ravager_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> SALMON_DNA =
            ITEMS.registerSimpleItem("salmon_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> SHEEP_DNA =
            ITEMS.registerSimpleItem("sheep_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> SHULKER_DNA =
            ITEMS.registerSimpleItem("shulker_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> SKELETON_DNA =
            ITEMS.registerSimpleItem("skeleton_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> SKELETON_HORSE_DNA =
            ITEMS.registerSimpleItem("skeleton_horse_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> SLIME_DNA =
            ITEMS.registerSimpleItem("slime_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> SNIFFER_DNA =
            ITEMS.registerSimpleItem("sniffer_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> SNOW_GOLEM_DNA =
            ITEMS.registerSimpleItem("snow_golem_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> SPIDER_DNA =
            ITEMS.registerSimpleItem("spider_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> SQUID_DNA =
            ITEMS.registerSimpleItem("squid_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> STRAY_DNA =
            ITEMS.registerSimpleItem("stray_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> STRIDER_DNA =
            ITEMS.registerSimpleItem("strider_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> VEX_DNA =
            ITEMS.registerSimpleItem("vex_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> VILLAGER_DNA =
            ITEMS.registerSimpleItem("villager_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> VINDICATOR_DNA =
            ITEMS.registerSimpleItem("vindicator_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> WARDEN_DNA =
            ITEMS.registerSimpleItem("warden_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> WITCH_DNA =
            ITEMS.registerSimpleItem("witch_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> WITHER_DNA =
            ITEMS.registerSimpleItem("wither_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> WITHER_SKELETON_DNA =
            ITEMS.registerSimpleItem("wither_skeleton_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> WOLF_DNA =
            ITEMS.registerSimpleItem("wolf_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> ZOGLIN_DNA =
            ITEMS.registerSimpleItem("zoglin_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> ZOMBIFIED_PIGLIN_DNA =
            ITEMS.registerSimpleItem("zombified_piglin_dna", new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> ZOMBIE_VILLAGER_DNA =
            ITEMS.registerSimpleItem("zombie_villager_dna", new Item.Properties().rarity(Rarity.UNCOMMON));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}


