package com.example.swordking;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;

public class ModArmorMaterials {
    public static final RegistryEntry<ArmorMaterial> OAK = register("oak",
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.BOOTS, 1);
            map.put(ArmorItem.Type.LEGGINGS, 2);
            map.put(ArmorItem.Type.CHESTPLATE, 3);
            map.put(ArmorItem.Type.HELMET, 1);
        }), 12, () -> Ingredient.ofItems(Items.OAK_PLANKS), 0.0f, 0.0f);

    public static final RegistryEntry<ArmorMaterial> SPRUCE = register("spruce",
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.BOOTS, 1);
            map.put(ArmorItem.Type.LEGGINGS, 3);
            map.put(ArmorItem.Type.CHESTPLATE, 3);
            map.put(ArmorItem.Type.HELMET, 2);
        }), 10, () -> Ingredient.ofItems(Items.SPRUCE_PLANKS), 0.2f, 0.0f);

    public static final RegistryEntry<ArmorMaterial> BIRCH = register("birch",
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.BOOTS, 1);
            map.put(ArmorItem.Type.LEGGINGS, 2);
            map.put(ArmorItem.Type.CHESTPLATE, 3);
            map.put(ArmorItem.Type.HELMET, 1);
        }), 18, () -> Ingredient.ofItems(Items.BIRCH_PLANKS), 0.0f, 0.0f);

    public static final RegistryEntry<ArmorMaterial> JUNGLE = register("jungle",
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.BOOTS, 1);
            map.put(ArmorItem.Type.LEGGINGS, 3);
            map.put(ArmorItem.Type.CHESTPLATE, 4);
            map.put(ArmorItem.Type.HELMET, 1);
        }), 14, () -> Ingredient.ofItems(Items.JUNGLE_PLANKS), 0.5f, 0.0f);

    public static final RegistryEntry<ArmorMaterial> DARK_OAK = register("dark_oak",
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.BOOTS, 2);
            map.put(ArmorItem.Type.LEGGINGS, 3);
            map.put(ArmorItem.Type.CHESTPLATE, 4);
            map.put(ArmorItem.Type.HELMET, 2);
        }), 12, () -> Ingredient.ofItems(Items.DARK_OAK_PLANKS), 0.8f, 0.05f);

    private static RegistryEntry<ArmorMaterial> register(
        String id, EnumMap<ArmorItem.Type, Integer> defense, int enchantability,
        Supplier<Ingredient> repairIngredient, float toughness, float knockbackResistance
    ) {
        List<ArmorMaterial.Layer> layers = List.of(
            new ArmorMaterial.Layer(Identifier.of(SwordKingMod.MOD_ID, id))
        );
        ArmorMaterial material = new ArmorMaterial(
            defense, enchantability, SoundEvents.ITEM_ARMOR_EQUIP_LEATHER,
            repairIngredient, layers, toughness, knockbackResistance
        );
        return Registry.registerReference(Registries.ARMOR_MATERIAL, Identifier.of(SwordKingMod.MOD_ID, id), material);
    }

    public static void initialize() {}
}
