package net.minecraft.client.gui;

import com.google.common.base.Predicate;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.impl.SelfdestructCommand;
import intent.zeroday.event.EventBus;
import intent.zeroday.event.impl.EventGuiIngame;
import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.module.impl.player.BestSword;
import intent.zeroday.module.impl.render.CustomSky;
import intent.zeroday.module.impl.render.RearViewMirror;
import intent.zeroday.module.impl.render.StreamerMode;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.clickgui.GuiClickGui;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.ui.screen.GuiCustomWidget;
import intent.zeroday.util.EntityRendererExt;
import intent.zeroday.ui.component.GuiCustomFinishedHelper;
import intent.zeroday.ui.component.GuiCustomGuiCustom;
import intent.zeroday.ui.component.GuiCustomGuiHelper;
import intent.zeroday.ui.component.GuiCustomGuiShaders;
import intent.zeroday.ui.component.GuiCustomModeType;
import intent.zeroday.ui.component.HudRendererMinecraftUtil;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import intent.zeroday.util.render.Render2DUtil;
import java.util.Collection;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.layers.LayerCape;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.potion.Potion;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.FoodStats;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StringUtils;
import net.minecraft.world.border.WorldBorder;
import net.optifine.CustomColors;
import org.lwjgl.opengl.GL11;

public class GuiIngame extends Gui
{
    private static final ResourceLocation vignetteTexPath = new ResourceLocation("textures/misc/vignette.png");
    private static final ResourceLocation widgetsTexPath = new ResourceLocation("textures/gui/widgets.png");
    private static final ResourceLocation pumpkinBlurTexPath = new ResourceLocation("textures/misc/pumpkinblur.png");
    public final Random rand = new Random();
    private final Minecraft mc;
    private final RenderItem itemRenderer;
    private final GuiNewChat persistantChatGUI;
    private final GuiStreamIndicator streamIndicator;
    public int updateCounter;
    private String recordPlaying = "";
    private int recordPlayingUpFor;
    private boolean recordIsPlaying;
    public float prevVignetteBrightness = 1.0F;
    private int remainingHighlightTicks;
    private ItemStack highlightingItemStack;
    private final GuiOverlayDebug overlayDebug;
    private final GuiSpectator spectatorGui;
    private final GuiPlayerTabOverlay overlayPlayerList;
    private int titlesTimer;
    private String displayedTitle = "";
    private String displayedSubTitle = "";
    private int titleFadeIn;
    private int titleDisplayTime;
    private int titleFadeOut;
    public int playerHealth = 0;
    public int lastPlayerHealth = 0;
    public long lastSystemTime = 0L;
    public long healthUpdateCounter = 0L;
    public AnimationTimer animationTimer = new AnimationTimer();
    public static boolean staticFlag;
    public static boolean staticFlag2;
    public static int intValue;
    public static int intValue2;
    public static int intValue3;
    public static int intValue4;
    public static int intValue5;
    public static int intValue6;
    public static String textValue = "";

    public GuiIngame(Minecraft mcIn)
    {
        this.mc = mcIn;
        this.itemRenderer = mcIn.getRenderItem();
        this.overlayDebug = new GuiOverlayDebug(mcIn);
        this.spectatorGui = new GuiSpectator(mcIn);
        this.persistantChatGUI = new GuiNewChat(mcIn);
        this.streamIndicator = new GuiStreamIndicator(mcIn);
        this.overlayPlayerList = new GuiPlayerTabOverlay(mcIn, this);
        this.setDefaultTitlesTimes();
        EventBus.register(this);
    }

    public void applyEventMinecraft(EventMinecraft event)
    {
        new ScaledResolution(this.mc);

        if (this.mc.getRenderViewEntity() instanceof EntityPlayer)
        {
            this.animationTimer.interpolate((float)(this.mc.thePlayer.inventory.currentItem * 20), ZeroDayClient.hotbar.zeroDaySetting.getMode().equals("ZeroDay") ? 2.0F : 3.0F);
        }
    }

    public void setDefaultTitlesTimes()
    {
        this.titleFadeIn = 10;
        this.titleDisplayTime = 70;
        this.titleFadeOut = 20;
    }

