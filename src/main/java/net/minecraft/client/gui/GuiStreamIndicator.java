package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

public class GuiStreamIndicator
{
    private static final ResourceLocation locationStreamIndicator = new ResourceLocation("textures/gui/stream_indicator.png");
    private final Minecraft mc;
    private float streamAlpha = 1.0F;
    private int streamAlphaDelta = 1;

    public GuiStreamIndicator(Minecraft mcIn)
    {
        this.mc = mcIn;
    }

    public void render(int value, int value2)
    {
        if (this.mc.getTwitchStream().isBroadcasting())
        {
            GlStateManager.enableBlend();
            int i = this.mc.getTwitchStream().fetchInt();

            if (i > 0)
            {
                String s = "" + i;
                int j = this.mc.fontRendererObj.getStringWidth(s);
                int k = 20;
                int l = value - j - 1;
                int i1 = value2 + 20 - 1;
                int j1 = value2 + 20 + this.mc.fontRendererObj.FONT_HEIGHT - 1;
                GlStateManager.disableTexture2D();
                Tessellator tessellator = Tessellator.getInstance();
                WorldRenderer worldrenderer = tessellator.getWorldRenderer();
                GlStateManager.color(0.0F, 0.0F, 0.0F, (0.65F + 0.35000002F * this.streamAlpha) / 2.0F);
                worldrenderer.begin(7, DefaultVertexFormats.POSITION);
                worldrenderer.pos((double)l, (double)j1, 0.0D).endVertex();
                worldrenderer.pos((double)value, (double)j1, 0.0D).endVertex();
                worldrenderer.pos((double)value, (double)i1, 0.0D).endVertex();
                worldrenderer.pos((double)l, (double)i1, 0.0D).endVertex();
                tessellator.draw();
                GlStateManager.enableTexture2D();
                this.mc.fontRendererObj.drawString(s, value - j, value2 + 20, 16777215);
            }

            this.render(value, value2, this.fetchInt(), 0);
            this.render(value, value2, this.fetchInt2(), 17);
        }
    }

    private void render(int left, int top, int right, int bottom)
    {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 0.65F + 0.35000002F * this.streamAlpha);
        this.mc.getTextureManager().bindTexture(locationStreamIndicator);
        float f = 150.0F;
        float f1 = 0.0F;
        float f2 = (float)right * 0.015625F;
        float f3 = 1.0F;
        float f4 = (float)(right + 16) * 0.015625F;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldrenderer.pos((double)(left - 16 - bottom), (double)(top + 16), (double)f).tex((double)f1, (double)f4).endVertex();
        worldrenderer.pos((double)(left - bottom), (double)(top + 16), (double)f).tex((double)f3, (double)f4).endVertex();
        worldrenderer.pos((double)(left - bottom), (double)(top + 0), (double)f).tex((double)f3, (double)f2).endVertex();
        worldrenderer.pos((double)(left - 16 - bottom), (double)(top + 0), (double)f).tex((double)f1, (double)f2).endVertex();
        tessellator.draw();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private int fetchInt()
    {
        return this.mc.getTwitchStream().isPaused() ? 16 : 0;
    }

    private int fetchInt2()
    {
        return this.mc.getTwitchStream().checkState6() ? 48 : 32;
    }

    public void updateStreamAlpha()
    {
        if (this.mc.getTwitchStream().isBroadcasting())
        {
            this.streamAlpha += 0.025F * (float)this.streamAlphaDelta;

            if (this.streamAlpha < 0.0F)
            {
                this.streamAlphaDelta *= -1;
                this.streamAlpha = 0.0F;
            }
            else if (this.streamAlpha > 1.0F)
            {
                this.streamAlphaDelta *= -1;
                this.streamAlpha = 1.0F;
            }
        }
        else
        {
            this.streamAlpha = 1.0F;
            this.streamAlphaDelta = 1;
        }
    }
}
