package net.minecraft.client.gui;

import intent.zeroday.command.impl.SelfdestructCommand;
import intent.zeroday.util.render.Render2DUtil;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class GuiScreenOptionsSounds extends GuiScreen
{
    private final GuiScreen guiScreen;
    private final GameSettings game_settings_4;
    protected String optionsText = "Options";
    private String textValue;

    public GuiScreenOptionsSounds(GuiScreen guiScreen, GameSettings gameSettings4)
    {
        this.guiScreen = guiScreen;
        this.game_settings_4 = gameSettings4;
    }

    public void initGui()
    {
        int i = 0;
        this.optionsText = I18n.format("options.sounds.title", new Object[0]);
        this.textValue = I18n.format("options.off", new Object[0]);
        this.buttonList.add(new GuiScreenOptionsSounds.Button(SoundCategory.MASTER.getCategoryId(), this.width / 2 - 155 + i % 2 * 160, this.height / 6 - 12 + 24 * (i >> 1), SoundCategory.MASTER, true));
        i = i + 2;

        for (SoundCategory soundcategory : SoundCategory.values())
        {
            if (soundcategory != SoundCategory.MASTER)
            {
                this.buttonList.add(new GuiScreenOptionsSounds.Button(soundcategory.getCategoryId(), this.width / 2 - 155 + i % 2 * 160, this.height / 6 - 12 + 24 * (i >> 1), soundcategory, false));
                ++i;
            }
        }

        this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168, I18n.format("gui.done", new Object[0])));
    }

    public void actionPerformed(GuiButton button) throws IOException
    {
        if (button.enabled)
        {
            if (button.id == 200)
            {
                this.mc.gameSettings.saveOptions();
                this.mc.displayGuiScreen(this.guiScreen);
            }
        }
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, this.optionsText, this.width / 2, 15, 16777215);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    protected String getSoundVolume(SoundCategory soundCategory)
    {
        float f = this.game_settings_4.getSoundLevel(soundCategory);
        return f == 0.0F ? this.textValue : (int)(f * 100.0F) + "%";
    }

    class Button extends GuiButton
    {
        private final SoundCategory soundCategory;
        private final String soundCategoryText;
        public float floatValue = 1.0F;
        public boolean enabledFlag;

        public Button(int posX, int posY, int posZ, SoundCategory soundCategory, boolean enabled)
        {
            super(posX, posY, posZ, enabled ? 310 : 150, 20, "");
            this.soundCategory = soundCategory;
            this.soundCategoryText = I18n.format("soundCategory." + soundCategory.getCategoryName(), new Object[0]);
            this.displayString = this.soundCategoryText + ": " + GuiScreenOptionsSounds.this.getSoundVolume(soundCategory);
            this.floatValue = GuiScreenOptionsSounds.this.game_settings_4.getSoundLevel(soundCategory);
        }

        protected int getHoverState(boolean mouseOver)
        {
            return 0;
        }

        public void mouseDragged(Minecraft mc, int mouseX, int mouseY)
        {
            if (this.visible)
            {
                if (this.enabledFlag)
                {
                    this.floatValue = (float)(mouseX - (this.xPosition + 4)) / (float)(this.width - 8);
                    this.floatValue = MathHelper.clamp_float(this.floatValue, 0.0F, 1.0F);
                    mc.gameSettings.setSoundLevel(this.soundCategory, this.floatValue);
                    mc.gameSettings.saveOptions();
                    this.displayString = this.soundCategoryText + ": " + GuiScreenOptionsSounds.this.getSoundVolume(this.soundCategory);
                }

                if (SelfdestructCommand.hasShowGUISetting)
                {
                    GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                    this.drawTexturedModalRect(this.xPosition + (int)(this.floatValue * (float)(this.width - 8)), this.yPosition, 0, 66, 4, 20);
                    this.drawTexturedModalRect(this.xPosition + (int)(this.floatValue * (float)(this.width - 8)) + 4, this.yPosition, 196, 66, 4, 20);
                }
                else
                {
                    Render2DUtil.handleAngle2((float)(this.xPosition + (int)(this.floatValue * (float)(this.width - 4)) + (int)(this.floatValue * 2.0F)), (float)this.yPosition, 2.0F, 20.0F, Render2DUtil.transformIndex3(-1, this.animationTimer.getOutput() / 2.0F + 0.5F));
                }
            }
        }

        public boolean mousePressed(Minecraft mc, int mouseX, int mouseY)
        {
            if (super.mousePressed(mc, mouseX, mouseY))
            {
                this.floatValue = (float)(mouseX - (this.xPosition + 4)) / (float)(this.width - 8);
                this.floatValue = MathHelper.clamp_float(this.floatValue, 0.0F, 1.0F);
                mc.gameSettings.setSoundLevel(this.soundCategory, this.floatValue);
                mc.gameSettings.saveOptions();
                this.displayString = this.soundCategoryText + ": " + GuiScreenOptionsSounds.this.getSoundVolume(this.soundCategory);
                this.enabledFlag = true;
                return true;
            }
            else
            {
                return false;
            }
        }

        public void playPressSound(SoundHandler soundHandlerIn)
        {
        }

        public void mouseReleased(int mouseX, int mouseY)
        {
            if (this.enabledFlag)
            {
                if (this.soundCategory == SoundCategory.MASTER)
                {
                    float f = 1.0F;
                }
                else
                {
                    GuiScreenOptionsSounds.this.game_settings_4.getSoundLevel(this.soundCategory);
                }

                GuiScreenOptionsSounds.this.mc.getSoundHandler().playSound(PositionedSoundRecord.create(new ResourceLocation("gui.button.press"), 1.0F));
            }

            this.enabledFlag = false;
        }
    }
}
