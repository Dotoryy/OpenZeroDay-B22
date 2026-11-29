package net.optifine.gui;

import java.awt.Rectangle;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public interface TooltipProvider
{
    Rectangle getTooltipBounds(GuiScreen guiscreen, int index, int index1);

    String[] getTooltipLines(GuiButton guibutton, int index2);

    boolean isRenderBorder();
}
