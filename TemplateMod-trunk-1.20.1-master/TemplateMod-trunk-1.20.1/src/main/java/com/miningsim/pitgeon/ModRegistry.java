package com.miningsim.pitgeon;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModRegistry {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, ModMain.MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ModMain.MODID);

    // 1. Register the sword first so the tab can see it
    public static final RegistryObject<Item> yoru = ITEMS.register("yoru", () -> new SwordItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties()));

    public static final RegistryObject<Item> slaughterdemon = ITEMS.register("slaughterdemon", () -> new SwordItem(Tiers.IRON, 3, -2.1f, new Item.Properties()));

    public static final RegistryObject<Item> soulsplit = ITEMS.register("soulsplit", () -> new SwordItem(Tiers.IRON, 5, -3f, new Item.Properties()));

    public static final RegistryObject<Item> katana = ITEMS.register("katana", () -> new SwordItem(Tiers.IRON, 2, -2.4f, new Item.Properties()));

    // armor only below
    public static final RegistryObject<Item> THE_STRONGEST_OF_TODAY_CHESTPLATE = ITEMS.register("the_strongest_of_today_chestplate",
            () -> new ArmorItem(ModArmorMaterials.ANIME_GOLD, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    // 2. Register the tab second
    // creative tab
    public static final RegistryObject<CreativeModeTab> PITGEON_TAB = CREATIVE_TABS.register("pitgeon", () -> CreativeModeTab.builder()
            .icon(() -> new ItemStack(yoru.get())) // Changed to lowercase 'yoru' to match your variable
            .title(Component.translatable("pitgeon"))
            .displayItems((parameters, output) -> {
                output.accept(yoru.get()); // Changed to lowercase 'yoru'
                output.accept(slaughterdemon.get());
                output.accept(soulsplit.get());
                output.accept(katana.get());
            })
            .build());

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, ModMain.MODID);
    public static final DeferredRegister<BlockEntityType<?>> TILE_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, ModMain.MODID);
}