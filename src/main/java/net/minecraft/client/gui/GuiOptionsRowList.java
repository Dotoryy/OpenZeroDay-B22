package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;

public class GuiOptionsRowList extends GuiListExtended
{
    private final List<GuiOptionsRowList.Row> itemList = Lists.<GuiOptionsRowList.Row>newArrayList();

    public GuiOptionsRowList(Minecraft mcIn, int value, int value2, int value3, int value4, int value5, GameSettings.Options... optionsArray)
    {
        super(mcIn, value, value2, value3, value4, value5);
        this.enabledFlag = false;

        for (int i = 0; i < optionsArray.length; i += 2)
        {
            GameSettings.Options gamesettings$options = optionsArray[i];
            GameSettings.Options gamesettings$options1 = i < optionsArray.length - 1 ? optionsArray[i + 1] : null;
            GuiButton guibutton = this.computeGuiButtonFromMinecraft(mcIn, value / 2 - 155, 0, gamesettings$options);
            GuiButton guibutton1 = this.computeGuiButtonFromMinecraft(mcIn, value / 2 - 155 + 160, 0, gamesettings$options1);
            this.itemList.add(new GuiOptionsRowList.Row(guibutton, guibutton1));
        }
    }

    private GuiButton computeGuiButtonFromMinecraft(Minecraft mcIn, int value, int value2, GameSettings.Options options)
    {
        if (options == null)
        {
            return null;
        }
        else
        {
            int i = options.returnEnumOrdinal();
            return (GuiButton)(options.getEnumFloat() ? new GuiOptionSlider(i, value, value2, options) : new GuiOptionButton(i, value, value2, options, mcIn.gameSettings.getKeyBinding(options)));
        }
    }

    public GuiOptionsRowList.Row getListEntry(int index)
    {
        return (GuiOptionsRowList.Row)this.itemList.get(index);
    }

    protected int getSize()
    {
        return this.itemList.size();
    }

    public int getListWidth()
    {
        return 400;
    }

    protected int getScrollBarX()
    {
        return super.getScrollBarX() + 32;
    }

    public static class Row implements GuiListExtended.IGuiListEntry
    {
        private final Minecraft minecraft = Minecraft.getMinecraft();
        private final GuiButton guiButton;
        private final GuiButton guiButton2;

        public Row(GuiButton guiButton, GuiButton guiButton2)
        {
            this.guiButton = guiButton;
            this.guiButton2 = guiButton2;
        }

        public void drawEntry(int slotIndex, int x, int y, int listWidth, int slotHeight, int mouseX, int mouseY, boolean isSelected)
        {
            if (this.guiButton != null)
            {
                this.guiButton.yPosition = y;
                this.guiButton.drawButton(this.minecraft, mouseX, mouseY);
            }

            if (this.guiButton2 != null)
            {
                this.guiButton2.yPosition = y;
                this.guiButton2.drawButton(this.minecraft, mouseX, mouseY);
            }
        }

        public boolean mousePressed(int slotIndex, int srcY, int srcZ, int destX, int destY, int destZ)
        {
            if (this.guiButton.mousePressed(this.minecraft, srcY, srcZ))
            {
                if (this.guiButton instanceof GuiOptionButton)
                {
                    this.minecraft.gameSettings.setOptionValue(((GuiOptionButton)this.guiButton).returnEnumOptions(), 1);
                    this.guiButton.displayString = this.minecraft.gameSettings.getKeyBinding(GameSettings.Options.getEnumOptions(this.guiButton.id));
                }

                return true;
            }
            else if (this.guiButton2 != null && this.guiButton2.mousePressed(this.minecraft, srcY, srcZ))
            {
                if (this.guiButton2 instanceof GuiOptionButton)
                {
                    this.minecraft.gameSettings.setOptionValue(((GuiOptionButton)this.guiButton2).returnEnumOptions(), 1);
                    this.guiButton2.displayString = this.minecraft.gameSettings.getKeyBinding(GameSettings.Options.getEnumOptions(this.guiButton2.id));
                }

                return true;
            }
            else
            {
                return false;
            }
        }

        public void mouseReleased(int slotIndex, int x, int y, int mouseEvent, int relativeX, int relativeY)
        {
            if (this.guiButton != null)
            {
                this.guiButton.mouseReleased(x, y);
            }

            if (this.guiButton2 != null)
            {
                this.guiButton2.mouseReleased(x, y);
            }
        }

        public void setSelected(int posX, int posY, int posZ)
        {
        }
    }
}
