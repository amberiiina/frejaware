package se.frejaware.client.Model.Villager;

import net.minecraft.client.renderer.entity.state.VillagerRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.npc.villager.VillagerType;
import se.frejaware.F;

import java.util.Random;

public class VillagerVariants {
	public static final Identifier[] TEXTURES = {
			F.id("textures/entity/villager/italian1.png"),
			F.id("textures/entity/villager/italian2.png"),
			F.id("textures/entity/villager/italian3.png"),
			F.id("textures/entity/villager/arab1.png"),
			F.id("textures/entity/villager/arab2.png"),
			F.id("textures/entity/villager/arab3.png"),
			F.id("textures/entity/villager/subsaharan1.png"),
			F.id("textures/entity/villager/subsaharan2.png"),
			F.id("textures/entity/villager/subsaharan3.png"),
			F.id("textures/entity/villager/nordic1.png"),
			F.id("textures/entity/villager/nordic2.png"),
			F.id("textures/entity/villager/nordic3.png")
	};
	public static final Identifier[] BABY_TEXTURES = {
			F.id("textures/entity/villager/italian1_baby.png"),
			F.id("textures/entity/villager/italian2_baby.png"),
			F.id("textures/entity/villager/italian3_baby.png"),
			F.id("textures/entity/villager/arab1_baby.png"),
			F.id("textures/entity/villager/arab2_baby.png"),
			F.id("textures/entity/villager/arab3_baby.png"),
			F.id("textures/entity/villager/subsaharan1_baby.png"),
			F.id("textures/entity/villager/subsaharan2_baby.png"),
			F.id("textures/entity/villager/subsaharan3_baby.png"),
			F.id("textures/entity/villager/nordic1_baby.png"),
			F.id("textures/entity/villager/nordic2_baby.png"),
			F.id("textures/entity/villager/nordic3_baby.png")
	};

	public static Identifier texture(VillagerRenderState state) {
		Random random = new Random(((VillagerVariantHolder) state).frejaware$getVariant());
		int texture = random.nextInt(3);
		var type = state.getVillagerData().type();
		if (type.is(VillagerType.DESERT)) {
			texture += 3;
			if (random.nextBoolean() && random.nextBoolean()) {
				texture += 3;
			}
		} else if (type.is(VillagerType.SAVANNA)) {
			texture += 6;
		} else if (type.is(VillagerType.SNOW) || type.is(VillagerType.TAIGA)) {
			texture += 9;
		}
		return state.isBaby ? BABY_TEXTURES[texture] : TEXTURES[texture];
	}

	private VillagerVariants() {}
}