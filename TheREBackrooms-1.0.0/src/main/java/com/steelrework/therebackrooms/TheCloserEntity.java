package com.steelrework.therebackrooms;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;

public class TheCloserEntity extends BackroomsMobBase {
    public TheCloserEntity(EntityType<? extends Zombie> type, Level level) { super(type, level); }
    @Override protected void registerGoals() {
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.12D, true));
        goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 0.8D));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }
    @Override public void tick() {
        super.tick();
        if (!level().isClientSide && tickCount % 5 == 0) {
            Player p = level().getNearestPlayer(this, 1.45D);
            if (p != null) {
                p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 50, 0, false, false, true));
                p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 50, 0, false, false, true));
                p.displayClientMessage(Component.literal("▓▒░ SIGNAL LOST ░▒▓"), true);
                BlockPos safe = findDisplacement(p.blockPosition());
                p.teleportTo(safe.getX() + 0.5D, safe.getY(), safe.getZ() + 0.5D);
                discard();
            }
        }
    }
    private BlockPos findDisplacement(BlockPos origin) {
        for (int i=0;i<24;i++) {
            BlockPos candidate=origin.offset(random.nextInt(101)-50,0,random.nextInt(101)-50);
            if (level().getBlockState(candidate).isAir() && level().getBlockState(candidate.above()).isAir()
                && level().getBlockState(candidate.below()).isSolid()) return candidate;
        }
        return origin.offset(50,0,0);
    }
}
