package antigers.melancholic_beds;

import antigers.melancholic_beds.config.MelancholicConfig;
import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditionType;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.core.HolderGetter;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

public class Recipes {
	public record WoolRecipeConfigCondition() implements ResourceCondition {
		private static final Identifier ID = Identifier.fromNamespaceAndPath(MelancholicBeds.MOD_ID, "enable_wool_crafting_recipe");
		private static final MapCodec<WoolRecipeConfigCondition> CODEC = MapCodec.unit(WoolRecipeConfigCondition::new);
		public static final ResourceConditionType<WoolRecipeConfigCondition> TYPE = ResourceConditionType.create(ID, CODEC);

		@Override
		public boolean test(HolderGetter.@Nullable Provider registryInfo) {
			return !MelancholicConfig.disableWoolCrafting();
		}

		@Override
		public ResourceConditionType<?> getType() {
			return TYPE;
		}
	}

	public static void register() {
		ResourceConditions.register(WoolRecipeConfigCondition.TYPE);
	}
}
