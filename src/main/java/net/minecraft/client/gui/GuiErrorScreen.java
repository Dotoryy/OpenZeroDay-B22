package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.resources.I18n;

public class GuiErrorScreen extends GuiScreen
{
    private String textValue;
    private String textValue2;

    public GuiErrorScreen(String textValue, String textValue2)
    {
        this.textValue = textValue;
        this.textValue2 = textValue2;
    }

    public void initGui()
    {
        super.initGui();
        this.buttonList.add(new GuiButton(0, this.width / 2 - 100, 140, I18n.format("gui.cancel", new Object[0])));
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        this.drawGradientRect(0, 0, this.width, this.height, -12574688, -11530224);
        this.drawCenteredString(this.fontRendererObj, this.textValue, this.width / 2, 90, 16777215);
        this.drawCenteredString(this.fontRendererObj, this.textValue2, this.width / 2, 110, 16777215);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    public void keyTyped(char typedChar, int keyCode) throws IOException
    {
    }

    public void actionPerformed(GuiButton button) throws IOException
    {
        this.mc.displayGuiScreen((GuiScreen)null);
    }
}
