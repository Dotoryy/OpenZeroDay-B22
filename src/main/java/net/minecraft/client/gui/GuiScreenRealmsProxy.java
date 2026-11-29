package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.realms.RealmsButton;
import net.minecraft.realms.RealmsScreen;

public class GuiScreenRealmsProxy extends GuiScreen
{
    private RealmsScreen realmsScreen;

    public GuiScreenRealmsProxy(RealmsScreen realmsScreen)
    {
        this.realmsScreen = realmsScreen;
        super.buttonList = Collections.<GuiButton>synchronizedList(Lists.<GuiButton>newArrayList());
    }

    public RealmsScreen getRealmsScreen()
    {
        return this.realmsScreen;
    }

    public void initGui()
    {
        this.realmsScreen.init();
        super.initGui();
    }

    public void processString(String str, int posX, int posY, int posZ)
    {
        super.drawCenteredString(this.fontRendererObj, str, posX, posY, posZ);
    }

    public void processString2(String str, int posX, int posY, int posZ, boolean enabled)
    {
        if (enabled)
        {
            super.drawString(this.fontRendererObj, str, posX, posY, posZ);
        }
        else
        {
            this.fontRendererObj.drawString(str, posX, posY, posZ);
        }
    }

    public void drawTexturedModalRect(int x, int y, int textureX, int textureY, int width, int height)
    {
        this.realmsScreen.blit(x, y, textureX, textureY, width, height);
        super.drawTexturedModalRect(x, y, textureX, textureY, width, height);
    }

    public void drawGradientRect(int left, int top, int right, int bottom, int startColor, int endColor)
    {
        super.drawGradientRect(left, top, right, bottom, startColor, endColor);
    }

    public void drawDefaultBackground()
    {
        super.drawDefaultBackground();
    }

    public boolean doesGuiPauseGame()
    {
        return super.doesGuiPauseGame();
    }

    public void drawWorldBackground(int tint)
    {
        super.drawWorldBackground(tint);
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        this.realmsScreen.render(mouseX, mouseY, partialTicks);
    }

    public void renderToolTip(ItemStack stack, int x, int y)
    {
        super.renderToolTip(stack, x, y);
    }

    public void drawCreativeTabHoveringText(String tabName, int mouseX, int mouseY)
    {
        super.drawCreativeTabHoveringText(tabName, mouseX, mouseY);
    }

    public void drawHoveringText(List<String> textLines, int x, int y)
    {
        super.drawHoveringText(textLines, x, y);
    }

    public void updateScreen()
    {
        this.realmsScreen.tick();
        super.updateScreen();
    }

    public int fetchInt()
    {
        return this.fontRendererObj.FONT_HEIGHT;
    }

    public int computeIntFromString(String str)
    {
        return this.fontRendererObj.getStringWidth(str);
    }

    public void processString3(String str, int posX, int posY, int posZ)
    {
        this.fontRendererObj.drawStringWithShadow(str, (float)posX, (float)posY, posZ);
    }

    public List<String> computeListFromString(String str, int value)
    {
        return this.fontRendererObj.listFormattedStringToWidth(str, value);
    }

    public final void actionPerformed(GuiButton button) throws IOException
    {
        this.realmsScreen.buttonClicked(((GuiButtonRealmsProxy)button).getRealmsButton());
    }

    public void handleAction()
    {
        super.buttonList.clear();
    }

    public void applyRealmsButton(RealmsButton realmsButton)
    {
        super.buttonList.add(realmsButton.getProxy());
    }

    public List<RealmsButton> fetchList()
    {
        List<RealmsButton> list = Lists.<RealmsButton>newArrayListWithExpectedSize(super.buttonList.size());

        for (GuiButton guibutton : super.buttonList)
        {
            list.add(((GuiButtonRealmsProxy)guibutton).getRealmsButton());
        }

        return list;
    }

    public void applyRealmsButton2(RealmsButton realmsButton)
    {
        super.buttonList.remove(realmsButton.getProxy());
    }

    public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException
    {
        this.realmsScreen.mouseClicked(mouseX, mouseY, mouseButton);
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    public void handleMouseInput() throws IOException
    {
        this.realmsScreen.mouseEvent();
        super.handleMouseInput();
    }

    public void handleKeyboardInput() throws IOException
    {
        this.realmsScreen.keyboardEvent();
        super.handleKeyboardInput();
    }

    public void mouseReleased(int mouseX, int mouseY, int state)
    {
        this.realmsScreen.mouseReleased(mouseX, mouseY, state);
    }

    public void mouseClickMove(int mouseX, int mouseY, int clickedMouseButton, long timeSinceLastClick)
    {
        this.realmsScreen.mouseDragged(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
    }

    public void keyTyped(char typedChar, int keyCode) throws IOException
    {
        this.realmsScreen.keyPressed(typedChar, keyCode);
    }

    public void confirmClicked(boolean result, int id)
    {
        this.realmsScreen.confirmResult(result, id);
    }

    public void onGuiClosed()
    {
        this.realmsScreen.removed();
        super.onGuiClosed();
    }
}
