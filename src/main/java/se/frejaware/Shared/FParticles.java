package se.frejaware.Shared;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import se.frejaware.F;

public class FParticles {
	public static final SimpleParticleType PEAR_LEAVES = FabricParticleTypes.simple();
	public static final SimpleParticleType JACARANDA_LEAVES = FabricParticleTypes.simple();
	public static final SimpleParticleType SNOWFLAKE = FabricParticleTypes.simple();
	public static final SimpleParticleType GLACIERMAN = FabricParticleTypes.simple();
	public static final SimpleParticleType PINK_HEART = FabricParticleTypes.simple();

	public static void init() {
		Registry.register(BuiltInRegistries.PARTICLE_TYPE, F.id("pear_leaves"), FParticles.PEAR_LEAVES);
		Registry.register(BuiltInRegistries.PARTICLE_TYPE, F.id("jacaranda_leaves"), FParticles.JACARANDA_LEAVES);
		Registry.register(BuiltInRegistries.PARTICLE_TYPE, F.id("snowflake"), FParticles.SNOWFLAKE);
		Registry.register(BuiltInRegistries.PARTICLE_TYPE, F.id("glacierman"), FParticles.GLACIERMAN);
		Registry.register(BuiltInRegistries.PARTICLE_TYPE, F.id("pink_heart"), FParticles.PINK_HEART);
	}
}