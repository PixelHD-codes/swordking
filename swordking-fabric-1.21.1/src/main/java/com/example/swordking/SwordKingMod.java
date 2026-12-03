package com.example.swordking;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityCombatEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.world.GameMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class SwordKingMod implements ModInitializer {
    public static final String MOD_ID = "swordking";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final Map<UUID, Integer> PLAYER_LEVELS = new HashMap<>();
    private static List<Item> SWORD_PROGRESSION;

    @Override
    public void onInitialize() {
        ModArmorMaterials.initialize();
        ModItems.initialize();
        ModItemGroups.initialize();

        SWORD_PROGRESSION = List.of(
            Items.WOODEN_SWORD,
            Items.STONE_SWORD,
            Items.GOLDEN_SWORD,
            Items.IRON_SWORD,
            Items.DIAMOND_SWORD,
            Items.NETHERITE_SWORD,
            ModItems.OBSIDIAN_BLADE,
            ModItems.BLOOD_RUBY_SWORD,
            ModItems.DRAGONSTEEL_BLADE,
            ModItems.ASTRAL_SWORD,
            ModItems.KING_BLADE
        );

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayerEntity player = handler.player;
            int level = PLAYER_LEVELS.getOrDefault(player.getUuid(), 0);
            PLAYER_LEVELS.put(player.getUuid(), level);

            if (level < SWORD_PROGRESSION.size() && !hasProgressionSword(player)) {
                giveSwordForLevel(player, level);
                player.sendMessage(Text.literal("§aWillkommen! Du startest mit dem Holzschwert. Besiege Spieler fuer bessere Schwerter!"), false);
            }
        });

        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
            int level = PLAYER_LEVELS.getOrDefault(newPlayer.getUuid(), 0);
            if (level < SWORD_PROGRESSION.size() && !hasProgressionSword(newPlayer)) {
                giveSwordForLevel(newPlayer, level);
            }
        });

        ServerEntityCombatEvents.AFTER_KILLED_OTHER_ENTITY.register((world, entity, killedEntity) -> {
            if (entity instanceof ServerPlayerEntity killer && killedEntity instanceof ServerPlayerEntity) {
                int currentLevel = PLAYER_LEVELS.getOrDefault(killer.getUuid(), 0);
                int nextLevel = currentLevel + 1;
                PLAYER_LEVELS.put(killer.getUuid(), nextLevel);

                if (nextLevel < SWORD_PROGRESSION.size()) {
                    replaceProgressionSword(killer, nextLevel);
                    Item newSword = SWORD_PROGRESSION.get(nextLevel);
                    killer.sendMessage(
                        Text.literal("§6§lLEVEL UP! §eNeues Schwert: §f").append(newSword.getName()),
                        true
                    );
                } else {
                    killer.changeGameMode(GameMode.CREATIVE);
                    world.getServer().getPlayerManager().broadcast(
                        Text.literal("§6§l[KOENIG] §e" + killer.getName().getString() + " §fhat alle Schwerter gemeistert und erhaelt §bCreative-Modus§f!"),
                        false
                    );
                }
            }
        });

        LOGGER.info("SwordKing Mod erfolgreich initialisiert!");
    }

    private static boolean hasProgressionSword(ServerPlayerEntity player) {
        for (int i = 0; i < player.getInventory().size(); i++) {
            if (SWORD_PROGRESSION.contains(player.getInventory().getStack(i).getItem())) {
                return true;
            }
        }
        return false;
    }

    private static void replaceProgressionSword(ServerPlayerEntity player, int level) {
        Item nextSword = SWORD_PROGRESSION.get(level);
        for (int i = 0; i < player.getInventory().size(); i++) {
            ItemStack stack = player.getInventory().getStack(i);
            if (SWORD_PROGRESSION.contains(stack.getItem())) {
                player.getInventory().setStack(i, new ItemStack(nextSword));
                return;
            }
        }
        giveSwordForLevel(player, level);
    }

    private static void giveSwordForLevel(ServerPlayerEntity player, int level) {
        ItemStack sword = new ItemStack(SWORD_PROGRESSION.get(level));
        if (!player.getInventory().insertStack(sword)) {
            player.dropItem(sword, false);
        }
    }
}