    public void renderGameOverlay(float partialTicks)
    {
        ScaledResolution scaledresolution = new ScaledResolution(this.mc);
        int scaledWidth = scaledresolution.getScaledWidth();
        int scaledHeight = scaledresolution.getScaledHeight();
        this.mc.entityRenderer.setupOverlayRendering();
        GlStateManager.enableBlend();

        if (GuiCustomWidget.guiCustomAnimationTimer3 != null
            && LayerCape.framebuffer != null
            && this.mc.gameSettings.thirdPersonView != 0
            && StreamerMode.activeState
            && ZeroDayClient.computeObjectFromClass(StreamerMode.class).hideHentaiSetting.isActive())
        {
            GlStateManager.disableAlpha();
            GlStateManager.enableBlend();
            ScaledResolution censorRes = new ScaledResolution(this.mc);
            HudRendererMinecraftUtil.renderFlag2(false);
            GL11.glEnable(3008);
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            LayerCape.framebuffer.framebufferRenderExtAlpha(censorRes.getScaledWidth() * censorRes.getScaleFactor(), censorRes.getScaledHeight() * censorRes.getScaleFactor(), true);
            this.mc.entityRenderer.setupOverlayRendering();
            GL11.glDisable(3042);
            HudRendererMinecraftUtil.renderFlag4(true);
            EntityRendererExt.renderAngle2(
                0.0F,
                0.0F,
                (float)censorRes.getScaledWidth(),
                (float)censorRes.getScaledHeight(),
                500.0F / this.mc.entityRenderer.getFOVModifier(this.mc.timer.renderPartialTicks, true),
                1.0F,
                0.0F
            );
            HudRendererMinecraftUtil.renderOverlay2();
            GL11.glEnable(3042);
            GL11.glDisable(3008);
        }

        if (GuiCustomGuiCustom.guiCustomGuiCustom.expanded2 && GuiCustomGuiCustom.guiCustomGuiCustom.framebuffer != null)
        {
            GlStateManager.disableAlpha();
            GlStateManager.enableBlend();
            ScaledResolution skyRes = new ScaledResolution(this.mc);
            Framebuffer skyFramebuffer = GuiCustomGuiCustom.guiCustomGuiCustom.framebuffer;
            HudRendererMinecraftUtil.renderFlag2(false);
            GL11.glEnable(3008);
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            GL11.glBindTexture(3553, skyFramebuffer.framebufferTexture);
            float resW = (float)skyRes.getScaledWidth();
            float resH = (float)skyRes.getScaledHeight();
            float texU = (float)skyFramebuffer.framebufferWidth / (float)skyFramebuffer.framebufferTextureWidth;
            float texV = (float)skyFramebuffer.framebufferHeight / (float)skyFramebuffer.framebufferTextureHeight;
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldrenderer = tessellator.getWorldRenderer();
            worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
            worldrenderer.pos(0.0D, (double)resH, 0.0D).tex(0.0D, 0.0D).color(0, 0, 0, 255).endVertex();
            worldrenderer.pos((double)resW, (double)resH, 0.0D).tex((double)texU, 0.0D).color(0, 0, 0, 255).endVertex();
            worldrenderer.pos((double)resW, 0.0D, 0.0D).tex((double)texU, (double)texV).color(0, 0, 0, 255).endVertex();
            worldrenderer.pos(0.0D, 0.0D, 0.0D).tex(0.0D, (double)texV).color(0, 0, 0, 255).endVertex();
            tessellator.draw();
            this.mc.entityRenderer.setupOverlayRendering();
            GL11.glDisable(3042);
            HudRendererMinecraftUtil.renderFlag4(false);
            GL11.glEnable(3042);
            int skyScale = GuiCustomGuiCustom.guiCustomGuiCustom.getIndex();
            float skyWidth = GuiCustomGuiCustom.guiCustomGuiCustom.guiCustomModeType == GuiCustomModeType.WEBSITE
                ? (float)(skyRes.getScaledWidth() * skyScale)
                : (float)GuiCustomGuiCustom.guiCustomGuiCustom.offsetPx;
            float skyHeight = GuiCustomGuiCustom.guiCustomGuiCustom.guiCustomModeType == GuiCustomModeType.WEBSITE
                ? (float)(skyRes.getScaledHeight() * skyScale)
                : (float)GuiCustomGuiCustom.guiCustomGuiCustom.offsetPx2;
            GuiCustomGuiShaders customShaders = GuiCustomGuiCustom.guiCustomGuiCustom.guiCustomGuiShaders;

            if (customShaders == null)
            {
                customShaders = GuiCustomGuiCustom.guiCustomGuiCustom.guiCustomGuiShaders = new GuiCustomGuiShaders("");
                customShaders.handleIndex(skyRes.getScaledWidth() * skyScale, skyRes.getScaledHeight() * skyScale);
            }

            boolean renderBrowserSky = false;

            if (customShaders != null && customShaders.guiClientApiHelper != null)
            {
                switch (GuiCustomGuiCustom.guiCustomGuiCustom.guiCustomModeType)
                {
                    case IMAGE:
                        renderBrowserSky = false;
                        GuiCustomFinishedHelper finishedHelper = GuiCustomGuiHelper.resolveGuiCustomFinishedHelper(GuiCustomGuiCustom.guiCustomGuiCustom.guiCustomAnimationTimer.getUrl2());
                        this.mc.getTextureManager().bindTexture(finishedHelper.resourceLocation);
                        break;

                    case VIDEO:
                        renderBrowserSky = true;
                        customShaders.writeString(GuiCustomGuiCustom.guiCustomGuiCustom.labelText, true, GuiCustomGuiCustom.guiCustomGuiCustom.expanded, "#333");
                        break;

                    case GIF:
                        renderBrowserSky = true;
                        customShaders.writeString2(GuiCustomGuiCustom.guiCustomGuiCustom.labelText, "#333");
                        break;

                    case WEBSITE:
                        renderBrowserSky = true;
                        customShaders.writeString3(GuiCustomGuiCustom.guiCustomGuiCustom.labelText);
                        break;

                    default:
                        break;
                }

                if (renderBrowserSky)
                {
                    customShaders.handleIndex(skyRes.getScaledWidth() * skyScale, skyRes.getScaledHeight() * skyScale);
                    GlStateManager.blendFunc(770, 771);
                    customShaders.renderOverlay();
                }

                float skyAspect = skyWidth / skyHeight;
                float invSkyAspect = skyHeight / skyWidth;
                float displayAspect = (float)Minecraft.getMinecraft().displayWidth / (float)Minecraft.getMinecraft().displayHeight;
                float aspectRatioScale = skyAspect / displayAspect;
                boolean widerThanDisplay = aspectRatioScale > 1.0F;

                if (!widerThanDisplay)
                {
                    aspectRatioScale = displayAspect / skyAspect;
                }

                CustomSky customSky = ZeroDayClient.computeObjectFromClass(CustomSky.class);
                float pitchFactor = (this.mc.thePlayer.rotationPitch + 90.0F) / 180.0F;
                float yawFactor = (this.mc.thePlayer.rotationYaw + 90.0F) / 180.0F;
                float widthDiff = (float)skyRes.getScaledWidth() - (float)skyRes.getScaledHeight() * skyAspect;
                float heightDiff = (float)skyRes.getScaledHeight() - (float)skyRes.getScaledWidth() * invSkyAspect;
                float verticalJustify = customSky.manualSetting.is("Rotation")
                    ? (customSky.invertJustifySetting.isActive() ? 1.0F - pitchFactor : pitchFactor)
                    : (float)(ZeroDayClient.computeObjectFromClass(CustomSky.class).verticalJustifySetting.getValue() / 100.0D);
                float horizontalJustify = customSky.manualSetting.is("Rotation")
                    ? (customSky.invertJustifySetting.isActive() ? 1.0F - yawFactor : yawFactor)
                    : (float)(ZeroDayClient.computeObjectFromClass(CustomSky.class).horizontalJustifySetting.getValue() / 100.0D);
                float offsetV = ((float)skyRes.getScaledHeight() * aspectRatioScale - (float)skyRes.getScaledHeight()) * (!widerThanDisplay ? verticalJustify : 0.5F);
                float offsetU = ((float)skyRes.getScaledWidth() * aspectRatioScale - (float)skyRes.getScaledWidth()) * (widerThanDisplay ? horizontalJustify : 0.5F);
                GlStateManager.color(1.0F, 1.0F, 1.0F, GuiCustomGuiCustom.guiCustomGuiCustom.getAngle());

                if (GuiCustomGuiCustom.guiCustomGuiCustom.guiCustomModeType == GuiCustomModeType.IMAGE)
                {
                    if (widerThanDisplay)
                    {
                        Gui.processDouble10(0.0D, 0.0D, (double)(-widthDiff * horizontalJustify), 0.0D, (double)((float)skyRes.getScaledHeight() * skyAspect), (double)skyRes.getScaledHeight(), (double)((float)skyRes.getScaledHeight() * skyAspect), (double)skyRes.getScaledHeight());
                    }
                    else
                    {
                        Gui.processDouble10(0.0D, 0.0D, 0.0D, (double)(-heightDiff * verticalJustify), (double)skyRes.getScaledWidth(), (double)((float)skyRes.getScaledWidth() * invSkyAspect), (double)skyRes.getScaledWidth(), (double)((float)skyRes.getScaledWidth() * invSkyAspect));
                    }
                }
                else
                {
                    Gui.processDouble10(0.0D, 0.0D, (double)offsetU, (double)offsetV, (double)skyRes.getScaledWidth(), (double)skyRes.getScaledHeight(), (double)((float)skyRes.getScaledWidth() * aspectRatioScale), (double)((float)skyRes.getScaledHeight() * aspectRatioScale));
                }
            }

            HudRendererMinecraftUtil.renderOverlay2();
            GL11.glEnable(3042);
            GL11.glDisable(3008);
        }

        if (Config.isVignetteEnabled())
        {
            this.renderVignette(this.mc.thePlayer.getBrightness(partialTicks), scaledresolution);
        }
        else
        {
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        }

        GlStateManager.disableDepth();
        ItemStack helmetStack = this.mc.thePlayer.inventory.armorItemInSlot(3);

        if (this.mc.gameSettings.thirdPersonView == 0 && helmetStack != null && helmetStack.getItem() == Item.getItemFromBlock(Blocks.pumpkin))
        {
            this.renderPumpkinOverlay(scaledresolution);
        }

        if (!this.mc.thePlayer.isPotionActive(Potion.confusion))
        {
            float portalTime = this.mc.thePlayer.prevTimeInPortal + (this.mc.thePlayer.timeInPortal - this.mc.thePlayer.prevTimeInPortal) * partialTicks;

            if (portalTime > 0.0F)
            {
                this.renderPortal(portalTime, scaledresolution);
            }
        }

        if (this.mc.playerController.isSpectator())
        {
            this.spectatorGui.renderTooltip(scaledresolution, partialTicks);
        }
        else
        {
            this.renderTooltip(scaledresolution, partialTicks);
        }

        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(icons);
        GlStateManager.enableBlend();

        if (this.showCrosshair())
        {
            GlStateManager.tryBlendFuncSeparate(775, 769, 1, 0);
            GlStateManager.enableAlpha();
            this.drawTexturedModalRect(scaledWidth / 2 - 7, scaledHeight / 2 - 7, 0, 0, 16, 16);
        }

        GlStateManager.enableAlpha();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        this.mc.mcProfiler.startSection("bossHealth");
        this.renderBossHealth();
        this.mc.mcProfiler.endSection();

        if (ZeroDayClient.hotbar.zeroDaySetting.is("ZeroDay") && !SelfdestructCommand.hasShowGUISetting)
        {
            GlStateManager.translate(0.0F, 18.0F, 0.0F);
        }

        if (this.mc.playerController.shouldDrawHUD())
        {
            this.renderPlayerStats(scaledresolution);
        }

        GlStateManager.disableBlend();

        if (this.mc.thePlayer.getSleepTimer() > 0)
        {
            this.mc.mcProfiler.startSection("sleep");
            GlStateManager.disableDepth();
            GlStateManager.disableAlpha();
            int sleepTicks = this.mc.thePlayer.getSleepTimer();
            float sleepFade = (float)sleepTicks / 100.0F;

            if (sleepFade > 1.0F)
            {
                sleepFade = 1.0F - (float)(sleepTicks - 100) / 10.0F;
            }

            int sleepColor = (int)(220.0F * sleepFade) << 24 | 1052704;
            processInt14(0, 0, scaledWidth, scaledHeight, sleepColor);
            GlStateManager.enableAlpha();
            GlStateManager.enableDepth();
            this.mc.mcProfiler.endSection();
        }

        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        int barLeft = scaledWidth / 2 - 91;

        if (this.mc.thePlayer.isRidingHorse())
        {
            this.renderHorseJumpBar(scaledresolution, barLeft);
        }
        else if (this.mc.playerController.gameIsSurvivalOrAdventure())
        {
            this.renderExpBar(scaledresolution, barLeft);
        }

        if (this.mc.gameSettings.heldItemTooltips && !this.mc.playerController.isSpectator())
        {
            this.renderSelectedItem(scaledresolution);
        }
        else if (this.mc.thePlayer.isSpectator())
        {
            this.spectatorGui.renderSelectedItem(scaledresolution);
        }

        if (ZeroDayClient.hotbar.zeroDaySetting.is("ZeroDay") && !SelfdestructCommand.hasShowGUISetting)
        {
            GlStateManager.translate(0.0F, -18.0F, 0.0F);
        }

        if (this.mc.isDemo())
        {
            this.renderDemo(scaledresolution);
        }

        if (this.mc.gameSettings.showDebugInfo)
        {
            this.overlayDebug.renderDebugInfo(scaledresolution);
        }

        if (this.recordPlayingUpFor > 0)
        {
            this.mc.mcProfiler.startSection("overlayMessage");
            float recordTicks = (float)this.recordPlayingUpFor - partialTicks;
            int recordAlpha = (int)(recordTicks * 255.0F / 20.0F);

            if (recordAlpha > 255)
            {
                recordAlpha = 255;
            }

            if (recordAlpha > 8)
            {
                GlStateManager.pushMatrix();
                GlStateManager.translate((float)(scaledWidth / 2), (float)(scaledHeight - 68), 0.0F);
                GlStateManager.enableBlend();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                int recordColor = 16777215;

                if (this.recordIsPlaying)
                {
                    recordColor = MathHelper.hsvToRGB(recordTicks / 50.0F, 0.7F, 0.6F) & 16777215;
                }

                this.getFontRenderer().drawString(this.recordPlaying, -this.getFontRenderer().getStringWidth(this.recordPlaying) / 2, -4, recordColor + (recordAlpha << 24 & -16777216));
                GlStateManager.disableBlend();
                GlStateManager.popMatrix();
            }

            this.mc.mcProfiler.endSection();
        }

        if (this.titlesTimer > 0)
        {
            this.mc.mcProfiler.startSection("titleAndSubtitle");
            float titleTicks = (float)this.titlesTimer - partialTicks;
            int titleAlpha = 255;

            if (this.titlesTimer > this.titleFadeOut + this.titleDisplayTime)
            {
                float fadeInElapsed = (float)(this.titleFadeIn + this.titleDisplayTime + this.titleFadeOut) - titleTicks;
                titleAlpha = (int)(fadeInElapsed * 255.0F / (float)this.titleFadeIn);
            }

            if (this.titlesTimer <= this.titleFadeOut)
            {
                titleAlpha = (int)(titleTicks * 255.0F / (float)this.titleFadeOut);
            }

            titleAlpha = MathHelper.clamp_int(titleAlpha, 0, 255);

            if (titleAlpha > 8)
            {
                GlStateManager.pushMatrix();
                GlStateManager.translate((float)(scaledWidth / 2), (float)(scaledHeight / 2), 0.0F);
                GlStateManager.enableBlend();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                GlStateManager.pushMatrix();
                GlStateManager.scale(4.0F, 4.0F, 4.0F);
                int alphaMask = titleAlpha << 24 & -16777216;
                this.getFontRenderer().drawString(this.displayedTitle, (float)(-this.getFontRenderer().getStringWidth(this.displayedTitle) / 2), -10.0F, 16777215 | alphaMask, true);
                GlStateManager.popMatrix();
                GlStateManager.pushMatrix();
                GlStateManager.scale(2.0F, 2.0F, 2.0F);
                this.getFontRenderer().drawString(this.displayedSubTitle, (float)(-this.getFontRenderer().getStringWidth(this.displayedSubTitle) / 2), 5.0F, 16777215 | alphaMask, true);
                GlStateManager.popMatrix();
                GlStateManager.disableBlend();
                GlStateManager.popMatrix();
            }

            this.mc.mcProfiler.endSection();
        }

        Scoreboard scoreboard = this.mc.theWorld.getScoreboard();
        ScoreObjective teamObjective = null;
        ScorePlayerTeam scoreplayerteam = scoreboard.getPlayersTeam(this.mc.thePlayer.getName());

        if (scoreplayerteam != null)
        {
            int colorIndex = scoreplayerteam.getChatFormat().getColorIndex();

            if (colorIndex >= 0)
            {
                teamObjective = scoreboard.getObjectiveInDisplaySlot(3 + colorIndex);
            }
        }

        ScoreObjective sidebarObjective = teamObjective != null ? teamObjective : scoreboard.getObjectiveInDisplaySlot(1);

        if (sidebarObjective != null)
        {
            this.renderScoreboard(sidebarObjective, scaledresolution);
        }

        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.disableAlpha();
        GlStateManager.pushMatrix();
        GlStateManager.translate(0.0F, (float)(scaledHeight - 48), 0.0F);
        this.mc.mcProfiler.startSection("chat");
        this.persistantChatGUI.drawChat(this.updateCounter);
        this.mc.mcProfiler.endSection();
        GlStateManager.popMatrix();
        sidebarObjective = scoreboard.getObjectiveInDisplaySlot(0);

        if (this.mc.gameSettings.keyBindPlayerList.isKeyDown() && (!this.mc.isIntegratedServerRunning() || this.mc.thePlayer.sendQueue.getPlayerInfoMap().size() > 1 || sidebarObjective != null))
        {
            this.overlayPlayerList.updatePlayerList(true);
            this.overlayPlayerList.renderPlayerlist(scaledWidth, scoreboard, sidebarObjective);
        }
        else
        {
            this.overlayPlayerList.updatePlayerList(false);
        }

        if (RearViewMirror.activeState)
        {
            new EventGuiIngame().fire();
        }

        if (!SelfdestructCommand.hasKeyBind)
        {
            ZeroDayClient.getHudRenderer().renderOverlay();

            if (RearViewMirror.activeState && this.mc.theWorld != null && this.mc.currentScreen == null && this.mc.gameSettings.thirdPersonView == 0 && this.mc.thePlayer != null)
            {
                new EventGuiIngame().fire();
                ZeroDayClient.getHudRenderer().renderOverlay();
            }
        }

        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.disableLighting();
        GlStateManager.enableAlpha();
    }

