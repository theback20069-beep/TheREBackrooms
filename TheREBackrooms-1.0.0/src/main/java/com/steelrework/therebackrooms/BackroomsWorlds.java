package com.steelrework.therebackrooms;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import java.util.Set;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class BackroomsWorlds {
    private static final String[] LEVEL_NAMES = {
        "Level 0 — Жёлтые комнаты", "Level 1 — Бетонный склад", "Level 2 — Тоннели",
        "Level 3 — Генераторы", "Level 4 — Пустой офис", "Level 6 — Тьма", "Level 8 — Пещеры"
    };
    private static final int[] REDUX_ROUTE = {0, 1, 3, 4, 2};
    private static final String[] GARDEN_STAGES = {"Теплица", "Теплица 2", "Лабиринт роз", "Грот", "Giant Bloom"};

    private BackroomsWorlds() {}

    public static void enterLevel(ServerPlayer player, int id) {
        int levelId = Math.max(0, Math.min(6, id));
        ServerLevel destination = player.getServer().getLevel(BackroomsDimensions.BACKROOMS);
        if (destination == null) {
            player.sendSystemMessage(Component.literal("Ошибка: измерение Backrooms не загружено. Проверь datapack dimensions."));
            return;
        }
        if (!player.getPersistentData().getBoolean("therebackrooms_has_return")) {
            player.getPersistentData().putInt("therebackrooms_return_x", player.blockPosition().getX());
            player.getPersistentData().putInt("therebackrooms_return_y", player.blockPosition().getY());
            player.getPersistentData().putInt("therebackrooms_return_z", player.blockPosition().getZ());
            player.getPersistentData().putString("therebackrooms_return_dimension", player.serverLevel().dimension().location().toString());
            player.getPersistentData().putBoolean("therebackrooms_has_return", true);
        }
        BlockPos origin = new BlockPos(levelId * 112, 100, 0);
        buildLevel(destination, origin, levelId);
        player.teleportTo(destination, origin.getX() + 4.5D, origin.getY() + 1.0D, origin.getZ() + 4.5D,
                Set.of(), player.getYRot(), player.getXRot(), true);
        player.getPersistentData().putInt("therebackrooms_level", levelId);
        player.getPersistentData().putInt("therebackrooms_sanity", Math.max(35, player.getPersistentData().getInt("therebackrooms_sanity")));
        player.displayClientMessage(Component.literal("REC ● " + LEVEL_NAMES[levelId]), false);
        sendLevelIntro(player, levelId);
    }

    public static void nextCampaign(ServerPlayer player) {
        int current = player.getPersistentData().getInt("therebackrooms_level");
        if (current >= 6) {
            player.getPersistentData().putBoolean("therebackrooms_campaign_complete", true);
            player.displayClientMessage(Component.literal("СИГНАЛ ВОССТАНОВЛЕН // Кампания завершена. Используй /backrooms return."), false);
            return;
        }
        enterLevel(player, current + 1);
    }

    public static void startRedux(ServerPlayer player) {
        player.getPersistentData().putBoolean("therebackrooms_redux", true);
        player.getPersistentData().putInt("therebackrooms_redux_step", 0);
        enterLevel(player, REDUX_ROUTE[0]);
        player.displayClientMessage(Component.literal("REDUX+ // 0 → 1 → 3 → 4 → 2"), false);
    }

    public static void nextRedux(ServerPlayer player) {
        int step = player.getPersistentData().getInt("therebackrooms_redux_step") + 1;
        if (step >= REDUX_ROUTE.length) {
            player.getPersistentData().putBoolean("therebackrooms_redux", false);
            player.displayClientMessage(Component.literal("REDUX+ завершён. Телевизор погас."), false);
            return;
        }
        player.getPersistentData().putInt("therebackrooms_redux_step", step);
        enterLevel(player, REDUX_ROUTE[step]);
    }

    public static void randomJump(ServerPlayer player) {
        enterLevel(player, player.getRandom().nextInt(7));
        player.displayClientMessage(Component.literal("SIGNAL LOST // координаты нестабильны"), true);
    }

    public static void enterGarden(ServerPlayer player) {
        player.getPersistentData().putInt("therebackrooms_garden_return_x", player.blockPosition().getX());
        player.getPersistentData().putInt("therebackrooms_garden_return_y", player.blockPosition().getY());
        player.getPersistentData().putInt("therebackrooms_garden_return_z", player.blockPosition().getZ());
        player.getPersistentData().putString("therebackrooms_garden_return_dimension", player.serverLevel().dimension().location().toString());
        ServerLevel garden = player.getServer().getLevel(BackroomsDimensions.FLOWER_GARDEN);
        if (garden == null) {
            player.sendSystemMessage(Component.literal("Ошибка: Flower Garden не загружен. Проверь datapack dimensions."));
            return;
        }
        player.teleportTo(garden, 0.5D, 101.0D, 0.5D, Set.of(), player.getYRot(), player.getXRot(), true);
        player.getPersistentData().putBoolean("therebackrooms_in_garden", true);
        player.getPersistentData().putInt("therebackrooms_garden_checkpoint", 0);
        gardenStage(player, 0);
    }

    public static void gardenStage(ServerPlayer player, int stage) {
        ServerLevel garden = player.getServer().getLevel(BackroomsDimensions.FLOWER_GARDEN);
        if (garden == null) {
            player.sendSystemMessage(Component.literal("Ошибка: Flower Garden не загружен."));
            return;
        }
        int stageId = Math.max(0, Math.min(4, stage));
        BlockPos origin = new BlockPos(900, 100 + stageId * 16, 900);
        buildGarden(garden, origin, stageId);
        player.teleportTo(garden, origin.getX() + 4.5D, origin.getY() + 1.0D, origin.getZ() + 4.5D,
                Set.of(), player.getYRot(), player.getXRot(), true);
        player.getPersistentData().putInt("therebackrooms_garden_stage", stageId);
        player.displayClientMessage(Component.literal("FLOWER GARDEN // " + GARDEN_STAGES[stageId] + " // АВТОСОХРАНЕНИЕ"), false);
    }

    public static void nextGarden(ServerPlayer player) {
        int stage = player.getPersistentData().getInt("therebackrooms_garden_stage");
        if (stage >= 4) {
            if (!player.serverLevel().getEntitiesOfClass(GiantBloomEntity.class,
                    player.getBoundingBox().inflate(48.0D)).isEmpty()) {
                player.displayClientMessage(Component.literal("GIANT BLOOM ещё здесь. Сначала заверши встречу."), true);
                return;
            }
            if (!player.getInventory().add(new net.minecraft.world.item.ItemStack(ModItems.PURE_BUD.get()))) {
                player.drop(new net.minecraft.world.item.ItemStack(ModItems.PURE_BUD.get()), false);
            }
            player.getPersistentData().putBoolean("therebackrooms_garden_complete", true);
            player.displayClientMessage(Component.literal("GIANT BLOOM // Цикл завершён. Ты нашёл чистый сигнал."), false);
            returnToBackrooms(player);
        } else {
            player.getPersistentData().putInt("therebackrooms_garden_checkpoint", stage + 1);
            gardenStage(player, stage + 1);
        }
    }

    public static void loadGarden(ServerPlayer player) {
        gardenStage(player, player.getPersistentData().getInt("therebackrooms_garden_checkpoint"));
        player.setHealth(player.getMaxHealth());
    }

    public static void returnToOrigin(ServerPlayer player) {
        var data = player.getPersistentData();
        if (!data.getBoolean("therebackrooms_has_return")) {
            player.sendSystemMessage(Component.literal("Точка возвращения не записана. Используй /backrooms campaign, чтобы начать."));
            return;
        }
        int x = data.getInt("therebackrooms_return_x");
        int y = data.getInt("therebackrooms_return_y");
        int z = data.getInt("therebackrooms_return_z");
        String dimensionId = data.getString("therebackrooms_return_dimension");
        ServerLevel destination = player.serverLevel();
        var location = net.minecraft.resources.ResourceLocation.tryParse(dimensionId);
        if (location != null) {
            var key = net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.DIMENSION, location);
            ServerLevel found = player.getServer().getLevel(key);
            if (found != null) destination = found;
        }
        player.teleportTo(destination, x + 0.5D, Math.max(destination.getMinBuildHeight() + 2, y + 0.5D), z + 0.5D,
                Set.of(), player.getYRot(), player.getXRot(), true);
        data.putBoolean("therebackrooms_has_return", false);
        data.putBoolean("therebackrooms_in_garden", false);
        data.putBoolean("therebackrooms_redux", false);
        data.putBoolean("therebackrooms_reduxredux", false);
        player.sendSystemMessage(Component.literal("Сеанс LOST SIGNAL завершён. Возвращение выполнено."));
    }

    public static void returnToBackrooms(ServerPlayer player) {
        int x = player.getPersistentData().getInt("therebackrooms_garden_return_x");
        int y = player.getPersistentData().getInt("therebackrooms_garden_return_y");
        int z = player.getPersistentData().getInt("therebackrooms_garden_return_z");
        String dimensionId = player.getPersistentData().getString("therebackrooms_garden_return_dimension");
        ServerLevel destination = player.serverLevel();
        if (!dimensionId.isBlank()) {
            var location = net.minecraft.resources.ResourceLocation.tryParse(dimensionId);
            if (location != null) {
                var key = net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.DIMENSION, location);
                ServerLevel found = player.getServer().getLevel(key);
                if (found != null) destination = found;
            }
        }
        player.teleportTo(destination, x + 0.5D, Math.max(65, y), z + 0.5D, Set.of(), player.getYRot(), player.getXRot(), true);
        player.getPersistentData().putBoolean("therebackrooms_in_garden", false);
    }


    public static void trySpawnEncounter(ServerPlayer player) {
        if (!player.serverLevel().dimension().equals(BackroomsDimensions.BACKROOMS)
                || player.isCreative() || player.isSpectator()) return;
        ServerLevel world = player.serverLevel();
        if (world.getEntitiesOfClass(BackroomsMobBase.class, player.getBoundingBox().inflate(40.0D)).size() >= 4) return;

        int level = Math.max(0, Math.min(6, player.getPersistentData().getInt("therebackrooms_level")));
        net.minecraft.world.entity.EntityType<?> type = switch (level) {
            case 0 -> player.getRandom().nextInt(3) == 0 ? ModEntities.THE_NEIGHBOR.get()
                    : (player.getRandom().nextBoolean() ? ModEntities.STATIC_WALKER.get() : ModEntities.THE_PEEKER.get());
            case 1 -> player.getRandom().nextBoolean() ? ModEntities.THE_CLOSER.get() : ModEntities.STATIC_WALKER.get();
            case 2 -> player.getRandom().nextBoolean() ? ModEntities.THE_CLOSER.get() : ModEntities.THE_NEIGHBOR.get();
            case 3 -> player.getRandom().nextInt(3) == 0 ? ModEntities.LIGHTS_FLICKER.get() : ModEntities.THE_CLOSER.get();
            case 4 -> player.getRandom().nextBoolean() ? ModEntities.THE_NEIGHBOR.get() : ModEntities.THE_PEEKER.get();
            case 5 -> player.getRandom().nextBoolean() ? ModEntities.THE_PEEKER.get() : ModEntities.THE_CLOSER.get();
            default -> player.getRandom().nextBoolean() ? ModEntities.STATIC_WALKER.get() : ModEntities.THE_PEEKER.get();
        };

        for (int attempt = 0; attempt < 16; attempt++) {
            BlockPos candidate = player.blockPosition().offset(player.getRandom().nextInt(49) - 24, 0,
                    player.getRandom().nextInt(49) - 24);
            if (candidate.distToCenterSqr(player.getX(), player.getY(), player.getZ()) < 196.0D) continue;
            if (!world.getBlockState(candidate).isAir() || !world.getBlockState(candidate.above()).isAir()
                    || !world.getBlockState(candidate.below()).isSolid()) continue;
            var entity = type.create(world);
            if (entity == null) return;
            entity.moveTo(candidate.getX() + 0.5D, candidate.getY(), candidate.getZ() + 0.5D,
                    player.getRandom().nextFloat() * 360.0F, 0.0F);
            world.addFreshEntity(entity);
            if (player.getRandom().nextInt(5) == 0) {
                player.displayClientMessage(Component.literal("...сигнал рядом..."), true);
            }
            return;
        }
    }

    private static void sendLevelIntro(ServerPlayer player, int level) {
        String line = switch (level) {
            case 0 -> "Запись 00: Жёлтые комнаты. Не доверяй одинаковым коридорам.";
            case 1 -> "Запись 01: Склад. Слышишь трубы — значит, рядом есть проход.";
            case 2 -> "Запись 02: Тоннели. Эхо повторяет не только твои шаги.";
            case 3 -> "Запись 03: Генераторы. Свет здесь включается не просто так.";
            case 4 -> "Запись 04: Офис. Компьютеры выключены, но сигнал продолжается.";
            case 5 -> "Запись 06: Тьма. Держись освещённых участков.";
            default -> "Запись 08: Пещеры. Не каждый выход ведёт наружу.";
        };
        player.sendSystemMessage(Component.literal("[LOST SIGNAL] " + line));
    }

    private static void buildLevel(ServerLevel world, BlockPos origin, int id) {
        BlockState floor = switch (id) {
            case 0 -> Blocks.YELLOW_TERRACOTTA.defaultBlockState();
            case 1 -> Blocks.GRAY_CONCRETE.defaultBlockState();
            case 2 -> Blocks.DEEPSLATE_TILES.defaultBlockState();
            case 3 -> Blocks.COPPER_BLOCK.defaultBlockState();
            case 4 -> Blocks.QUARTZ_BLOCK.defaultBlockState();
            case 5 -> Blocks.BLACK_CONCRETE.defaultBlockState();
            default -> Blocks.MOSS_BLOCK.defaultBlockState();
        };
        BlockState wall = switch (id) {
            case 0 -> Blocks.YELLOW_WOOL.defaultBlockState();
            case 1 -> Blocks.LIGHT_GRAY_CONCRETE.defaultBlockState();
            case 2 -> Blocks.DEEPSLATE_BRICKS.defaultBlockState();
            case 3 -> Blocks.IRON_BLOCK.defaultBlockState();
            case 4 -> Blocks.WHITE_CONCRETE.defaultBlockState();
            case 5 -> Blocks.BLACKSTONE.defaultBlockState();
            default -> Blocks.MOSSY_COBBLESTONE.defaultBlockState();
        };
        for (int x = 0; x < 40; x++) for (int z = 0; z < 40; z++) {
            world.setBlock(origin.offset(x, 0, z), floor, 3);
            world.setBlock(origin.offset(x, 7, z), Blocks.SMOOTH_STONE.defaultBlockState(), 3);
            if (x == 0 || z == 0 || x == 39 || z == 39)
                for (int y = 1; y < 7; y++) world.setBlock(origin.offset(x, y, z), wall, 3);
        }
        for (int x = 5; x < 35; x++) if (x < 14 || x > 24)
            for (int y = 1; y < 5; y++) world.setBlock(origin.offset(x, y, 18), wall, 3);
        if (id == 0) {
            for (int x = 4; x < 36; x += 6) world.setBlock(origin.offset(x, 6, 8), Blocks.SEA_LANTERN.defaultBlockState(), 3);
            for (int x = 4; x < 36; x += 8) world.setBlock(origin.offset(x, 1, 29), Blocks.WET_SPONGE.defaultBlockState(), 3);
        }
        if (id == 1 || id == 3) for (int x = 4; x < 36; x += 6) {
            world.setBlock(origin.offset(x, 3, 12), Blocks.IRON_BARS.defaultBlockState(), 3);
            world.setBlock(origin.offset(x, 4, 12), Blocks.CHAIN.defaultBlockState(), 3);
        }
        if (id == 2) for (int z = 4; z < 36; z += 5) world.setBlock(origin.offset(30, 2, z), Blocks.CAMPFIRE.defaultBlockState(), 3);
        if (id == 4) for (int x = 5; x < 36; x += 7) {
            world.setBlock(origin.offset(x, 1, 12), Blocks.LECTERN.defaultBlockState(), 3);
            world.setBlock(origin.offset(x, 2, 12), Blocks.BLACK_CARPET.defaultBlockState(), 3);
        }
        if (id == 5) for (int x = 3; x < 38; x += 4) for (int z = 3; z < 38; z += 4)
            world.setBlock(origin.offset(x, 1, z), Blocks.BLACK_CARPET.defaultBlockState(), 3);
        if (id == 6) for (int x = 4; x < 36; x += 5) for (int z = 4; z < 36; z += 5)
            world.setBlock(origin.offset(x, 1, z), Blocks.MOSS_CARPET.defaultBlockState(), 3);

        // Deterministic partitions form a different corridor maze on every level.
        for (int x = 5; x < 35; x += 6) {
            int gap = 4 + Math.floorMod(x * 7 + id * 11, 27);
            if ((x + id) % 2 == 0) for (int z = 5; z < 35; z++) if (Math.abs(z - gap) > 2)
                for (int y = 1; y < 4; y++) world.setBlock(origin.offset(x, y, z), wall, 3);
        }
        for (int z = 6; z < 34; z += 8) {
            int gap = 4 + Math.floorMod(z * 3 + id * 5, 28);
            if ((z + id) % 3 == 0) for (int x = 4; x < 36; x++) if (Math.abs(x - gap) > 3)
                for (int y = 1; y < 3; y++) world.setBlock(origin.offset(x, y, z), wall, 3);
        }
        world.setBlock(origin.offset(20, 1, 39), ModBlocks.UNMARKED_DOOR.get().defaultBlockState(), 3);
        world.setBlock(origin.offset(20, 2, 39), Blocks.AIR.defaultBlockState(), 3);
    }

    private static void buildGarden(ServerLevel world, BlockPos origin, int stage) {
        BlockState floor = stage == 3 ? Blocks.MOSS_BLOCK.defaultBlockState() : Blocks.MOSSY_COBBLESTONE.defaultBlockState();
        BlockState wall = stage == 2 ? Blocks.RED_NETHER_BRICKS.defaultBlockState() : Blocks.MOSSY_STONE_BRICKS.defaultBlockState();
        for (int x = 0; x < 28; x++) for (int z = 0; z < 28; z++) {
            world.setBlock(origin.offset(x, 0, z), floor, 3);
            if (x == 0 || z == 0 || x == 27 || z == 27)
                for (int y = 1; y < 8; y++) world.setBlock(origin.offset(x, y, z), wall, 3);
        }
        if (stage < 2) for (int x = 3; x < 25; x += 4) {
            for (int y = 1; y < 7; y++) world.setBlock(origin.offset(x, y, 7), Blocks.GLASS.defaultBlockState(), 3);
            world.setBlock(origin.offset(x, 1, 15), Blocks.FLOWERING_AZALEA.defaultBlockState(), 3);
        }
        if (stage == 2) for (int x = 4; x < 24; x += 4) for (int z = 4; z < 24; z += 4)
            if ((x + z) % 3 != 0) world.setBlock(origin.offset(x, 1, z), Blocks.ROSE_BUSH.defaultBlockState(), 3);
        if (stage == 3) {
            for (int x = 5; x < 23; x += 4) world.setBlock(origin.offset(x, 1, 13), Blocks.GLOW_LICHEN.defaultBlockState(), 3);
            world.setBlock(origin.offset(14, 1, 14), Blocks.AMETHYST_BLOCK.defaultBlockState(), 3);
        }
        if (stage == 4) {
            world.setBlock(origin.offset(14, 1, 14), Blocks.BEACON.defaultBlockState(), 3);
            for (int x = 9; x < 20; x++) for (int z = 9; z < 20; z++)
                if (Math.abs(x - 14) + Math.abs(z - 14) > 5) world.setBlock(origin.offset(x, 1, z), Blocks.MAGMA_BLOCK.defaultBlockState(), 3);
            var bossBox = new net.minecraft.world.phys.AABB(origin.offset(2, 0, 2)).expandTowards(24.0D, 10.0D, 24.0D);
            if (world.getEntitiesOfClass(GiantBloomEntity.class, bossBox).isEmpty()) {
                GiantBloomEntity boss = ModEntities.GIANT_BLOOM.get().create(world);
                if (boss != null) {
                    boss.moveTo(origin.getX() + 14.5D, origin.getY() + 1.0D, origin.getZ() + 14.5D, 0.0F, 0.0F);
                    world.addFreshEntity(boss);
                }
            }
        }
        world.setBlock(origin.offset(4, 1, 4), Blocks.LODESTONE.defaultBlockState(), 3);
        world.setBlock(origin.offset(23, 1, 23), Blocks.SEA_LANTERN.defaultBlockState(), 3);
        if (stage < 4) for (int[] at : new int[][]{{7, 7}, {20, 8}, {8, 20}, {20, 20}}) {
            BlockPos eyePos = origin.offset(at[0], 1, at[1]);
            if (world.getEntitiesOfClass(FlowerEyeEntity.class, new net.minecraft.world.phys.AABB(eyePos).inflate(2)).isEmpty()) {
                FlowerEyeEntity eye = ModEntities.FLOWER_EYE.get().create(world);
                if (eye != null) {
                    eye.moveTo(eyePos.getX() + 0.5D, eyePos.getY(), eyePos.getZ() + 0.5D, 0, 0);
                    world.addFreshEntity(eye);
                }
            }
        }
        world.setBlock(origin.offset(14, 1, 27), ModBlocks.UNMARKED_DOOR.get().defaultBlockState(), 3);
    }
}
