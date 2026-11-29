package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.realms.RealmsClickableScrolledSelectionList;
import net.minecraft.realms.Tezzelator;
import org.lwjgl.input.Mouse;

public class GuiClickableScrolledSelectionListProxy extends GuiSlot
{
    private final RealmsClickableScrolledSelectionList realmsClickableScrolledSelectionList;

    public GuiClickableScrolledSelectionListProxy(RealmsClickableScrolledSelectionList selectionList, int value, int value2, int value3, int value4, int value5)
    {
        super(Minecraft.getMinecraft(), value, value2, value3, value4, value5);
        this.realmsClickableScrolledSelectionList = selectionList;
    }

    protected int getSize()
    {
        return this.realmsClickableScrolledSelectionList.getItemCount();
    }

    protected void elementClicked(int slotIndex, boolean isDoubleClick, int mouseX, int mouseY)
    {
        this.realmsClickableScrolledSelectionList.selectItem(slotIndex, isDoubleClick, mouseX, mouseY);
    }

    protected boolean isSelected(int slotIndex)
    {
        return this.realmsClickableScrolledSelectionList.isSelectedItem(slotIndex);
    }

    protected void drawBackground()
    {
        this.realmsClickableScrolledSelectionList.renderBackground();
    }

    protected void drawSlot(int entryID, int srcY, int srcZ, int destX, int mouseXIn, int mouseYIn)
    {
        this.realmsClickableScrolledSelectionList.renderItem(entryID, srcY, srcZ, destX, mouseXIn, mouseYIn);
    }

    public int getWidth()
    {
        return super.width;
    }

    public int getMouseY()
    {
        return super.mouseY;
    }

    public int getMouseX()
    {
        return super.mouseX;
    }

    protected int getContentHeight()
    {
        return this.realmsClickableScrolledSelectionList.getMaxPosition();
    }

    protected int getScrollBarX()
    {
        return this.realmsClickableScrolledSelectionList.getScrollbarPosition();
    }

    public void handleMouseInput()
    {
        super.handleMouseInput();

        if (this.scrollMultiplier > 0.0F && Mouse.getEventButtonState())
        {
            this.realmsClickableScrolledSelectionList.customMouseEvent(this.top, this.bottom, this.headerPadding, this.amountScrolled, this.slotHeight);
        }
    }

    public void processInt3(int posX, int posY, int posZ, Tezzelator tezzelator)
    {
        this.realmsClickableScrolledSelectionList.renderSelected(posX, posY, posZ, tezzelator);
    }

    protected void drawSelectionBox(int left, int top, int mouseXIn, int mouseYIn)
    {
        int i = this.getSize();

        for (int j = 0; j < i; ++j)
        {
            int k = top + j * this.slotHeight + this.headerPadding;
            int l = this.slotHeight - 4;

            if (k > this.bottom || k + l < this.top)
            {
                this.processInt6(j, left, k);
            }

            if (this.showSelectionBox && this.isSelected(j))
            {
                this.processInt3(this.width, k, l, Tezzelator.instance);
            }

            this.drawSlot(j, left, k, l, mouseXIn, mouseYIn);
        }
    }
}
