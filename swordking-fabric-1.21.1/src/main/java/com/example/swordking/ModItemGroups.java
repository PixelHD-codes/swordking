package com.example.swordking;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup SWORDKING_GROUP = Registry.register(
        Registries.ITEM_GROUP,
        Identifier.of(SwordKingMod.MOD_ID, "swordking_group"),
        FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModItems.KING_BLADE))
            .displayName(Text.translatable("itemgroup.swordking"))
            .entries((displayContext, entries) -> {
                entries.add(ModItems.OBSIDIAN_BLADE);
                entries.add(ModItems.BLOOD_RUBY_SWORD);
                entries.add(ModItems.DRAGONSTEEL_BLADE);
                entries.add(ModItems.ASTRAL_SWORD);
                entries.add(ModItems.KING_BLADE);

                entries.add(ModItems.OAK_HELMET);
                entries.add(ModItems.OAK_CHESTPLATE);
                entries.add(ModItems.OAK_LEGGINGS);
                entries.add(ModItems.OAK_BOOTS);

                entries.add(ModItems.SPRUCE_HELMET);
                entries.add(ModItems.SPRUCE_CHESTPLATE);
                entries.add(ModItems.SPRUCE_LEGGINGS);
                entries.add(ModItems.SPRUCE_BOOTS);

                entries.add(ModItems.BIRCH_HELMET);
                entries.add(ModItems.BIRCH_CHESTPLATE);
                entries.add(ModItems.BIRCH_LEGGINGS);
                entries.add(ModItems.BIRCH_BOOTS);

                entries.add(ModItems.JUNGLE_HELMET);
                entries.add(ModItems.JUNGLE_CHESTPLATE);
                entries.add(ModItems.JUNGLE_LEGGINGS);
                entries.add(ModItems.JUNGLE_BOOTS);

                entries.add(ModItems.DARK_OAK_HELMET);
                entries.add(ModItems.DARK_OAK_CHESTPLATE);
                entries.add(ModItems.DARK_OAK_LEGGINGS);
                entries.add(ModItems.DARK_OAK_BOOTS);
            })
            .build()
    );

    public static void initialize() {}
}
