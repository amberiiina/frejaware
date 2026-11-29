package se.frejaware.Blocks.Custom.Plants;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.component.SuspiciousStewEffects;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import se.frejaware.Shared.FParticles;

public class FRegenerationRoseBlock extends FlowerBlock {
	public FRegenerationRoseBlock(final Holder<MobEffect> mobEffect, final float effectSeconds, final BlockBehaviour.Properties properties) {
		this(makeEffectList(mobEffect, effectSeconds), properties);
	}

	public FRegenerationRoseBlock(final SuspiciousStewEffects suspiciousStewEffects, final BlockBehaviour.Properties properties) {
		super(suspiciousStewEffects, properties);
	}

	protected boolean mayPlaceOn(final BlockState state, final BlockGetter level, final BlockPos pos) {
		return state.is(BlockTags.SUPPORTS_VEGETATION);
	}

	public void animateTick(final BlockState state, final Level level, final BlockPos pos, final RandomSource random) {
		VoxelShape shape = this.getShape(state, level, pos, CollisionContext.empty());
		Vec3 shapeCenter = shape.bounds().getCenter();
		double x = (double)pos.getX() + shapeCenter.x;
		double z = (double)pos.getZ() + shapeCenter.z;

		for(int i = 0; i < 3; ++i) {
			if (random.nextBoolean()) {
				level.addParticle(FParticles.PINK_HEART,
						x + random.nextDouble() / (double)5.0F,
						(double)pos.getY() + ((double)0.5F - random.nextDouble()),
						z + random.nextDouble() / (double)5.0F,
						0.0F, 0.0F, 0.0F
				);
			}
		}
	}

	protected void entityInside(final BlockState state, final Level level, final BlockPos pos, final Entity entity, final InsideBlockEffectApplier effectApplier, final boolean isPrecise) {
		if (level instanceof ServerLevel serverLevel) {
			if (entity instanceof LivingEntity livingEntity) {
				livingEntity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 40));
			}
		}
	}

	public MobEffectInstance getBeeInteractionEffect() {
		return new MobEffectInstance(MobEffects.REGENERATION, 40);
	}
}