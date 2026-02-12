package io.arona74.conquestarmorreicompat.rei;

import me.shedaniel.math.Point;
import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.gui.Renderer;
import me.shedaniel.rei.api.client.gui.widgets.Widget;
import me.shedaniel.rei.api.client.gui.widgets.Widgets;
import me.shedaniel.rei.api.client.registry.display.DisplayCategory;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.util.EntryStacks;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public class ArmsStationCategory implements DisplayCategory<ArmsStationDisplay> {

    @Override
    public CategoryIdentifier<? extends ArmsStationDisplay> getCategoryIdentifier() {
        return ConquestArmorREIPlugin.ARMS_STATION;
    }

    @Override
    public Text getTitle() {
        return Text.translatable("rei.conquestarmorreicompat.arms_station");
    }

    @Override
    public Renderer getIcon() {
        return EntryStacks.of(Registries.ITEM.get(new Identifier("conquest_armory", "arms_station")));
    }

    @Override
    public List<Widget> setupDisplay(ArmsStationDisplay display, Rectangle bounds) {
        Point startPoint = new Point(bounds.getCenterX() - 41, bounds.getCenterY() - 13);
        List<Widget> widgets = new ArrayList<>();

        widgets.add(Widgets.createRecipeBase(bounds));

        widgets.add(Widgets.createSlot(new Point(startPoint.x + 4, startPoint.y + 5))
                .entries(display.getInputEntries().get(0)).markInput());

        widgets.add(Widgets.createArrow(new Point(startPoint.x + 27, startPoint.y + 4)));

        widgets.add(Widgets.createResultSlotBackground(new Point(startPoint.x + 61, startPoint.y + 5)));

        widgets.add(Widgets.createSlot(new Point(startPoint.x + 61, startPoint.y + 5))
                .entries(display.getOutputEntries().get(0))
                .disableBackground()
                .markOutput());

        return widgets;
    }

    @Override
    public int getDisplayHeight() {
        return 36;
    }
}
