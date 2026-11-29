package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;

public class GuiListButton extends GuiButton
{
    private boolean enabledFlag;
    private String localizationStr;
    private final GuiPageButtonList.GuiResponder guiResponder;

    public GuiListButton(GuiPageButtonList.GuiResponder responder, int posX, int posY, int posZ, String localizationStr, boolean enabledFlag)
    {
        super(posX, posY, posZ, 150, 20, "");
        this.localizationStr = localizationStr;
        this.enabledFlag = enabledFlag;
        this.displayString = this.buildDisplayString();
        this.guiResponder = responder;
    }

    private String buildDisplayString()
    {
        return I18n.format(this.localizationStr, new Object[0]) + ": " + (this.enabledFlag ? I18n.format("gui.yes", new Object[0]) : I18n.format("gui.no", new Object[0]));
    }

    public void applyFlag(boolean enabledFlag)
    {
        this.enabledFlag = enabledFlag;
        this.displayString = this.buildDisplayString();
        this.guiResponder.processInt2(this.id, enabledFlag);
    }

    public boolean mousePressed(Minecraft mc, int mouseX, int mouseY)
    {
        if (super.mousePressed(mc, mouseX, mouseY))
        {
            this.enabledFlag = !this.enabledFlag;
            this.displayString = this.buildDisplayString();
            this.guiResponder.processInt2(this.id, this.enabledFlag);
            return true;
        }
        else
        {
            return false;
        }
    }
}
