package com.example.swordking;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Item;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {
    public static final Item OBSIDIAN_BLADE = registerSword("obsidian_blade", 5, -2.4f, 2400, Rarity.UNCOMMON);
    public static final Item BLOOD_RUBY_SWORD = registerSword("blood_ruby_sword", 6, -2.3f, 2800, Rarity.RARE);
    public static final Item DRAGONSTEEL_BLADE = registerSword("dragonsteel_blade", 8, -2.3f, 3400, Rarity.RARE);
    public static final Item ASTRAL_SWORD = registerSword("astral_sword", 9, -2.2f, 4000, Rarity.EPIC);
    public static final Item KING_BLADE = registerSword("king_blade", 11, -2.0f, 5000, Rarity.EPIC);

    public static final Item OAK_HELMET = registerArmor("oak_helmet", ModArmorMaterials.OAK, ArmorItem.Type.HELMET, 8);
    public static final Item OAK_CHESTPLATE = registerArmor("oak_chestplate", ModArmorMaterials.OAK, ArmorItem.Type.CHESTPLATE, 8);
    public static final Item OAK_LEGGINGS = registerArmor("oak_leggings", ModArmorMaterials.OAK, ArmorItem.Type.LEGGINGS, 8);
    public static final Item OAK_BOOTS = registerArmor("oak_boots", ModArmorMaterials.OAK, ArmorItem.Type.BOOTS, 8);

    public static final Item SPRUCE_HELMET = registerArmor("spruce_helmet", ModArmorMaterials.SPRUCE, ArmorItem.Type.HELMET, 10);
    public static final Item SPRUCE_CHESTPLATE = registerArmor("spruce_chestplate", ModArmorMaterials.SPRUCE, ArmorItem.Type.CHESTPLATE, 10);
    public static final Item SPRUCE_LEGGINGS = registerArmor("spruce_leggings", ModArmorMaterials.SPRUCE, ArmorItem.Type.LEGGINGS, 10);
    public static final Item SPRUCE_BOOTS = registerArmor("spruce_boots", ModArmorMaterials.SPRUCE, ArmorItem.Type.BOOTS, 10);

    public static final Item BIRCH_HELMET = registerArmor("birch_helmet", ModArmorMaterials.BIRCH, ArmorItem.Type.HELMET, 7);
    public static final Item BIRCH_CHESTPLATE = registerArmor("birch_chestplate", ModArmorMaterials.BIRCH, ArmorItem.Type.CHESTPLATE, 7);
    public static final Item BIRCH_LEGGINGS = registerArmor("birch_leggings", ModArmorMaterials.BIRCH, ArmorItem.Type.LEGGINGS, 7);
    public static final Item BIRCH_BOOTS = registerArmor("birch_boots", ModArmorMaterials.BIRCH, ArmorItem.Type.BOOTS, 7);

    public static final Item JUNGLE_HELMET = registerArmor("jungle_helmet", ModArmorMaterials.JUNGLE, ArmorItem.Type.HELMET, 11);
    public static final Item JUNGLE_CHESTPLATE = registerArmor("jungle_chestplate", ModArmorMaterials.JUNGLE, ArmorItem.Type.CHESTPLATE, 11);
    public static final Item JUNGLE_LEGGINGS = registerArmor("jungle_leggings", ModArmorMaterials.JUNGLE, ArmorItem.Type.LEGGINGS, 11);
    public static final Item JUNGLE_BOOTS = registerArmor("jungle_boots", ModArmorMaterials.JUNGLE, ArmorItem.Type.BOOTS, 11);

    public static final Item DARK_OAK_HELMET = registerArmor("dark_oak_helmet", ModArmorMaterials.DARK_OAK, ArmorItem.Type.HELMET, 13);
    public static final Item DARK_OAK_CHESTPLATE = registerArmor("dark_oak_chestplate", ModArmorMaterials.DARK_OAK, ArmorItem.Type.CHESTPLATE, 13);
    public static final Item DARK_OAK_LEGGINGS = registerArmor("dark_oak_leggings", ModArmorMaterials.DARK_OAK, ArmorItem.Type.LEGGINGS, 13);
    public static final Item DARK_OAK_BOOTS = registerArmor("dark_oak_boots", ModArmorMaterials.DARK_OAK, ArmorItem.Type.BOOTS, 13);

    private static Item registerSword(String name, int attackDamageBonus, float attackSpeed, int maxDamage, Rarity rarity) {
        return Registry.register(
            Registries.ITEM,
            Identifier.of(SwordKingMod.MOD_ID, name),
            new SwordItem(
                ToolMaterials.NETHERITE,
                new Item.Settings()
                    .maxDamage(maxDamage)
                    .rarity(rarity)
                    .fireproof()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ToolMaterials.NETHERITE, attackDamageBonus, attackSpeed))
            )
        );
    }

    private static Item registerArmor(String name, RegistryEntry<ArmorMaterial> material, ArmorItem.Type type, int durabilityMultiplier) {
        return Registry.register(
            Registries.ITEM,
            Identifier.of(SwordKingMod.MOD_ID, name),
            new ArmorItem(material, type, new Item.Settings().maxDamage(type.getMaxDamage(durabilityMultiplier)))
        );
    }

    public static void initialize() {}
}