    protected void renderTooltip(ScaledResolution sr, float partialTicks)
    {
        if (this.mc.getRenderViewEntity() instanceof EntityPlayer)
        {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.mc.getTextureManager().bindTexture(widgetsTexPath);
            EntityPlayer entityplayer = (EntityPlayer)this.mc.getRenderViewEntity();
            int halfWidth = sr.getScaledWidth() / 2;
            float savedZLevel = this.zLevel;
            this.zLevel = -90.0F;
            intent.zeroday.module.impl.render.Gui guiModule = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class);

            if (!ZeroDayClient.hotbar.zeroDaySetting.getMode().equals("ZeroDay"))
            {
                if (ZeroDayClient.hotbar.zeroDaySetting.getMode().equals("German"))
                {
                    if (this.mc.gameSettings.thirdPersonView != 0)
                    {
                        RenderHelper.disableStandardItemLighting();
                    }

                    if (guiModule.hudBlurSetting.isEnabled() && !Config.isFastRender() && !(this.mc.currentScreen instanceof GuiClickGui))
                    {
                        EntityRendererExt.renderIndex2(0, sr.getScaledHeight() - 22, sr.getScaledWidth(), sr.getScaledHeight(), 10.0F, 0.0F, 1.0F);
                        GlStateManager.enableDepth();
                    }

                    processInt14(0, sr.getScaledHeight() - 22, sr.getScaledWidth(), sr.getScaledHeight(), -1879048192);
                    processDouble9(
                        (double)((float)(halfWidth - 91 + 22) + this.animationTimer.getOutput()),
                        (double)(sr.getScaledHeight() - 22),
                        (double)((float)(halfWidth - 91) + this.animationTimer.getOutput()),
                        (double)sr.getScaledHeight(),
                        -1426063361
                    );
                }
                else
                {
                    this.drawTexturedModalRect(halfWidth - 91, sr.getScaledHeight() - 22, 0, 0, 182, 22);
                    this.drawTexturedModalRect(halfWidth - 91 - 1 + entityplayer.inventory.currentItem * 20, sr.getScaledHeight() - 22 - 1, 0, 22, 24, 22);
                }
            }

            this.zLevel = savedZLevel;
            GlStateManager.enableRescaleNormal();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            RenderHelper.enableGUIStandardItemLighting();

            if (!ZeroDayClient.hotbar.zeroDaySetting.getMode().equals("ZeroDay"))
            {
                for (int slotIndex = 0; slotIndex < 9; ++slotIndex)
                {
                    int slotX = sr.getScaledWidth() / 2 - 90 + slotIndex * 20 + 2;
                    int slotY = sr.getScaledHeight() - 16 - 3;
                    this.renderHotbarItem(slotIndex, slotX, slotY, partialTicks, entityplayer);
                }
            }
            else
            {
                float verticalOffset = this.mc.playerController.gameIsSurvivalOrAdventure()
                    ? (float)(28 + (entityplayer.getTotalArmorValue() > 0 ? 8 : 0) + (entityplayer.getHealth() > 20.0F ? 8 : 0) + (entityplayer.getAbsorptionAmount() > 0.0F ? 8 : 0))
                    : 12.0F;

                for (int slotIndex = 0; slotIndex < 9; ++slotIndex)
                {
                    float focusFactor = 1.0F - Math.abs((float)slotIndex - this.animationTimer.getOutput() / 20.0F) / 8.0F;
                    float slotX = (float)(sr.getScaledWidth() / 2 - 135 + slotIndex * 30 + 7);
                    int baseSlotY = sr.getScaledHeight() - 16 - 3 - (int)verticalOffset;
                    ItemStack slotStack = entityplayer.inventory.mainInventory[slotIndex];
                    GlStateManager.pushMatrix();
                    Render2DUtil.renderAngle4(slotX + 8.0F, (float)(baseSlotY + 8), focusFactor * focusFactor * focusFactor + 1.0F);
                    float liftedY = (float)baseSlotY - focusFactor * focusFactor * focusFactor * 5.0F;
                    GlStateManager.disableAlpha();
                    GlStateManager.enableBlend();

                    if (slotStack != null && slotStack.getItem() != null)
                    {
                        Render2DUtil.renderString2("ui/hotbar_shadow.png", slotX - 11.0F, liftedY - 11.0F, 40.0F, 40.0F, 0.4F, true);
                        Render2DUtil.renderString2("ui/hotbar_shadow.png", slotX - 11.0F, liftedY - 11.0F, 40.0F, 40.0F, 0.4F + focusFactor * 0.6F, true);
                    }

                    this.processInt(slotIndex, slotX, liftedY, partialTicks, entityplayer);
                    GlStateManager.popMatrix();

                    if (slotStack == null || slotStack.getItem() == null)
                    {
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        RenderHelper.disableStandardItemLighting();
                        FontManager.customFontRenderer24.resolveAngle6(
                            String.valueOf(slotIndex + 1),
                            slotX + 8.0F,
                            (float)Math.round((liftedY - 1.0F) * 2.0F) / 2.0F,
                            Render2DUtil.transformIndex3(-1, focusFactor / 2.0F + 0.5F)
                        );
                        RenderHelper.enableGUIStandardItemLighting();
                    }

                    if (slotStack != null && slotStack.stackSize > 1)
                    {
                        float countX = slotX + 4.0F - (float)FontManager.customFontRenderer24.resolveIndex4(String.valueOf(slotStack.stackSize)) / 2.0F + 4.0F;
                        float countY = (float)(baseSlotY + 15) - focusFactor * focusFactor * focusFactor * 5.0F - 10.0F;
                        GlStateManager.pushMatrix();
                        Render2DUtil.renderAngle4(
                            countX + (float)FontManager.customFontRenderer24.resolveIndex4(String.valueOf(slotStack.stackSize)) / 2.0F,
                            countY + (float)FontManager.customFontRenderer24.getHeight() / 2.0F,
                            Math.max(0.6F, focusFactor)
                        );
                        GlStateManager.disableDepth();
                        GlStateManager.disableLighting();
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        FontManager.customFontRenderer24.resolveIndex6(String.valueOf(slotStack.stackSize), countX, countY, -1);
                        GlStateManager.enableDepth();
                        GlStateManager.enableLighting();
                        GlStateManager.popMatrix();
                    }
                }

                if (this.highlightingItemStack != null && this.remainingHighlightTicks > 0 && this.highlightingItemStack.getItem() != null)
                {
                    Item highlightedItem = this.highlightingItemStack.getItem();
                    String itemTitle = this.highlightingItemStack.getDisplayName();

                    if (this.highlightingItemStack.hasDisplayName())
                    {
                        itemTitle = EnumChatFormatting.ITALIC + itemTitle;
                    }

                    String itemSubtitle = highlightedItem.getCreativeTab() != null
                        ? I18n.format(highlightedItem.getCreativeTab().getTranslatedTabLabel(), new Object[0])
                        : "";

                    if (highlightedItem instanceof ItemSword)
                    {
                        float attackDamage = BestSword.resolveAngle(this.highlightingItemStack) + ((ItemSword)highlightedItem).getDamageVsEntity() + 4.0F;
                        itemSubtitle = "+" + attackDamage + " Attack Damage";

                        if (this.highlightingItemStack.isItemEnchanted())
                        {
                            itemSubtitle = EnumChatFormatting.AQUA + itemSubtitle;
                        }
                    }

                    if (highlightedItem == Items.spawn_egg)
                    {
                        Class<? extends Entity> spawnedClass = EntityList.getClassFromID(this.highlightingItemStack.getMetadata());
                        itemSubtitle = spawnedClass != null && EntityMob.class.isAssignableFrom(spawnedClass)
                            ? "Monster"
                            : (spawnedClass != null && EntityTameable.class.isAssignableFrom(spawnedClass)
                                ? "Pet"
                                : (spawnedClass != null && EntityAnimal.class.isAssignableFrom(spawnedClass) ? "Animal" : ""));
                    }

                    int highlightColor = Render2DUtil.transformIndex3(-1, this.remainingHighlightTicks > 10 ? 1.0F : (float)this.remainingHighlightTicks / 10.0F);
                    RenderHelper.disableStandardItemLighting();
                    FontManager.customFontRenderer24.resolveIndex9(
                        itemTitle,
                        (float)sr.getScaledWidth() / 2.0F - 145.0F + (float)Math.round(this.animationTimer.getOutput() * 1.5F * 2.0F) / 2.0F + 7.0F,
                        (float)(sr.getScaledHeight() - 64) - verticalOffset,
                        highlightColor
                    );
                    FontManager.customFontRenderer36.resolveIndex9(
                        itemSubtitle,
                        (float)sr.getScaledWidth() / 2.0F - 145.0F + (float)Math.round(this.animationTimer.getOutput() * 1.5F * 2.0F) / 2.0F + 7.0F,
                        (float)(sr.getScaledHeight() - 50) - verticalOffset,
                        highlightColor
                    );
                    RenderHelper.enableGUIStandardItemLighting();
                }
            }

            RenderHelper.disableStandardItemLighting();
            GlStateManager.disableRescaleNormal();
            GlStateManager.disableBlend();
        }
    }

    public void renderHorseJumpBar(ScaledResolution scaledRes, int x)
    {
        this.mc.mcProfiler.startSection("jumpBar");
        this.mc.getTextureManager().bindTexture(Gui.icons);
        float jumpPower = this.mc.thePlayer.getHorseJumpPower();
        int barWidth = 182;
        int filledWidth = (int)(jumpPower * (float)(barWidth + 1));
        int barY = scaledRes.getScaledHeight() - 32 + 3;
        this.drawTexturedModalRect(x, barY, 0, 84, barWidth, 5);

        if (filledWidth > 0)
        {
            this.drawTexturedModalRect(x, barY, 0, 89, filledWidth, 5);
        }

        this.mc.mcProfiler.endSection();
    }

    public void renderExpBar(ScaledResolution scaledRes, int x)
    {
        this.mc.mcProfiler.startSection("expBar");
        this.mc.getTextureManager().bindTexture(Gui.icons);
        int cap = this.mc.thePlayer.xpBarCap();

        if (cap > 0)
        {
            int barWidth = 182;
            int filledWidth = (int)(this.mc.thePlayer.experience * (float)(barWidth + 1));
            int barY = scaledRes.getScaledHeight() - 32 + 3;
            this.drawTexturedModalRect(x, barY, 0, 64, barWidth, 5);

            if (filledWidth > 0)
            {
                this.drawTexturedModalRect(x, barY, 0, 69, filledWidth, 5);
            }
        }

        this.mc.mcProfiler.endSection();

        if (this.mc.thePlayer.experienceLevel > 0)
        {
            this.mc.mcProfiler.startSection("expLevel");
            int textColor = 8453920;

            if (Config.isCustomColors())
            {
                textColor = CustomColors.getExpBarTextColor(textColor);
            }

            String levelText = "" + this.mc.thePlayer.experienceLevel;
            int textX = (scaledRes.getScaledWidth() - this.getFontRenderer().getStringWidth(levelText)) / 2;
            int textY = scaledRes.getScaledHeight() - 31 - 4;
            this.getFontRenderer().drawString(levelText, textX + 1, textY, 0);
            this.getFontRenderer().drawString(levelText, textX - 1, textY, 0);
            this.getFontRenderer().drawString(levelText, textX, textY + 1, 0);
            this.getFontRenderer().drawString(levelText, textX, textY - 1, 0);
            this.getFontRenderer().drawString(levelText, textX, textY, textColor);
            this.mc.mcProfiler.endSection();
        }
    }

    public void renderSelectedItem(ScaledResolution scaledRes)
    {
        this.mc.mcProfiler.startSection("selectedItemName");

        if (!ZeroDayClient.hotbar.zeroDaySetting.is("ZeroDay"))
        {
            if (this.remainingHighlightTicks > 0 && this.highlightingItemStack != null)
            {
                String displayName = this.highlightingItemStack.getDisplayName();

                if (this.highlightingItemStack.hasDisplayName())
                {
                    displayName = EnumChatFormatting.ITALIC + displayName;
                }

                int textX = (scaledRes.getScaledWidth() - this.getFontRenderer().getStringWidth(displayName)) / 2;
                int textY = scaledRes.getScaledHeight() - 59;

                if (!this.mc.playerController.shouldDrawHUD())
                {
                    textY += 14;
                }

                int alpha = (int)((float)this.remainingHighlightTicks * 256.0F / 10.0F);

                if (alpha > 255)
                {
                    alpha = 255;
                }

                if (alpha > 0)
                {
                    GlStateManager.pushMatrix();
                    GlStateManager.enableBlend();
                    GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                    this.getFontRenderer().drawStringWithShadow(displayName, (float)textX, (float)textY, 16777215 + (alpha << 24));
                    GlStateManager.disableBlend();
                    GlStateManager.popMatrix();
                }
            }
        }

        this.mc.mcProfiler.endSection();
    }

    public void renderDemo(ScaledResolution scaledRes)
    {
        this.mc.mcProfiler.startSection("demo");
        String demoMessage;

        if (this.mc.theWorld.getTotalWorldTime() >= 120500L)
        {
            demoMessage = I18n.format("demo.demoExpired", new Object[0]);
        }
        else
        {
            demoMessage = I18n.format("demo.remainingTime", new Object[] {StringUtils.ticksToElapsedTime((int)(120500L - this.mc.theWorld.getTotalWorldTime()))});
        }

        int messageWidth = this.getFontRenderer().getStringWidth(demoMessage);
        this.getFontRenderer().drawStringWithShadow(demoMessage, (float)(scaledRes.getScaledWidth() - messageWidth - 10), 5.0F, 16777215);
        this.mc.mcProfiler.endSection();
    }

    protected boolean showCrosshair()
    {
        if (this.mc.gameSettings.showDebugInfo && !this.mc.thePlayer.hasReducedDebug() && !this.mc.gameSettings.reducedDebugInfo)
        {
            return false;
        }
        else if (this.mc.playerController.isSpectator())
        {
            if (this.mc.pointedEntity != null)
            {
                return true;
            }
            else
            {
                if (this.mc.objectMouseOver != null && this.mc.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK)
                {
                    BlockPos blockpos = this.mc.objectMouseOver.getBlockPos();

                    if (this.mc.theWorld.getTileEntity(blockpos) instanceof IInventory)
                    {
                        return true;
                    }
                }

                return false;
            }
        }
        else
        {
            return true;
        }
    }

    public void renderStreamIndicator(ScaledResolution scaledRes)
    {
        this.streamIndicator.render(scaledRes.getScaledWidth() - 10, 10);
    }

    private void renderScoreboard(ScoreObjective objective, ScaledResolution scaledRes)
    {
        Scoreboard scoreboard = objective.getScoreboard();
        Collection<Score> sortedScores = scoreboard.getSortedScores(objective);
        List<Score> filteredScores = Lists.newArrayList(Iterables.filter(sortedScores, new Predicate<Score>()
        {
            public boolean apply(Score scoreEntry)
            {
                return scoreEntry.getPlayerName() != null && !scoreEntry.getPlayerName().startsWith("#");
            }
        }));

        if (filteredScores.size() > 15)
        {
            sortedScores = Lists.newArrayList(Iterables.skip(filteredScores, sortedScores.size() - 15));
        }
        else
        {
            sortedScores = filteredScores;
        }

        int maxEntryWidth = this.getFontRenderer().getStringWidth(objective.getDisplayName());

        for (Score score : sortedScores)
        {
            ScorePlayerTeam team = scoreboard.getPlayersTeam(score.getPlayerName());
            String formattedLine = ScorePlayerTeam.formatPlayerName(team, score.getPlayerName()) + ": " + EnumChatFormatting.RED + score.getScorePoints();
            maxEntryWidth = Math.max(maxEntryWidth, this.getFontRenderer().getStringWidth(formattedLine));
        }

        int totalHeight = sortedScores.size() * this.getFontRenderer().FONT_HEIGHT;
        int bottomY = scaledRes.getScaledHeight() / 2 + totalHeight / 3 + intValue;
        int rightMargin = 3;
        int leftX = scaledRes.getScaledWidth() - maxEntryWidth - rightMargin;
        int rowIndex = 0;
        boolean startingSoon = false;

        for (Score scoreEntry : sortedScores)
        {
            ++rowIndex;
            ScorePlayerTeam entryTeam = scoreboard.getPlayersTeam(scoreEntry.getPlayerName());
            String playerText = ScorePlayerTeam.formatPlayerName(entryTeam, scoreEntry.getPlayerName());
            String pointsText = EnumChatFormatting.RED + "" + scoreEntry.getScorePoints();
            int rowY = bottomY - rowIndex * this.getFontRenderer().FONT_HEIGHT;
            int rightX = scaledRes.getScaledWidth() - rightMargin + 2;
            processInt14(leftX - 2, rowY, rightX, rowY + this.getFontRenderer().FONT_HEIGHT, 1342177280);

            if (playerText.contains("Starting in"))
            {
                startingSoon = true;
            }

            this.getFontRenderer().drawString(playerText, leftX, rowY, 553648127);

            if (SelfdestructCommand.hasKeyBind || !KillAuraCubecraftUtil.isActive5())
            {
                this.getFontRenderer().drawString(pointsText, rightX - this.getFontRenderer().getStringWidth(pointsText), rowY, 553648127);
            }

            if (rowIndex == sortedScores.size())
            {
                String headerText = objective.getDisplayName();
                processInt14(leftX - 2, rowY - this.getFontRenderer().FONT_HEIGHT - 1, rightX, rowY - 1, 1610612736);
                processInt14(leftX - 2, rowY - 1, rightX, rowY, 1342177280);
                textValue = headerText;
                this.getFontRenderer().drawString(headerText, leftX + maxEntryWidth / 2 - this.getFontRenderer().getStringWidth(headerText) / 2, rowY - this.getFontRenderer().FONT_HEIGHT, 553648127);
            }
        }

        staticFlag = !startingSoon;

        if (this.mc.currentScreen instanceof GuiChat && !SelfdestructCommand.hasKeyBind)
        {
            intValue2 = leftX;
            intValue3 = totalHeight;
            ScaledResolution dragRes = new ScaledResolution(this.mc);
            HudRendererMinecraftUtil.renderFlag2(false);
            Gui.processDouble9(
                (double)(intValue2 - 2),
                (double)((float)(dragRes.getScaledHeight() / 2) - (float)intValue3 / 1.5F - (float)this.mc.fontRendererObj.FONT_HEIGHT - 1.0F + (float)intValue),
                (double)dragRes.getScaledWidth(),
                (double)(dragRes.getScaledHeight() / 2 + intValue3 / 3 + intValue),
                -1862270977
            );
            HudRendererMinecraftUtil.renderFlag4(false);
            Gui.processDouble9(
                (double)(intValue2 - 4),
                (double)((float)(dragRes.getScaledHeight() / 2) - (float)intValue3 / 1.5F - (float)this.mc.fontRendererObj.FONT_HEIGHT - 3.0F + (float)intValue),
                (double)(dragRes.getScaledWidth() + 2),
                (double)(dragRes.getScaledHeight() / 2 + intValue3 / 3 + 2 + intValue),
                -1862270977
            );
            HudRendererMinecraftUtil.renderOverlay2();
            Gui.processDouble9(
                (double)(intValue2 - 2),
                (double)((float)(dragRes.getScaledHeight() / 2) - (float)intValue3 / 1.5F - (float)this.mc.fontRendererObj.FONT_HEIGHT - 1.0F + (float)intValue),
                (double)dragRes.getScaledWidth(),
                (double)(dragRes.getScaledHeight() / 2 + intValue3 / 3 + intValue),
                -1879048192
            );
            this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/leftclick.png"));
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.enableBlend();
            float boxTop = (float)(dragRes.getScaledHeight() / 2) - (float)intValue3 / 1.5F - (float)this.mc.fontRendererObj.FONT_HEIGHT - 1.0F + (float)intValue;
            float boxBottom = (float)(dragRes.getScaledHeight() / 2 + intValue3 / 3 + intValue);
            Gui.processDouble10(
                (double)(intValue2 - 2 + (dragRes.getScaledWidth() - intValue2 - 2) / 2 - 30),
                (double)(boxTop + (boxBottom - boxTop) / 2.0F - 30.0F),
                0.0D,
                0.0D,
                60.0D,
                60.0D,
                60.0D,
                60.0D
            );
        }
    }

    private void renderPlayerStats(ScaledResolution scaledRes)
    {
        if (this.mc.getRenderViewEntity() instanceof EntityPlayer)
        {
            EntityPlayer entityplayer = (EntityPlayer)this.mc.getRenderViewEntity();
            int currentHealth = MathHelper.ceiling_float_int(entityplayer.getHealth());
            boolean blink = this.healthUpdateCounter > (long)this.updateCounter && (this.healthUpdateCounter - (long)this.updateCounter) / 3L % 2L == 1L;

            if (currentHealth < this.playerHealth && entityplayer.hurtResistantTime > 0)
            {
                this.lastSystemTime = Minecraft.getSystemTime();
                this.healthUpdateCounter = (long)(this.updateCounter + 20);
            }
            else if (currentHealth > this.playerHealth && entityplayer.hurtResistantTime > 0)
            {
                this.lastSystemTime = Minecraft.getSystemTime();
                this.healthUpdateCounter = (long)(this.updateCounter + 10);
            }

            if (Minecraft.getSystemTime() - this.lastSystemTime > 1000L)
            {
                this.playerHealth = currentHealth;
                this.lastPlayerHealth = currentHealth;
                this.lastSystemTime = Minecraft.getSystemTime();
            }

            this.playerHealth = currentHealth;
            int prevHealth = this.lastPlayerHealth;
            this.rand.setSeed((long)(this.updateCounter * 312871));
            boolean foodBlink = false;
            FoodStats foodstats = entityplayer.getFoodStats();
            int foodLevel = foodstats.getFoodLevel();
            int prevFoodLevel = foodstats.getPrevFoodLevel();
            IAttributeInstance maxHealthAttr = entityplayer.getEntityAttribute(SharedMonsterAttributes.maxHealth);
            int leftX = scaledRes.getScaledWidth() / 2 - 91;
            int rightX = scaledRes.getScaledWidth() / 2 + 91;
            int baseRowY = scaledRes.getScaledHeight() - 39;
            float maxHealth = (float)maxHealthAttr.getAttributeValue();
            float absorption = entityplayer.getAbsorptionAmount();
            int healthRows = MathHelper.ceiling_float_int((maxHealth + absorption) / 2.0F / 10.0F);
            int rowSpacing = Math.max(10 - (healthRows - 2), 3);
            int armorRowY = baseRowY - (healthRows - 1) * rowSpacing - 10;
            float remainingAbsorption = absorption;
            int armorValue = entityplayer.getTotalArmorValue();
            int regenHeartIndex = -1;

            if (entityplayer.isPotionActive(Potion.regeneration))
            {
                regenHeartIndex = this.updateCounter % MathHelper.ceiling_float_int(maxHealth + 5.0F);
            }

            this.mc.mcProfiler.startSection("armor");

            for (int armorIdx = 0; armorIdx < 10; ++armorIdx)
            {
                if (armorValue > 0)
                {
                    int iconX = leftX + armorIdx * 8;

                    if (armorIdx * 2 + 1 < armorValue)
                    {
                        this.drawTexturedModalRect(iconX, armorRowY, 34, 9, 9, 9);
                    }

                    if (armorIdx * 2 + 1 == armorValue)
                    {
                        this.drawTexturedModalRect(iconX, armorRowY, 25, 9, 9, 9);
                    }

                    if (armorIdx * 2 + 1 > armorValue)
                    {
                        this.drawTexturedModalRect(iconX, armorRowY, 16, 9, 9, 9);
                    }
                }
            }

            this.mc.mcProfiler.endStartSection("health");

            for (int heartIdx = MathHelper.ceiling_float_int((maxHealth + absorption) / 2.0F) - 1; heartIdx >= 0; --heartIdx)
            {
                int texOffset = 16;

                if (entityplayer.isPotionActive(Potion.poison))
                {
                    texOffset += 36;
                }
                else if (entityplayer.isPotionActive(Potion.wither))
                {
                    texOffset += 72;
                }

                int blinkOffset = blink ? 1 : 0;
                int row = MathHelper.ceiling_float_int((float)(heartIdx + 1) / 10.0F) - 1;
                int heartX = leftX + heartIdx % 10 * 8;
                int heartY = baseRowY - row * rowSpacing;

                if (currentHealth <= 4)
                {
                    heartY += this.rand.nextInt(2);
                }

                if (heartIdx == regenHeartIndex)
                {
                    heartY -= 2;
                }

                int hardcoreRow = entityplayer.worldObj.getWorldInfo().isHardcoreModeEnabled() ? 5 : 0;
                this.drawTexturedModalRect(heartX, heartY, 16 + blinkOffset * 9, 9 * hardcoreRow, 9, 9);

                if (blink)
                {
                    if (heartIdx * 2 + 1 < prevHealth)
                    {
                        this.drawTexturedModalRect(heartX, heartY, texOffset + 54, 9 * hardcoreRow, 9, 9);
                    }

                    if (heartIdx * 2 + 1 == prevHealth)
                    {
                        this.drawTexturedModalRect(heartX, heartY, texOffset + 63, 9 * hardcoreRow, 9, 9);
                    }
                }

                if (remainingAbsorption <= 0.0F)
                {
                    if (heartIdx * 2 + 1 < currentHealth)
                    {
                        this.drawTexturedModalRect(heartX, heartY, texOffset + 36, 9 * hardcoreRow, 9, 9);
                    }

                    if (heartIdx * 2 + 1 == currentHealth)
                    {
                        this.drawTexturedModalRect(heartX, heartY, texOffset + 45, 9 * hardcoreRow, 9, 9);
                    }
                }
                else
                {
                    if (remainingAbsorption == absorption && absorption % 2.0F == 1.0F)
                    {
                        this.drawTexturedModalRect(heartX, heartY, texOffset + 153, 9 * hardcoreRow, 9, 9);
                    }
                    else
                    {
                        this.drawTexturedModalRect(heartX, heartY, texOffset + 144, 9 * hardcoreRow, 9, 9);
                    }

                    remainingAbsorption -= 2.0F;
                }
            }

            Entity ridingEntity = entityplayer.ridingEntity;

            if (ridingEntity == null)
            {
                this.mc.mcProfiler.endStartSection("food");

                for (int foodIdx = 0; foodIdx < 10; ++foodIdx)
                {
                    int foodY = baseRowY;
                    int foodTex = 16;
                    int bgOffset = 0;

                    if (entityplayer.isPotionActive(Potion.hunger))
                    {
                        foodTex += 36;
                        bgOffset = 13;
                    }

                    if (entityplayer.getFoodStats().getSaturationLevel() <= 0.0F && this.updateCounter % (foodLevel * 3 + 1) == 0)
                    {
                        foodY = baseRowY + (this.rand.nextInt(3) - 1);
                    }

                    if (foodBlink)
                    {
                        bgOffset = 1;
                    }

                    int foodX = rightX - foodIdx * 8 - 9;
                    this.drawTexturedModalRect(foodX, foodY, 16 + bgOffset * 9, 27, 9, 9);

                    if (foodBlink)
                    {
                        if (foodIdx * 2 + 1 < prevFoodLevel)
                        {
                            this.drawTexturedModalRect(foodX, foodY, foodTex + 54, 27, 9, 9);
                        }

                        if (foodIdx * 2 + 1 == prevFoodLevel)
                        {
                            this.drawTexturedModalRect(foodX, foodY, foodTex + 63, 27, 9, 9);
                        }
                    }

                    if (foodIdx * 2 + 1 < foodLevel)
                    {
                        this.drawTexturedModalRect(foodX, foodY, foodTex + 36, 27, 9, 9);
                    }

                    if (foodIdx * 2 + 1 == foodLevel)
                    {
                        this.drawTexturedModalRect(foodX, foodY, foodTex + 45, 27, 9, 9);
                    }
                }
            }
            else if (ridingEntity instanceof EntityLivingBase)
            {
                this.mc.mcProfiler.endStartSection("mountHealth");
                EntityLivingBase mount = (EntityLivingBase)ridingEntity;
                int mountHealth = (int)Math.ceil((double)mount.getHealth());
                float mountMaxHealth = mount.getMaxHealth();
                int mountHearts = (int)(mountMaxHealth + 0.5F) / 2;

                if (mountHearts > 30)
                {
                    mountHearts = 30;
                }

                int mountRowY = baseRowY;

                for (int heartOffset = 0; mountHearts > 0; heartOffset += 20)
                {
                    int rowHearts = Math.min(mountHearts, 10);
                    mountHearts -= rowHearts;

                    for (int idx = 0; idx < rowHearts; ++idx)
                    {
                        int baseTex = 52;
                        int blinkTex = foodBlink ? 1 : 0;
                        int heartX = rightX - idx * 8 - 9;
                        this.drawTexturedModalRect(heartX, mountRowY, baseTex + blinkTex * 9, 9, 9, 9);

                        if (idx * 2 + 1 + heartOffset < mountHealth)
                        {
                            this.drawTexturedModalRect(heartX, mountRowY, baseTex + 36, 9, 9, 9);
                        }

                        if (idx * 2 + 1 + heartOffset == mountHealth)
                        {
                            this.drawTexturedModalRect(heartX, mountRowY, baseTex + 45, 9, 9, 9);
                        }
                    }

                    mountRowY -= 10;
                }
            }

            this.mc.mcProfiler.endStartSection("air");

            if (entityplayer.isInsideOfMaterial(Material.water))
            {
                int air = this.mc.thePlayer.getAir();
                int fullBubbles = MathHelper.ceiling_double_int((double)(air - 2) * 10.0D / 300.0D);
                int poppedBubbles = MathHelper.ceiling_double_int((double)air * 10.0D / 300.0D) - fullBubbles;

                for (int bubbleIdx = 0; bubbleIdx < fullBubbles + poppedBubbles; ++bubbleIdx)
                {
                    if (bubbleIdx < fullBubbles)
                    {
                        this.drawTexturedModalRect(rightX - bubbleIdx * 8 - 9, armorRowY, 16, 18, 9, 9);
                    }
                    else
                    {
                        this.drawTexturedModalRect(rightX - bubbleIdx * 8 - 9, armorRowY, 25, 18, 9, 9);
                    }
                }
            }

            this.mc.mcProfiler.endSection();
        }
    }

    private void renderBossHealth()
    {
        if (BossStatus.bossName != null && BossStatus.statusBarTime > 0)
        {
            --BossStatus.statusBarTime;
            ScaledResolution scaledresolution = new ScaledResolution(this.mc);
            int scaledWidth = scaledresolution.getScaledWidth();
            int barWidth = 182;
            int barX = scaledWidth / 2 - barWidth / 2;
            int filledWidth = (int)(BossStatus.healthScale * (float)(barWidth + 1));
            int barY = 12;
            this.drawTexturedModalRect(barX, barY, 0, 74, barWidth, 5);
            this.drawTexturedModalRect(barX, barY, 0, 74, barWidth, 5);

            if (filledWidth > 0)
            {
                this.drawTexturedModalRect(barX, barY, 0, 79, filledWidth, 5);
            }

            String bossName = BossStatus.bossName;
            this.getFontRenderer().drawStringWithShadow(bossName, (float)(scaledWidth / 2 - this.getFontRenderer().getStringWidth(bossName) / 2), (float)(barY - 10), 16777215);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.mc.getTextureManager().bindTexture(icons);
        }
    }

    private void renderPumpkinOverlay(ScaledResolution scaledRes)
    {
        GlStateManager.disableDepth();
        GlStateManager.depthMask(false);
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.disableAlpha();
        this.mc.getTextureManager().bindTexture(pumpkinBlurTexPath);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldrenderer.pos(0.0D, (double)scaledRes.getScaledHeight(), -90.0D).tex(0.0D, 1.0D).endVertex();
        worldrenderer.pos((double)scaledRes.getScaledWidth(), (double)scaledRes.getScaledHeight(), -90.0D).tex(1.0D, 1.0D).endVertex();
        worldrenderer.pos((double)scaledRes.getScaledWidth(), 0.0D, -90.0D).tex(1.0D, 0.0D).endVertex();
        worldrenderer.pos(0.0D, 0.0D, -90.0D).tex(0.0D, 0.0D).endVertex();
        tessellator.draw();
        GlStateManager.depthMask(true);
        GlStateManager.enableDepth();
        GlStateManager.enableAlpha();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private void renderVignette(float lightLevel, ScaledResolution scaledRes)
    {
        if (!Config.isVignetteEnabled())
        {
            GlStateManager.enableDepth();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        }
        else
        {
            lightLevel = 1.0F - lightLevel;
            lightLevel = MathHelper.clamp_float(lightLevel, 0.0F, 1.0F);
            WorldBorder worldborder = this.mc.theWorld.getWorldBorder();
            float borderDist = (float)worldborder.getClosestDistance(this.mc.thePlayer);
            double warningThreshold = Math.min(worldborder.getResizeSpeed() * (double)worldborder.getWarningTime() * 1000.0D, Math.abs(worldborder.getTargetSize() - worldborder.getDiameter()));
            double maxWarningDist = Math.max((double)worldborder.getWarningDistance(), warningThreshold);

            if ((double)borderDist < maxWarningDist)
            {
                borderDist = 1.0F - (float)((double)borderDist / maxWarningDist);
            }
            else
            {
                borderDist = 0.0F;
            }

            this.prevVignetteBrightness = (float)((double)this.prevVignetteBrightness + (double)(lightLevel - this.prevVignetteBrightness) * 0.01D);
            GlStateManager.disableDepth();
            GlStateManager.depthMask(false);
            GlStateManager.tryBlendFuncSeparate(0, 769, 1, 0);

            if (borderDist > 0.0F)
            {
                GlStateManager.color(0.0F, borderDist, borderDist, 1.0F);
            }
            else
            {
                GlStateManager.color(this.prevVignetteBrightness, this.prevVignetteBrightness, this.prevVignetteBrightness, 1.0F);
            }

            this.mc.getTextureManager().bindTexture(vignetteTexPath);
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldrenderer = tessellator.getWorldRenderer();
            worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
            worldrenderer.pos(0.0D, (double)scaledRes.getScaledHeight(), -90.0D).tex(0.0D, 1.0D).endVertex();
            worldrenderer.pos((double)scaledRes.getScaledWidth(), (double)scaledRes.getScaledHeight(), -90.0D).tex(1.0D, 1.0D).endVertex();
            worldrenderer.pos((double)scaledRes.getScaledWidth(), 0.0D, -90.0D).tex(1.0D, 0.0D).endVertex();
            worldrenderer.pos(0.0D, 0.0D, -90.0D).tex(0.0D, 0.0D).endVertex();
            tessellator.draw();
            GlStateManager.depthMask(true);
            GlStateManager.enableDepth();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        }
    }

    private void renderPortal(float timeInPortal, ScaledResolution scaledRes)
    {
        if (timeInPortal < 1.0F)
        {
            timeInPortal = timeInPortal * timeInPortal;
            timeInPortal = timeInPortal * timeInPortal;
            timeInPortal = timeInPortal * 0.8F + 0.2F;
        }

        GlStateManager.disableAlpha();
        GlStateManager.disableDepth();
        GlStateManager.depthMask(false);
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(1.0F, 1.0F, 1.0F, timeInPortal);
        this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
        TextureAtlasSprite sprite = this.mc.getBlockRendererDispatcher().getBlockModelShapes().getTexture(Blocks.portal.getDefaultState());
        float minU = sprite.getMinU();
        float minV = sprite.getMinV();
        float maxU = sprite.getMaxU();
        float maxV = sprite.getMaxV();
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldrenderer.pos(0.0D, (double)scaledRes.getScaledHeight(), -90.0D).tex((double)minU, (double)maxV).endVertex();
        worldrenderer.pos((double)scaledRes.getScaledWidth(), (double)scaledRes.getScaledHeight(), -90.0D).tex((double)maxU, (double)maxV).endVertex();
        worldrenderer.pos((double)scaledRes.getScaledWidth(), 0.0D, -90.0D).tex((double)maxU, (double)minV).endVertex();
        worldrenderer.pos(0.0D, 0.0D, -90.0D).tex((double)minU, (double)minV).endVertex();
        tessellator.draw();
        GlStateManager.depthMask(true);
        GlStateManager.enableDepth();
        GlStateManager.enableAlpha();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private void renderHotbarItem(int index, int xPos, int yPos, float partialTicks, EntityPlayer player)
    {
        ItemStack itemstack = player.inventory.mainInventory[index];

        if (itemstack != null)
        {
            float animTicks = (float)itemstack.animationsToGo - partialTicks;

            if (animTicks > 0.0F)
            {
                GlStateManager.pushMatrix();
                float animScale = 1.0F + animTicks / 5.0F;
                GlStateManager.translate((float)(xPos + 8), (float)(yPos + 12), 0.0F);
                GlStateManager.scale(1.0F / animScale, (animScale + 1.0F) / 2.0F, 1.0F);
                GlStateManager.translate((float)(-(xPos + 8)), (float)(-(yPos + 12)), 0.0F);
            }

            GlStateManager.enableDepth();
            this.itemRenderer.processItemStack(itemstack, (float)xPos, (float)yPos);

            if (animTicks > 0.0F)
            {
                GlStateManager.popMatrix();
            }

            GlStateManager.disableDepth();
            this.itemRenderer.processFontRenderer3(this.mc.fontRendererObj, itemstack, (float)xPos, (float)yPos);
        }
    }

    public void processInt(int index, float xPos, float yPos, float partialTicks, EntityPlayer player)
    {
        ItemStack itemstack = player.inventory.mainInventory[index];

        if (itemstack != null)
        {
            float animTicks = (float)itemstack.animationsToGo - partialTicks;

            if (animTicks > 0.0F)
            {
                GlStateManager.pushMatrix();
                float animScale = 1.0F + animTicks / 5.0F;
                GlStateManager.translate(xPos + 8.0F, yPos + 12.0F, 0.0F);
                GlStateManager.scale(1.0F / animScale, (animScale + 1.0F) / 2.0F, 1.0F);
                GlStateManager.translate(-(xPos + 8.0F), -(yPos + 12.0F), 0.0F);
            }

            GlStateManager.enableDepth();
            this.itemRenderer.processItemStack(itemstack, xPos, yPos);
            GlStateManager.disableDepth();

            if (animTicks > 0.0F)
            {
                GlStateManager.popMatrix();
            }

            this.itemRenderer.processFontRenderer2(this.mc.fontRendererObj, itemstack, xPos, yPos, "");
        }
    }

    public void processInt2(int index, float xPos, float yPos, float partialTicks, EntityPlayer player)
    {
        ItemStack itemstack = player.inventory.mainInventory[index];

        if (itemstack != null)
        {
            float animTicks = (float)itemstack.animationsToGo - partialTicks;

            if (animTicks > 0.0F)
            {
                GlStateManager.pushMatrix();
                float animScale = 1.0F + animTicks / 5.0F;
                GlStateManager.translate(xPos + 8.0F, yPos + 12.0F, 0.0F);
                GlStateManager.scale(1.0F / animScale, (animScale + 1.0F) / 2.0F, 1.0F);
                GlStateManager.translate(-(xPos + 8.0F), -(yPos + 12.0F), 0.0F);
            }

            this.itemRenderer.processItemStack3(itemstack, xPos, yPos);

            if (animTicks > 0.0F)
            {
                GlStateManager.popMatrix();
            }

            this.itemRenderer.processFontRenderer3((FontRenderer)null, itemstack, xPos, yPos);
        }
    }

    public void updateTick()
    {
        if (this.recordPlayingUpFor > 0)
        {
            --this.recordPlayingUpFor;
        }

        if (this.titlesTimer > 0)
        {
            --this.titlesTimer;

            if (this.titlesTimer <= 0)
            {
                this.displayedTitle = "";
                this.displayedSubTitle = "";
            }
        }

        ++this.updateCounter;
        this.streamIndicator.updateStreamAlpha();

        if (this.mc.thePlayer != null)
        {
            ItemStack itemstack = this.mc.thePlayer.inventory.getCurrentItem();

            if (itemstack == null)
            {
                this.remainingHighlightTicks = 0;
            }
            else if (this.highlightingItemStack != null && itemstack.getItem() == this.highlightingItemStack.getItem() && ItemStack.areItemStackTagsEqual(itemstack, this.highlightingItemStack) && (itemstack.isItemStackDamageable() || itemstack.getMetadata() == this.highlightingItemStack.getMetadata()))
            {
                if (this.remainingHighlightTicks > 0)
                {
                    --this.remainingHighlightTicks;
                }
            }
            else
            {
                this.remainingHighlightTicks = 40;
            }

            this.highlightingItemStack = itemstack;
        }
    }

    public void setRecordPlayingMessage(String recordName)
    {
        this.setRecordPlaying(I18n.format("record.nowPlaying", new Object[] {recordName}), true);
    }

    public void setRecordPlaying(String message, boolean isPlaying)
    {
        this.recordPlaying = message;
        this.recordPlayingUpFor = 60;
        this.recordIsPlaying = isPlaying;
    }

    public void displayTitle(String title, String subTitle, int timeFadeIn, int displayTime, int timeFadeOut)
    {
        if (title == null && subTitle == null && timeFadeIn < 0 && displayTime < 0 && timeFadeOut < 0)
        {
            this.displayedTitle = "";
            this.displayedSubTitle = "";
            this.titlesTimer = 0;
        }
        else if (title != null)
        {
            this.displayedTitle = title;
            this.titlesTimer = this.titleFadeIn + this.titleDisplayTime + this.titleFadeOut;
        }
        else if (subTitle != null)
        {
            this.displayedSubTitle = subTitle;
        }
        else
        {
            if (timeFadeIn >= 0)
            {
                this.titleFadeIn = timeFadeIn;
            }

            if (displayTime >= 0)
            {
                this.titleDisplayTime = displayTime;
            }

            if (timeFadeOut >= 0)
            {
                this.titleFadeOut = timeFadeOut;
            }

            if (this.titlesTimer > 0)
            {
                this.titlesTimer = this.titleFadeIn + this.titleDisplayTime + this.titleFadeOut;
            }
        }
    }

    public void setRecordPlaying(IChatComponent component, boolean isPlaying)
    {
        this.setRecordPlaying(component.getUnformattedText(), isPlaying);
    }

    public GuiNewChat getChatGUI()
    {
        return this.persistantChatGUI;
    }

    public int getUpdateCounter()
    {
        return this.updateCounter;
    }

    public FontRenderer getFontRenderer()
    {
        return this.mc.fontRendererObj;
    }

    public GuiSpectator getSpectatorGui()
    {
        return this.spectatorGui;
    }

    public GuiPlayerTabOverlay getTabList()
    {
        return this.overlayPlayerList;
    }

    public void resetPlayersOverlayFooterHeader()
    {
        this.overlayPlayerList.resetFooterHeader();
    }
}
