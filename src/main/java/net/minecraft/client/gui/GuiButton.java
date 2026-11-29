package net.minecraft.client.gui;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.impl.SelfdestructCommand;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.ui.component.HudRendererMinecraftHelper;
import intent.zeroday.util.render.Render2DUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public class GuiButton extends Gui
{
    public static final ResourceLocation buttonTextures = new ResourceLocation("textures/gui/widgets.png");
    public AnimationTimer animationTimer = new AnimationTimer();
    public AnimationTimer animationTimer2 = new AnimationTimer();
    public int width;
    public int height;
    public int xPosition;
    public int yPosition;
    public String displayString;
    public int id;
    public boolean enabled;
    public boolean visible;
    public boolean hovered;

    public GuiButton(int buttonId, int x, int y, String buttonText)
    {
        this(buttonId, x, y, 200, 20, buttonText);
    }

    public GuiButton(int buttonId, int x, int y, int widthIn, int heightIn, String buttonText)
    {
        this.width = 200;
        this.height = 20;
        this.enabled = true;
        this.visible = true;
        this.id = buttonId;
        this.xPosition = x;
        this.yPosition = y;
        this.width = widthIn;
        this.height = heightIn;
        this.displayString = buttonText;
    }

    protected int getHoverState(boolean mouseOver)
    {
        int i = 1;

        if (!this.enabled)
        {
            i = 0;
        }
        else if (mouseOver)
        {
            i = 2;
        }

        return i;
    }

    public void drawButton(Minecraft mc, int mouseX, int mouseY)
    {
        if (this.visible)
        {
            FontRenderer fontrenderer = mc.fontRendererObj;
            this.hovered = mouseX >= this.xPosition && mouseY >= this.yPosition && mouseX < this.xPosition + this.width && mouseY < this.yPosition + this.height;
            mc.getTextureManager().bindTexture(buttonTextures);

            if (SelfdestructCommand.hasShowGUISetting)
            {
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                int i = this.getHoverState(this.hovered);
                GlStateManager.enableBlend();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                GlStateManager.blendFunc(770, 771);
                this.drawTexturedModalRect(this.xPosition, this.yPosition, 0, 46 + i * 20, this.width / 2, this.height);
                this.drawTexturedModalRect(this.xPosition + this.width / 2, this.yPosition, 200 - this.width / 2, 46 + i * 20, this.width / 2, this.height);
                this.mouseDragged(mc, mouseX, mouseY);
                int j = 14737632;

                if (!this.enabled)
                {
                    j = 10526880;
                }
                else if (this.hovered)
                {
                    j = 16777120;
                }

                this.drawCenteredString(fontrenderer, this.displayString, this.xPosition + this.width / 2, this.yPosition + (this.height - 8) / 2, j);
            }
            else
            {
                boolean customFont = ZeroDayClient.gui2.defaultSetting.is("Custom");
                Render2DUtil.handleAngle2((float)this.xPosition, (float)this.yPosition, (float)this.width, (float)this.height, Render2DUtil.transformIndex3(-16777216, 0.65F - this.animationTimer.getOutput() / 2.5F));
                float underlineHeight = 2.0F * this.animationTimer.getOutput();
                float underlineWidth = (float)this.width * this.animationTimer.getOutput();
                Render2DUtil.handleAngle2((float)this.xPosition - underlineWidth / 2.0F + (float)this.width / 2.0F, (float)(this.yPosition + this.height) - underlineHeight, underlineWidth, underlineHeight, -1);
                float textWidth = (float)HudRendererMinecraftHelper.resolveIndex(this.displayString, FontManager.customFontRenderer32, customFont);
                this.mouseDragged(mc, mouseX, mouseY);
                HudRendererMinecraftHelper.renderString4(this.displayString, (float)(this.xPosition + this.width / 2) - textWidth / 2.0F, (float)(this.yPosition + (this.height - 8) / 2 - (customFont ? 2 : 0)), Render2DUtil.transformIndex2(-1, ZeroDayClient.getIndex(), this.animationTimer.getOutput()), FontManager.customFontRenderer32, customFont);
            }
        }
    }

    public void applyFloat2(float partialTicks)
    {
        this.animationTimer.interpolate(this.hovered ? 1.0F : 0.0F, 3.0F);
        this.animationTimer2.interpolate(this.enabled ? 1.0F : 0.0F, 3.0F);
    }

    public void mouseDragged(Minecraft mc, int mouseX, int mouseY)
    {
    }

    public void mouseReleased(int mouseX, int mouseY)
    {
    }

    public boolean mousePressed(Minecraft mc, int mouseX, int mouseY)
    {
        return this.enabled && this.visible && mouseX >= this.xPosition && mouseY >= this.yPosition && mouseX < this.xPosition + this.width && mouseY < this.yPosition + this.height;
    }

    public boolean isMouseOver()
    {
        return this.hovered;
    }

    public void drawButtonForegroundLayer(int mouseX, int mouseY)
    {
    }

    public void playPressSound(SoundHandler soundHandlerIn)
    {
        soundHandlerIn.playSound(PositionedSoundRecord.create(new ResourceLocation("gui.button.press"), 1.0F));
    }

    public int getButtonWidth()
    {
        return this.width;
    }

    public void setWidth(int width)
    {
        this.width = width;
    }
}
