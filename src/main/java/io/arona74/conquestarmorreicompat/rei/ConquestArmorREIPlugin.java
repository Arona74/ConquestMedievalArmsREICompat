package io.arona74.conquestarmorreicompat.rei;

import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.category.CategoryRegistry;
import me.shedaniel.rei.api.client.registry.display.DisplayRegistry;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.util.EntryStacks;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.recipe.Recipe;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class ConquestArmorREIPlugin implements REIClientPlugin {
    public static final CategoryIdentifier<ArmsStationDisplay> ARMS_STATION =
        CategoryIdentifier.of(new Identifier("conquest_armory", "arms_station"));

    @Override
    public void registerCategories(CategoryRegistry registry) {
        if (!FabricLoader.getInstance().isModLoaded("conq_medieval_arms-mod")) {
            return;
        }

        registry.add(new ArmsStationCategory());

        registry.addWorkstations(ARMS_STATION,
            EntryStacks.of(Registries.ITEM.get(new Identifier("conquest_armory", "arms_station"))));
    }

    @Override
    public void registerDisplays(DisplayRegistry registry) {
        if (!FabricLoader.getInstance().isModLoaded("conq_medieval_arms-mod")) {
            return;
        }

        Identifier armsStationId = new Identifier("conquest_armory", "arms_station");
        registry.registerFiller(
            Recipe.class,
            recipe -> armsStationId.equals(Registries.RECIPE_TYPE.getId(recipe.getType())),
            recipe -> new ArmsStationDisplay(recipe)
        );
    }
}
