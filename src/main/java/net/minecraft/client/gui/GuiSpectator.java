package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.ISpectatorMenuRecipient;
import net.minecraft.client.gui.spectator.SpectatorMenu;
import net.minecraft.client.gui.spectator.categories.SpectatorDetails;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class GuiSpectator extends Gui implements ISpectatorMenuRecipient
{
    private static final ResourceLocation texturesguiwidgetsResourceLocation = new ResourceLocation("textures/gui/widgets.png");
    public static final ResourceLocation texturesguispectatorwidgetsResourceLocation = new ResourceLocation("textures/gui/spectator_widgets.png");
    private final Minecraft minecraft;
    private long longTimestamp;
    private SpectatorMenu spectatorMenu;

    public GuiSpectator(Minecraft mcIn)
    {
        this.minecraft = mcIn;
    }

    public void applyInt(int value)
    {
        this.longTimestamp = Minecraft.getSystemTime();

        if (this.spectatorMenu != null)
        {
            this.spectatorMenu.applyInt(value);
        }
        else
        {
            this.spectatorMenu = new SpectatorMenu(this);
        }
    }

    private float fetchFloat()
    {
        long i = this.longTimestamp - Minecraft.getSystemTime() + 5000L;
        return MathHelper.clamp_float((float)i / 2000.0F, 0.0F, 1.0F);
    }

    public void renderTooltip(ScaledResolution scaledRes, float amountF)
    {
        if (this.spectatorMenu != null)
        {
            float f = this.fetchFloat();

            if (f <= 0.0F)
            {
                this.spectatorMenu.handleAction();
            }
            else
            {
                int i = scaledRes.getScaledWidth() / 2;
                float f1 = this.zLevel;
                this.zLevel = -90.0F;
                float f2 = (float)scaledRes.getScaledHeight() - 22.0F * f;
                SpectatorDetails spectatordetails = this.spectatorMenu.fetchSpectatorDetails();
                this.processScaledResolution(scaledRes, f, i, f2, spectatordetails);
                this.zLevel = f1;
            }
        }
    }

    protected void processScaledResolution(ScaledResolution scaledRes, float amountF, int value, float amountF2, SpectatorDetails spectatorDetails)
    {
        GlStateManager.enableRescaleNormal();
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(1.0F, 1.0F, 1.0F, amountF);
        this.minecraft.getTextureManager().bindTexture(texturesguiwidgetsResourceLocation);
        this.drawTexturedModalRect((float)(value - 91), amountF2, 0, 0, 182, 22);

        if (spectatorDetails.getIntValue() >= 0)
        {
            this.drawTexturedModalRect((float)(value - 91 - 1 + spectatorDetails.getIntValue() * 20), amountF2 - 1.0F, 0, 22, 24, 22);
        }

        RenderHelper.enableGUIStandardItemLighting();

        for (int i = 0; i < 9; ++i)
        {
            this.processInt(i, scaledRes.getScaledWidth() / 2 - 90 + i * 20 + 2, amountF2 + 3.0F, amountF, spectatorDetails.computeISpectatorMenuObjectFromInt(i));
        }

        RenderHelper.disableStandardItemLighting();
        GlStateManager.disableRescaleNormal();
        GlStateManager.disableBlend();
    }

    private void processInt(int value, int value2, float amountF, float amountF2, ISpectatorMenuObject spectatorMenuObject)
    {
        this.minecraft.getTextureManager().bindTexture(texturesguispectatorwidgetsResourceLocation);

        if (spectatorMenuObject != SpectatorMenu.iSpectatorMenuObject5)
        {
            int i = (int)(amountF2 * 255.0F);
            GlStateManager.pushMatrix();
            GlStateManager.translate((float)value2, amountF, 0.0F);
            float f = spectatorMenuObject.checkState() ? 1.0F : 0.25F;
            GlStateManager.color(f, f, f, amountF2);
            spectatorMenuObject.processFloat(f, i);
            GlStateManager.popMatrix();
            String s = String.valueOf((Object)GameSettings.getKeyDisplayString(this.minecraft.gameSettings.keyBindsHotbar[value].getKeyCode()));

            if (i > 3 && spectatorMenuObject.checkState())
            {
                this.minecraft.fontRendererObj.drawStringWithShadow(s, (float)(value2 + 19 - 2 - this.minecraft.fontRendererObj.getStringWidth(s)), amountF + 6.0F + 3.0F, 16777215 + (i << 24));
            }
        }
    }

    public void renderSelectedItem(ScaledResolution scaledRes)
    {
        int i = (int)(this.fetchFloat() * 255.0F);

        if (i > 3 && this.spectatorMenu != null)
        {
            ISpectatorMenuObject ispectatormenuobject = this.spectatorMenu.fetchISpectatorMenuObject();
            String s = ispectatormenuobject != SpectatorMenu.iSpectatorMenuObject5 ? ispectatormenuobject.getSpectatorName().getFormattedText() : this.spectatorMenu.getISpectatorMenuView().fetchIChatComponent().getFormattedText();

            if (s != null)
            {
                int j = (scaledRes.getScaledWidth() - this.minecraft.fontRendererObj.getStringWidth(s)) / 2;
                int k = scaledRes.getScaledHeight() - 35;
                GlStateManager.pushMatrix();
                GlStateManager.enableBlend();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                this.minecraft.fontRendererObj.drawStringWithShadow(s, (float)j, (float)k, 16777215 + (i << 24));
                GlStateManager.disableBlend();
                GlStateManager.popMatrix();
            }
        }
    }

    public void applySpectatorMenu(SpectatorMenu spectatorMenu)
    {
        this.spectatorMenu = null;
        this.longTimestamp = 0L;
    }

    public boolean checkState()
    {
        return this.spectatorMenu != null;
    }

    public void applyInt2(int value)
    {
        int i;

        for (i = this.spectatorMenu.getIntValue() + value; i >= 0 && i <= 8 && (this.spectatorMenu.computeISpectatorMenuObjectFromInt(i) == SpectatorMenu.iSpectatorMenuObject5 || !this.spectatorMenu.computeISpectatorMenuObjectFromInt(i).checkState()); i += value)
        {
            ;
        }

        if (i >= 0 && i <= 8)
        {
            this.spectatorMenu.applyInt(i);
            this.longTimestamp = Minecraft.getSystemTime();
        }
    }

    public void handleAction()
    {
        this.longTimestamp = Minecraft.getSystemTime();

        if (this.checkState())
        {
            int i = this.spectatorMenu.getIntValue();

            if (i != -1)
            {
                this.spectatorMenu.applyInt(i);
            }
        }
        else
        {
            this.spectatorMenu = new SpectatorMenu(this);
        }
    }
}
