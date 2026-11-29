package se.frejaware.client.Particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

public class FHeartParticle extends SingleQuadParticle {
	private FHeartParticle(final ClientLevel level, final double x, final double y, final double z, final TextureAtlasSprite sprite) {
		super(level, x, y, z, 0.0F, 0.0F, 0.0F, sprite);
		this.speedUpWhenYMotionIsBlocked = true;
		this.friction = 0.86F;
		this.xd *= 0.01F;
		this.yd *= 0.01F;
		this.zd *= 0.01F;
		this.yd += 0.1;
		this.quadSize *= 0.5F;
		this.lifetime = 16;
		this.hasPhysics = false;
	}

	public SingleQuadParticle.Layer getLayer() {
		return Layer.OPAQUE;
	}

	public float getQuadSize(final float a) {
		return this.quadSize * Mth.clamp(((float)this.age + a) / (float)this.lifetime * 32.0F, 0.0F, 1.0F);
	}

	public static class Provider implements ParticleProvider<SimpleParticleType> {
		private final SpriteSet sprite;

		public Provider(final SpriteSet sprite) {
			this.sprite = sprite;
		}

		public Particle createParticle(
				final SimpleParticleType options, final ClientLevel level,
				final double x, final double y, final double z, final double xAux, final double yAux, final double zAux, final RandomSource random) {
			FHeartParticle particle = new FHeartParticle(level, x, y, z, this.sprite.get(random));
			return particle;
		}
	}
}