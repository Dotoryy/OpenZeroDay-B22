package net.minecraft.client.gui;

import intent.zeroday.command.impl.SelfdestructCommand;
import intent.zeroday.util.render.Render2DUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.MathHelper;

public class GuiOptionSlider extends GuiButton
{
    private float sliderValue;
    public boolean dragging;
    private GameSettings.Options options;
    private final float floatValue;
    private final float floatValue2;

    public GuiOptionSlider(int posX, int posY, int posZ, GameSettings.Options options)
    {
        this(posX, posY, posZ, options, 0.0F, 1.0F);
    }

    public GuiOptionSlider(int posX, int posY, int posZ, GameSettings.Options options, float floatValue, float floatValue2)
    {
        super(posX, posY, posZ, 150, 20, "");
        this.sliderValue = 1.0F;
        this.options = options;
        this.floatValue = floatValue;
        this.floatValue2 = floatValue2;
        Minecraft minecraft = Minecraft.getMinecraft();
        this.sliderValue = options.normalizeValue(minecraft.gameSettings.getOptionFloatValue(options));
        this.displayString = minecraft.gameSettings.getKeyBinding(options);
    }

    protected int getHoverState(boolean mouseOver)
    {
        return 0;
    }

    public void mouseDragged(Minecraft mc, int mouseX, int mouseY)
    {
        if (this.visible)
        {
            if (this.dragging)
            {
                this.sliderValue = (float)(mouseX - (this.xPosition + 4)) / (float)(this.width - 8);
                this.sliderValue = MathHelper.clamp_float(this.sliderValue, 0.0F, 1.0F);
                float f = this.options.denormalizeValue(this.sliderValue);
                mc.gameSettings.setOptionFloatValue(this.options, f);
                this.sliderValue = this.options.normalizeValue(f);
                this.displayString = mc.gameSettings.getKeyBinding(this.options);
            }

            if (SelfdestructCommand.hasShowGUISetting)
            {
                mc.getTextureManager().bindTexture(buttonTextures);
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                this.drawTexturedModalRect(this.xPosition + (int)(this.sliderValue * (float)(this.width - 8)), this.yPosition, 0, 66, 4, 20);
                this.drawTexturedModalRect(this.xPosition + (int)(this.sliderValue * (float)(this.width - 8)) + 4, this.yPosition, 196, 66, 4, 20);
            }
            else
            {
                Render2DUtil.handleAngle2((float)(this.xPosition + (int)(this.sliderValue * (float)(this.width - 4)) + (int)(this.sliderValue * 2.0F)), (float)this.yPosition, 2.0F, 20.0F, Render2DUtil.transformIndex3(-1, this.animationTimer.getOutput() / 2.0F + 0.5F));
            }
        }
    }

    public boolean mousePressed(Minecraft mc, int mouseX, int mouseY)
    {
        if (super.mousePressed(mc, mouseX, mouseY))
        {
            this.sliderValue = (float)(mouseX - (this.xPosition + 4)) / (float)(this.width - 8);
            this.sliderValue = MathHelper.clamp_float(this.sliderValue, 0.0F, 1.0F);
            mc.gameSettings.setOptionFloatValue(this.options, this.options.denormalizeValue(this.sliderValue));
            this.displayString = mc.gameSettings.getKeyBinding(this.options);
            this.dragging = true;
            return true;
        }
        else
        {
            return false;
        }
    }

    public void mouseReleased(int mouseX, int mouseY)
    {
        this.dragging = false;
    }
}
