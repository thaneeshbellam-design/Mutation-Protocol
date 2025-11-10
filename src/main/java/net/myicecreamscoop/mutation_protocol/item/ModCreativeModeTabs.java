package net.myicecreamscoop.mutation_protocol.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.myicecreamscoop.mutation_protocol.MutationProtocol;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeModeTabs {

    // Create a Deferred Register for Creative Tabs
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MutationProtocol.MOD_ID);

    // Register the actual tab
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MUTATION_PROTOCOL_TAB =
            CREATIVE_MODE_TABS.register("mutation_protocol_tab",
                    () -> CreativeModeTab.builder()
                            .title(Component.translatable("creativetab.mutation_protocol_tab"))
                            .icon(() -> new ItemStack(ModItems.GENOME_EXTRACTOR_ITEM.get()))
                            .displayItems((parameters, output) -> {
                                output.accept(ModItems.BIO_GEL.get());
                                output.accept(ModItems.GENETIC_MATERIAL.get());
                                output.accept(ModItems.ANIMAL_MATERIAL.get());
                                output.accept(ModItems.GENOME_EXTRACTOR_ITEM.get());
                            })
                            .build()
            );

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
