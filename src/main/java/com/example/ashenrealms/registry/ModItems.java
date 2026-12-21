package com.example.ashenrealms.registry;

import com.example.ashenrealms.AshenRealms;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, AshenRealms.MOD_ID);

    public static final RegistryObject<Item> RAW_RUNE = ITEMS.register("raw_rune",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RUNE_INGOT = ITEMS.register("rune_ingot",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RUBY = ITEMS.register("ruby",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RUNIC_SWORD = ITEMS.register("runic_sword",
            () -> new SwordItem(Tiers.IRON, 4, -2.4F, new Item.Properties()));

    public static void register(IEventBus bus) { ITEMS.register(bus); }
}
