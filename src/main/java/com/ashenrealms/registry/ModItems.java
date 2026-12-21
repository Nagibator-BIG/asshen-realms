package com.ashenrealms.registry;

import com.ashenrealms.AshenRealms;
import com.ashenrealms.item.AshenWeaponItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, AshenRealms.MODID);

    public static final RegistryObject<Item> KATANA = ITEMS.register("katana", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.COMBO));
    public static final RegistryObject<Item> GREATSWORD = ITEMS.register("greatsword", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.HEAVY));
    public static final RegistryObject<Item> WAR_HAMMER = ITEMS.register("war_hammer", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.SLAM));
    public static final RegistryObject<Item> SPEAR = ITEMS.register("spear", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.REACH));
    public static final RegistryObject<Item> DAGGERS = ITEMS.register("daggers", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.RAPID));
    public static final RegistryObject<Item> ARCANE_STAFF = ITEMS.register("arcane_staff", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.ARCANE));
    public static final RegistryObject<Item> SCYTHE = ITEMS.register("scythe", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.SWEEP));
    public static final RegistryObject<Item> LONGBOW = ITEMS.register("longbow", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.RANGED));
    public static final RegistryObject<Item> CROSSBOW = ITEMS.register("crossbow", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.PIERCE));
    public static final RegistryObject<Item> RUNE_DISCS = ITEMS.register("rune_discs", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.RUNE));
    public static final RegistryObject<Item> FLAIL = ITEMS.register("flail", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.STAGGER));
    public static final RegistryObject<Item> HALBERD = ITEMS.register("halberd", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.REACH));
    public static final RegistryObject<Item> GAUNTLETS = ITEMS.register("gauntlets", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.RAPID));
    public static final RegistryObject<Item> SHIELD_MAUL = ITEMS.register("shield_maul", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.GUARD));
    public static final RegistryObject<Item> SPELLBLADE = ITEMS.register("spellblade", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.ARCANE));
    public static final RegistryObject<Item> RAPIER = ITEMS.register("rapier", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.PRECISION));
    public static final RegistryObject<Item> THROWING_KNIVES = ITEMS.register("throwing_knives", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.BLEED));
    public static final RegistryObject<Item> BATTLE_STAFF = ITEMS.register("battle_staff", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.CONTROL));
    public static final RegistryObject<Item> HAND_CANNON = ITEMS.register("hand_cannon", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.BURST));
    public static final RegistryObject<Item> BOOMERANG = ITEMS.register("boomerang", () -> new AshenWeaponItem(Tiers.DIAMOND, 5, -2.4f, new Item.Properties().durability(900), AshenWeaponItem.Style.RETURN));

    private ModItems() {}
}
