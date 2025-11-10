package net.myicecreamscoop.mutation_protocol.item.custom;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.myicecreamscoop.mutation_protocol.item.ModItems;

import java.util.Map;
import java.util.function.Supplier;

public class GenomeExtractorItem extends Item {

    public GenomeExtractorItem(Properties properties) {
        super(properties);
    }

    // Map of mobs to their corresponding DNA items
    private static final Map<EntityType<?>, Supplier<Item>> DNA_MAP = Map.ofEntries(
            Map.entry(EntityType.ZOMBIE, ModItems.ZOMBIE_DNA),
            Map.entry(EntityType.CREEPER, ModItems.CREEPER_DNA),
            Map.entry(EntityType.ALLAY, ModItems.ALLAY_DNA),
            Map.entry(EntityType.ARMADILLO, ModItems.ARMADILLO_DNA),
            Map.entry(EntityType.AXOLOTL, ModItems.AXOLOTL_DNA),
            Map.entry(EntityType.BAT, ModItems.BAT_DNA),
            Map.entry(EntityType.BEE, ModItems.BEE_DNA),
            Map.entry(EntityType.BLAZE, ModItems.BLAZE_DNA),
            Map.entry(EntityType.BOGGED, ModItems.BOGGED_DNA),
            Map.entry(EntityType.BREEZE, ModItems.BREEZE_DNA),
            Map.entry(EntityType.CAMEL, ModItems.CAMEL_DNA),
            Map.entry(EntityType.CAT, ModItems.CAT_DNA),
            Map.entry(EntityType.CAVE_SPIDER, ModItems.CAVE_SPIDER_DNA),
            Map.entry(EntityType.CHICKEN, ModItems.CHICKEN_DNA),
            Map.entry(EntityType.COD, ModItems.COD_DNA),
            Map.entry(EntityType.COW, ModItems.COW_DNA),
            Map.entry(EntityType.DOLPHIN, ModItems.DOLPHIN_DNA),
            Map.entry(EntityType.DONKEY, ModItems.DONKEY_DNA),
            Map.entry(EntityType.DROWNED, ModItems.DROWNING_DNA),
            Map.entry(EntityType.ELDER_GUARDIAN, ModItems.ELDER_GUARDIAN_DNA),
            Map.entry(EntityType.ENDER_DRAGON, ModItems.ENDER_DRAGON_DNA),
            Map.entry(EntityType.ENDERMAN, ModItems.ENDERMAN_DNA),
            Map.entry(EntityType.EVOKER, ModItems.EVOKER_DNA),
            Map.entry(EntityType.FOX, ModItems.FOX_DNA),
            Map.entry(EntityType.FROG, ModItems.FROG_DNA),
            Map.entry(EntityType.GHAST, ModItems.GHAST_DNA),
            Map.entry(EntityType.GLOW_SQUID, ModItems.GLOW_SQUID_DNA),
            Map.entry(EntityType.GOAT, ModItems.GOAT_DNA),
            Map.entry(EntityType.GUARDIAN, ModItems.GUARDIAN_DNA),
            Map.entry(EntityType.HOGLIN, ModItems.HOGLIN_DNA),
            Map.entry(EntityType.HORSE, ModItems.HORSE_DNA),
            Map.entry(EntityType.HUSK, ModItems.HUSK_DNA),
            Map.entry(EntityType.IRON_GOLEM, ModItems.IRON_GOLEM_DNA),
            Map.entry(EntityType.LLAMA, ModItems.LLAMA_DNA),
            Map.entry(EntityType.MAGMA_CUBE, ModItems.MAGMA_CUBE_DNA),
            Map.entry(EntityType.MOOSHROOM, ModItems.MOOSHROOM_DNA),
            Map.entry(EntityType.MULE, ModItems.MULE_DNA),
            Map.entry(EntityType.OCELOT, ModItems.OCELOT_DNA),
            Map.entry(EntityType.PANDA, ModItems.PANDA_DNA),
            Map.entry(EntityType.PARROT, ModItems.PARROT_DNA),
            Map.entry(EntityType.PHANTOM, ModItems.PHANTOM_DNA),
            Map.entry(EntityType.PIG, ModItems.PIG_DNA),
            Map.entry(EntityType.PIGLIN, ModItems.PIGLIN_DNA),
            Map.entry(EntityType.PIGLIN_BRUTE, ModItems.PIGLIN_BRUTE_DNA),
            Map.entry(EntityType.PILLAGER, ModItems.PILLAGER_DNA),
            Map.entry(EntityType.POLAR_BEAR, ModItems.POLAR_BEAR_DNA),
            Map.entry(EntityType.PUFFERFISH, ModItems.PUFFERFISH_DNA),
            Map.entry(EntityType.RABBIT, ModItems.RABBIT_DNA),
            Map.entry(EntityType.RAVAGER, ModItems.RAVAGER_DNA),
            Map.entry(EntityType.SALMON, ModItems.SALMON_DNA),
            Map.entry(EntityType.SHEEP, ModItems.SHEEP_DNA),
            Map.entry(EntityType.SHULKER, ModItems.SHULKER_DNA),
            Map.entry(EntityType.SKELETON, ModItems.SKELETON_DNA),
            Map.entry(EntityType.SKELETON_HORSE, ModItems.SKELETON_HORSE_DNA),
            Map.entry(EntityType.SLIME, ModItems.SLIME_DNA),
            Map.entry(EntityType.SNIFFER, ModItems.SNIFFER_DNA),
            Map.entry(EntityType.SNOW_GOLEM, ModItems.SNOW_GOLEM_DNA),
            Map.entry(EntityType.SPIDER, ModItems.SPIDER_DNA),
            Map.entry(EntityType.SQUID, ModItems.SQUID_DNA),
            Map.entry(EntityType.STRAY, ModItems.STRAY_DNA),
            Map.entry(EntityType.STRIDER, ModItems.STRIDER_DNA),
            Map.entry(EntityType.VEX, ModItems.VEX_DNA),
            Map.entry(EntityType.VILLAGER, ModItems.VILLAGER_DNA),
            Map.entry(EntityType.VINDICATOR, ModItems.VINDICATOR_DNA),
            Map.entry(EntityType.WARDEN, ModItems.WARDEN_DNA),
            Map.entry(EntityType.WITCH, ModItems.WITCH_DNA),
            Map.entry(EntityType.WITHER, ModItems.WITHER_DNA),
            Map.entry(EntityType.WITHER_SKELETON, ModItems.WITHER_SKELETON_DNA),
            Map.entry(EntityType.WOLF, ModItems.WOLF_DNA),
            Map.entry(EntityType.ZOGLIN, ModItems.ZOGLIN_DNA),
            Map.entry(EntityType.ZOMBIFIED_PIGLIN, ModItems.ZOMBIFIED_PIGLIN_DNA),
            Map.entry(EntityType.ZOMBIE_VILLAGER, ModItems.ZOMBIE_VILLAGER_DNA)
    );

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.SPYGLASS; // feels like a syringe
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            double reach = 5.0D;
            Vec3 eyePos = player.getEyePosition(1.0F);
            Vec3 lookVec = player.getLookAngle();
            Vec3 endVec = eyePos.add(lookVec.scale(reach));

            var hitEntity = level.getEntities(player,
                            player.getBoundingBox().expandTowards(lookVec.scale(reach)).inflate(1.0D),
                            e -> e instanceof LivingEntity && !(e instanceof Player))
                    .stream()
                    .filter(e -> e.getBoundingBox().clip(eyePos, endVec).isPresent())
                    .findFirst()
                    .orElse(null);

            if (hitEntity != null) {
                Supplier<Item> dnaSupplier = DNA_MAP.get(hitEntity.getType());
                if (dnaSupplier != null) {
                    ItemStack dna = new ItemStack(dnaSupplier.get());

                    // Replace the item in the same slot
                    int slot = player.getInventory().selected;
                    player.getInventory().setItem(slot, dna);

                    // Play sound and cooldown
                    level.playSound(null, player.blockPosition(), SoundEvents.BOTTLE_FILL, SoundSource.PLAYERS, 1.0F, 1.0F);
                    player.getCooldowns().addCooldown(this, 20);

                    return InteractionResultHolder.sidedSuccess(dna, level.isClientSide());
                }
            }
        }

        return InteractionResultHolder.pass(stack);
    }
}
