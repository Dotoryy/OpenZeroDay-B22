package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;

public class GuiLabel extends Gui
{
    protected int intValue = 200;
    protected int intValue2 = 20;
    public int intValue3;
    public int intValue4;
    private List<String> itemList;
    public int intValue5;
    private boolean centered;
    public boolean visible = true;
    private boolean labelBgEnabled;
    private int intValue6;
    private int intValue7;
    private int intValue8;
    private int intValue9;
    private FontRenderer fontRenderer;
    private int intValue10;

    public GuiLabel(FontRenderer fontRendererObj, int intValue5, int intValue3, int intValue4, int intValue, int intValue2, int intValue6)
    {
        this.fontRenderer = fontRendererObj;
        this.intValue5 = intValue5;
        this.intValue3 = intValue3;
        this.intValue4 = intValue4;
        this.intValue = intValue;
        this.intValue2 = intValue2;
        this.itemList = Lists.<String>newArrayList();
        this.centered = false;
        this.labelBgEnabled = false;
        this.intValue6 = intValue6;
        this.intValue7 = -1;
        this.intValue8 = -1;
        this.intValue9 = -1;
        this.intValue10 = 0;
    }

    public void applyString(String str)
    {
        this.itemList.add(I18n.format(str, new Object[0]));
    }

    public GuiLabel setCentered()
    {
        this.centered = true;
        return this;
    }

    public void drawLabel(Minecraft mc, int mouseX, int mouseY)
    {
        if (this.visible)
        {
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            this.drawLabelBackground(mc, mouseX, mouseY);
            int i = this.intValue4 + this.intValue2 / 2 + this.intValue10 / 2;
            int j = i - this.itemList.size() * 10 / 2;

            for (int k = 0; k < this.itemList.size(); ++k)
            {
                if (this.centered)
                {
                    this.drawCenteredString(this.fontRenderer, (String)this.itemList.get(k), this.intValue3 + this.intValue / 2, j + k * 10, this.intValue6);
                }
                else
                {
                    this.drawString(this.fontRenderer, (String)this.itemList.get(k), this.intValue3, j + k * 10, this.intValue6);
                }
            }
        }
    }

    protected void drawLabelBackground(Minecraft mcIn, int value, int value2)
    {
        if (this.labelBgEnabled)
        {
            int i = this.intValue + this.intValue10 * 2;
            int j = this.intValue2 + this.intValue10 * 2;
            int k = this.intValue3 - this.intValue10;
            int l = this.intValue4 - this.intValue10;
            drawRect(k, l, k + i, l + j, this.intValue7);
            this.drawHorizontalLine(k, k + i, l, this.intValue8);
            this.drawHorizontalLine(k, k + i, l + j, this.intValue9);
            this.drawVerticalLine(k, l, l + j, this.intValue8);
            this.drawVerticalLine(k + i, l, l + j, this.intValue9);
        }
    }
}
