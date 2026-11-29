package net.minecraft.client.renderer.entity;

import com.google.common.collect.Lists;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.module.impl.meme.Derp;
import intent.zeroday.module.impl.player.Scaffold;
import intent.zeroday.module.impl.render.Chams;
import intent.zeroday.module.impl.render.ESP;
import intent.zeroday.module.impl.render.NameTags;
import intent.zeroday.module.impl.render.NoNameTags;
import intent.zeroday.util.module.ChestESPUtil;
import java.awt.Color;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelSpider;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.src.Config;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.optifine.EmissiveTextures;
import net.optifine.entity.model.CustomEntityModels;
import net.optifine.reflect.Reflector;
import net.optifine.shaders.Shaders;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public abstract class RendererLivingEntity<T extends EntityLivingBase> extends Render<T>
{
    private static final Logger logger = LogManager.getLogger();
    private static final DynamicTexture textureBrightness = new DynamicTexture(16, 16);
    public ModelBase mainModel;
    protected FloatBuffer brightnessBuffer = GLAllocation.createDirectFloatBuffer(4);
    protected List<LayerRenderer<T>> layerRenderers = Lists.<LayerRenderer<T>>newArrayList();
    protected boolean renderOutlines = false;
    public static float NAME_TAG_RANGE = 64.0F;
    public static float NAME_TAG_RANGE_SNEAK = 32.0F;
    public EntityLivingBase renderEntity;
    public float renderLimbSwing;
    public float renderLimbSwingAmount;
    public float renderAgeInTicks;
    public float renderHeadYaw;
    public float renderHeadPitch;
    public float renderScaleFactor;
    public float renderPartialTicks;
    private boolean renderModelPushMatrix;
    private boolean renderLayersPushMatrix;
    public static final boolean animateModelLiving = Boolean.getBoolean("animate.model.living");

    public RendererLivingEntity(RenderManager renderManagerIn, ModelBase modelBaseIn, float shadowSizeIn)
    {
        super(renderManagerIn);
        this.mainModel = modelBaseIn;
        this.shadowSize = shadowSizeIn;
        this.renderModelPushMatrix = this.mainModel instanceof ModelSpider;
    }

    @SuppressWarnings("unchecked")
    public <V extends EntityLivingBase, U extends LayerRenderer<V>> boolean addLayer(U layer)
    {
        return this.layerRenderers.add((LayerRenderer<T>)layer);
    }

    protected <V extends EntityLivingBase, U extends LayerRenderer<V>> boolean removeLayer(U layer)
    {
        return this.layerRenderers.remove(layer);
    }

    public ModelBase getMainModel()
    {
        return this.mainModel;
    }

    protected float interpolateRotation(float prevAngle, float currentAngle, float partialTicks)
    {
        float delta;

        for (delta = currentAngle - prevAngle; delta < -180.0F; delta += 360.0F)
        {
        }

        while (delta >= 180.0F)
        {
            delta -= 360.0F;
        }

        return prevAngle + partialTicks * delta;
    }

    public void transformHeldFull3DItemLayer()
    {
    }

    public void doRender(T entity, double x, double y, double z, float entityYaw, float partialTicks)
    {
        if (!Reflector.RenderLivingEvent_Pre_Constructor.exists() || !Reflector.postForgeBusEvent(Reflector.RenderLivingEvent_Pre_Constructor, new Object[] {entity, this, Double.valueOf(x), Double.valueOf(y), Double.valueOf(z)}))
        {
            if (animateModelLiving)
            {
                entity.limbSwingAmount = 1.0F;
            }

            if (entity instanceof EntityPlayer && Chams.activeState && ZeroDayClient.computeObjectFromClass(Chams.class).colorFillSetting.getMode().equals("No Walls"))
            {
                GL11.glEnable(32823);
                GL11.glPolygonOffset(1.0F, -1000000.0F);
            }

            GlStateManager.pushMatrix();
            GlStateManager.disableCull();
            this.mainModel.swingProgress = this.getSwingProgress(entity, partialTicks);
            this.mainModel.isRiding = entity.isRiding();

            if (Reflector.ForgeEntity_shouldRiderSit.exists())
            {
                this.mainModel.isRiding = entity.isRiding() && entity.ridingEntity != null && Reflector.callBoolean(entity.ridingEntity, Reflector.ForgeEntity_shouldRiderSit, new Object[0]);
            }

            this.mainModel.isChild = entity.isChild();
            boolean isLocalPlayer = entity == Minecraft.getMinecraft().thePlayer;
            ZeroDayClient.computeObjectFromClass(Scaffold.class);
            KillAura killAura = ZeroDayClient.computeObjectFromClass(KillAura.class);
            Derp derp = ZeroDayClient.computeObjectFromClass(Derp.class);
            EntityLivingBase auraTarget = killAura.aACSetting.getMode().equals("Single") ? killAura.entityLivingBase3 : KillAura.entityLivingBase2;
            boolean hasAuraTarget = KillAura.hasAnimationTimer6 && auraTarget != null;
            boolean derpEnabled = Derp.activeState;
            boolean overrideRotations = isLocalPlayer && (Derp.activeState || Scaffold.hasHotbarSlot || hasAuraTarget);
            float customYaw = Scaffold.blockPos3;

            if (derpEnabled)
            {
                customYaw = derp.moving;
            }

            if (hasAuraTarget)
            {
                customYaw = killAura.entityLivingBase22;
            }

            float customPitch = Scaffold.blockPos2;

            if (derpEnabled)
            {
                customPitch = derp.factor;
            }

            if (hasAuraTarget)
            {
                customPitch = killAura.factor3;
            }

            try
            {
                float renderYawOffset = this.interpolateRotation(overrideRotations ? customYaw : entity.prevRenderYawOffset, overrideRotations ? customYaw : entity.renderYawOffset, partialTicks);
                float rotationYawHead = this.interpolateRotation(overrideRotations ? customYaw : entity.prevRotationYawHead, overrideRotations ? customYaw : entity.rotationYawHead, partialTicks);
                float headYawDiff = rotationYawHead - renderYawOffset;

                if (this.mainModel.isRiding && entity.ridingEntity instanceof EntityLivingBase)
                {
                    EntityLivingBase ridingLiving = (EntityLivingBase)entity.ridingEntity;
                    renderYawOffset = this.interpolateRotation(ridingLiving.prevRenderYawOffset, ridingLiving.renderYawOffset, partialTicks);
                    headYawDiff = rotationYawHead - renderYawOffset;
                    float wrappedYaw = MathHelper.wrapAngleTo180_float(headYawDiff);

                    if (wrappedYaw < -85.0F)
                    {
                        wrappedYaw = -85.0F;
                    }

                    if (wrappedYaw >= 85.0F)
                    {
                        wrappedYaw = 85.0F;
                    }

                    renderYawOffset = rotationYawHead - wrappedYaw;

                    if (wrappedYaw * wrappedYaw > 2500.0F)
                    {
                        renderYawOffset += wrappedYaw * 0.2F;
                    }

                    headYawDiff = rotationYawHead - renderYawOffset;
                }

                float headPitch = overrideRotations ? customPitch : entity.prevRotationPitch + (entity.rotationPitch - entity.prevRotationPitch) * partialTicks;
                this.renderLivingAt(entity, x, y, z);
                float ageInTicks = this.handleRotationFloat(entity, partialTicks);
                this.rotateCorpse(entity, ageInTicks, renderYawOffset, partialTicks);
                GlStateManager.enableRescaleNormal();
                GlStateManager.scale(-1.0F, -1.0F, 1.0F);
                this.preRenderCallback(entity, partialTicks);
                float scaleFactor = 0.0625F;
                GlStateManager.translate(0.0F, -1.5078125F, 0.0F);
                float limbSwingAmount = entity.prevLimbSwingAmount + (entity.limbSwingAmount - entity.prevLimbSwingAmount) * partialTicks;
                float limbSwing = entity.limbSwing - entity.limbSwingAmount * (1.0F - partialTicks);

                if (Chams.activeState && ((Chams)ZeroDayClient.resolveModule("Chams")).colorFillSetting.getMode().equals("Color Fill"))
                {
                    Render<T> entityRender = Minecraft.getMinecraft().getRenderManager().getEntityRenderObject(entity);

                    if (entityRender != null
                        && Minecraft.getMinecraft().getRenderManager().renderEngine != null
                        && entityRender instanceof RendererLivingEntity
                        && entity != Minecraft.getMinecraft().thePlayer
                        && entity instanceof EntityPlayer)
                    {
                        GlStateManager.pushMatrix();
                        GlStateManager.disableDepth();
                        GlStateManager.disableTexture2D();
                        GlStateManager.disableLighting();
                        int chamsColor = ZeroDayClient.getIndex2();
                        float red = (float)(chamsColor >> 16 & 255) / 255.0F;
                        float green = (float)(chamsColor >> 8 & 255) / 255.0F;
                        float blue = (float)(chamsColor & 255) / 255.0F;
                        Color baseColor = new Color(red, green, blue);
                        float[] hsb = Color.RGBtoHSB(baseColor.getRed(), baseColor.getGreen(), baseColor.getBlue(), new float[] {0.0F, 0.0F, 0.0F});
                        int hiddenRgb = Color.HSBtoRGB(hsb[0], hsb[1], hsb[2]);
                        float hiddenRed = (float)(hiddenRgb >> 16 & 255) / 255.0F;
                        float hiddenGreen = (float)(hiddenRgb >> 8 & 255) / 255.0F;
                        float hiddenBlue = (float)(hiddenRgb & 255) / 255.0F;
                        GlStateManager.color(hiddenRed, hiddenGreen, hiddenBlue, 1.0F);
                        this.renderModel(entity, limbSwing, limbSwingAmount, ageInTicks, headYawDiff, headPitch, 0.0625F);
                        GlStateManager.enableDepth();
                        GlStateManager.color(red, green, blue, 1.0F);
                        this.renderModel(entity, limbSwing, limbSwingAmount, ageInTicks, headYawDiff, headPitch, 0.0625F);
                        GlStateManager.enableTexture2D();
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        GlStateManager.enableLighting();
                        GlStateManager.popMatrix();
                        this.renderLayers(entity, limbSwing, limbSwingAmount, partialTicks, ageInTicks, headYawDiff, headPitch, 0.0625F);
                        GlStateManager.popMatrix();
                        return;
                    }
                }

                if (entity.isChild())
                {
                    limbSwing *= 3.0F;
                }

                if (limbSwingAmount > 1.0F)
                {
                    limbSwingAmount = 1.0F;
                }

                GlStateManager.enableAlpha();
                this.mainModel.setLivingAnimations(entity, limbSwing, limbSwingAmount, partialTicks);
                this.mainModel.setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, headYawDiff, headPitch, 0.0625F, entity);

                if (CustomEntityModels.isActive())
                {
                    this.renderEntity = entity;
                    this.renderLimbSwing = limbSwing;
                    this.renderLimbSwingAmount = limbSwingAmount;
                    this.renderAgeInTicks = ageInTicks;
                    this.renderHeadYaw = headYawDiff;
                    this.renderHeadPitch = headPitch;
                    this.renderScaleFactor = scaleFactor;
                    this.renderPartialTicks = partialTicks;
                }

                if (this.renderOutlines)
                {
                    boolean hasTeamColor = this.setScoreTeamColor(entity);
                    this.renderModel(entity, limbSwing, limbSwingAmount, ageInTicks, headYawDiff, headPitch, 0.0625F);

                    if (hasTeamColor)
                    {
                        this.unsetScoreTeamColor();
                    }
                }
                else
                {
                    boolean hasBrightness = this.setDoRenderBrightness(entity, partialTicks);

                    if (EmissiveTextures.isActive())
                    {
                        EmissiveTextures.beginRender();
                    }

                    if (this.renderModelPushMatrix)
                    {
                        GlStateManager.pushMatrix();
                    }

                    this.renderModel(entity, limbSwing, limbSwingAmount, ageInTicks, headYawDiff, headPitch, 0.0625F);

                    if (this.renderModelPushMatrix)
                    {
                        GlStateManager.popMatrix();
                    }

                    if (EmissiveTextures.isActive())
                    {
                        if (EmissiveTextures.hasEmissive())
                        {
                            this.renderModelPushMatrix = true;
                            EmissiveTextures.beginRenderEmissive();
                            GlStateManager.pushMatrix();
                            this.renderModel(entity, limbSwing, limbSwingAmount, ageInTicks, headYawDiff, headPitch, scaleFactor);
                            GlStateManager.popMatrix();
                            EmissiveTextures.endRenderEmissive();
                        }

                        EmissiveTextures.endRender();
                    }

                    if (hasBrightness)
                    {
                        this.unsetBrightness();
                    }

                    GlStateManager.depthMask(true);

                    if (!(entity instanceof EntityPlayer) || !((EntityPlayer)entity).isSpectator())
                    {
                        this.renderLayers(entity, limbSwing, limbSwingAmount, partialTicks, ageInTicks, headYawDiff, headPitch, 0.0625F);
                    }
                }

                if (ESP.activeState && ZeroDayClient.computeObjectFromClass(ESP.class).hollowSetting.is("Outline") && ZeroDayClient.computeObjectFromClass(ESP.class).canAcceptEntity3(entity))
                {
                    ChestESPUtil.renderOverlay3();
                    this.renderModel(entity, limbSwing, limbSwingAmount, ageInTicks, headYawDiff, headPitch, 0.0625F);
                    ChestESPUtil.renderOverlay2();
                    this.renderModel(entity, limbSwing, limbSwingAmount, ageInTicks, headYawDiff, headPitch, 0.0625F);
                    ChestESPUtil.renderOverlay();
                    ChestESPUtil.renderEntityLivingBase2(entity);
                    this.renderModel(entity, limbSwing, limbSwingAmount, ageInTicks, headYawDiff, headPitch, 0.0625F);
                    ChestESPUtil.renderOverlay4();
                }

                if (CustomEntityModels.isActive())
                {
                    this.renderEntity = null;
                }

                GlStateManager.disableRescaleNormal();
            }
            catch (Exception exception)
            {
                logger.error("Couldn\'t render entity", exception);
            }

            GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
            GlStateManager.enableTexture2D();
            GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
            GlStateManager.enableCull();
            GlStateManager.popMatrix();

            if (entity instanceof EntityPlayer && Chams.activeState && ZeroDayClient.computeObjectFromClass(Chams.class).colorFillSetting.getMode().equals("No Walls"))
            {
                GL11.glDisable(32823);
            }

            if (!this.renderOutlines)
            {
                super.doRender(entity, x, y, z, entityYaw, partialTicks);
            }

            if (Reflector.RenderLivingEvent_Post_Constructor.exists())
            {
                Reflector.postForgeBusEvent(Reflector.RenderLivingEvent_Post_Constructor, new Object[] {entity, this, Double.valueOf(x), Double.valueOf(y), Double.valueOf(z)});
            }
        }
    }

    protected boolean setScoreTeamColor(T entityLivingBaseIn)
    {
        int teamRgb = 16777215;

        if (entityLivingBaseIn instanceof EntityPlayer)
        {
            ScorePlayerTeam scoreplayerteam = (ScorePlayerTeam)entityLivingBaseIn.getTeam();

            if (scoreplayerteam != null)
            {
                String formatPrefix = FontRenderer.getFormatFromString(scoreplayerteam.getColorPrefix());

                if (formatPrefix.length() >= 2)
                {
                    teamRgb = this.getFontRendererFromRenderManager().getColorCode(formatPrefix.charAt(1));
                }
            }
        }

        float red = (float)(teamRgb >> 16 & 255) / 255.0F;
        float green = (float)(teamRgb >> 8 & 255) / 255.0F;
        float blue = (float)(teamRgb & 255) / 255.0F;
        GlStateManager.disableLighting();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.color(red, green, blue, 1.0F);
        GlStateManager.disableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GlStateManager.disableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        return true;
    }

    protected void unsetScoreTeamColor()
    {
        GlStateManager.enableLighting();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.enableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GlStateManager.enableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
    }

    protected void renderModel(T entitylivingbaseIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor)
    {
        boolean visible = !entitylivingbaseIn.isInvisible();
        boolean translucentToPlayer = !visible && !entitylivingbaseIn.isInvisibleToPlayer(Minecraft.getMinecraft().thePlayer);

        if (visible || translucentToPlayer)
        {
            if (!this.bindEntityTexture(entitylivingbaseIn))
            {
                return;
            }

            if (translucentToPlayer)
            {
                GlStateManager.pushMatrix();
                GlStateManager.color(1.0F, 1.0F, 1.0F, 0.15F);
                GlStateManager.depthMask(false);
                GlStateManager.enableBlend();
                GlStateManager.blendFunc(770, 771);
                GlStateManager.alphaFunc(516, 0.003921569F);
            }

            this.mainModel.render(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);

            if (translucentToPlayer)
            {
                GlStateManager.disableBlend();
                GlStateManager.alphaFunc(516, 0.1F);
                GlStateManager.popMatrix();
                GlStateManager.depthMask(true);
            }
        }
    }

    protected boolean setDoRenderBrightness(T entityLivingBaseIn, float partialTicks)
    {
        return this.setBrightness(entityLivingBaseIn, partialTicks, true);
    }

    protected boolean setBrightness(T entitylivingbaseIn, float partialTicks, boolean combineTextures)
    {
        float brightness = entitylivingbaseIn.getBrightness(partialTicks);
        int colorMultiplier = this.getColorMultiplier(entitylivingbaseIn, brightness, partialTicks);
        boolean hasCustomColor = (colorMultiplier >> 24 & 255) > 0;
        boolean isHurtOrDying = entitylivingbaseIn.hurtTime > 0 || entitylivingbaseIn.deathTime > 0;

        if (!hasCustomColor && !isHurtOrDying)
        {
            return false;
        }
        else if (!hasCustomColor && !combineTextures)
        {
            return false;
        }
        else
        {
            GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
            GlStateManager.enableTexture2D();
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, GL11.GL_TEXTURE_ENV_MODE, OpenGlHelper.GL_COMBINE);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_COMBINE_RGB, GL11.GL_MODULATE);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE0_RGB, OpenGlHelper.defaultTexUnit);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE1_RGB, OpenGlHelper.GL_PRIMARY_COLOR);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND0_RGB, GL11.GL_SRC_COLOR);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND1_RGB, GL11.GL_SRC_COLOR);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_COMBINE_ALPHA, GL11.GL_REPLACE);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE0_ALPHA, OpenGlHelper.defaultTexUnit);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND0_ALPHA, GL11.GL_SRC_ALPHA);
            GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
            GlStateManager.enableTexture2D();
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, GL11.GL_TEXTURE_ENV_MODE, OpenGlHelper.GL_COMBINE);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_COMBINE_RGB, OpenGlHelper.GL_INTERPOLATE);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE0_RGB, OpenGlHelper.GL_CONSTANT);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE1_RGB, OpenGlHelper.GL_PREVIOUS);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE2_RGB, OpenGlHelper.GL_CONSTANT);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND0_RGB, GL11.GL_SRC_COLOR);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND1_RGB, GL11.GL_SRC_COLOR);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND2_RGB, GL11.GL_SRC_ALPHA);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_COMBINE_ALPHA, GL11.GL_REPLACE);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE0_ALPHA, OpenGlHelper.GL_PREVIOUS);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND0_ALPHA, GL11.GL_SRC_ALPHA);
            ((Buffer)this.brightnessBuffer).position(0);

            if (isHurtOrDying)
            {
                this.brightnessBuffer.put(1.0F);
                this.brightnessBuffer.put(0.0F);
                this.brightnessBuffer.put(0.0F);
                this.brightnessBuffer.put(CommandManager.helpCommandBlurHelper.zerodayModeSetting.getMode().equals("ZeroDay") ? 0.5F : 0.3F);

                if (Config.isShaders())
                {
                    Shaders.setEntityColor(1.0F, 0.0F, 0.0F, 0.3F);
                }
            }
            else
            {
                float multAlpha = (float)(colorMultiplier >> 24 & 255) / 255.0F;
                float multRed = (float)(colorMultiplier >> 16 & 255) / 255.0F;
                float multGreen = (float)(colorMultiplier >> 8 & 255) / 255.0F;
                float multBlue = (float)(colorMultiplier & 255) / 255.0F;
                this.brightnessBuffer.put(multRed);
                this.brightnessBuffer.put(multGreen);
                this.brightnessBuffer.put(multBlue);
                this.brightnessBuffer.put(1.0F - multAlpha);

                if (Config.isShaders())
                {
                    Shaders.setEntityColor(multRed, multGreen, multBlue, 1.0F - multAlpha);
                }
            }

            ((Buffer)this.brightnessBuffer).flip();
            GL11.glTexEnv(GL11.GL_TEXTURE_ENV, GL11.GL_TEXTURE_ENV_COLOR, this.brightnessBuffer);
            GlStateManager.setActiveTexture(OpenGlHelper.GL_TEXTURE2);
            GlStateManager.enableTexture2D();
            GlStateManager.bindTexture(textureBrightness.getGlTextureId());
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, GL11.GL_TEXTURE_ENV_MODE, OpenGlHelper.GL_COMBINE);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_COMBINE_RGB, GL11.GL_MODULATE);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE0_RGB, OpenGlHelper.GL_PREVIOUS);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE1_RGB, OpenGlHelper.lightmapTexUnit);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND0_RGB, GL11.GL_SRC_COLOR);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND1_RGB, GL11.GL_SRC_COLOR);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_COMBINE_ALPHA, GL11.GL_REPLACE);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE0_ALPHA, OpenGlHelper.GL_PREVIOUS);
            GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND0_ALPHA, GL11.GL_SRC_ALPHA);
            GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
            return true;
        }
    }

    protected void unsetBrightness()
    {
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.enableTexture2D();
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, GL11.GL_TEXTURE_ENV_MODE, OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_COMBINE_RGB, GL11.GL_MODULATE);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE0_RGB, OpenGlHelper.defaultTexUnit);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE1_RGB, OpenGlHelper.GL_PRIMARY_COLOR);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND0_RGB, GL11.GL_SRC_COLOR);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND1_RGB, GL11.GL_SRC_COLOR);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_COMBINE_ALPHA, GL11.GL_MODULATE);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE0_ALPHA, OpenGlHelper.defaultTexUnit);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE1_ALPHA, OpenGlHelper.GL_PRIMARY_COLOR);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND0_ALPHA, GL11.GL_SRC_ALPHA);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND1_ALPHA, GL11.GL_SRC_ALPHA);
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, GL11.GL_TEXTURE_ENV_MODE, OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_COMBINE_RGB, GL11.GL_MODULATE);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND0_RGB, GL11.GL_SRC_COLOR);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND1_RGB, GL11.GL_SRC_COLOR);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE0_RGB, GL11.GL_TEXTURE);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE1_RGB, OpenGlHelper.GL_PREVIOUS);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_COMBINE_ALPHA, GL11.GL_MODULATE);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND0_ALPHA, GL11.GL_SRC_ALPHA);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE0_ALPHA, GL11.GL_TEXTURE);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.setActiveTexture(OpenGlHelper.GL_TEXTURE2);
        GlStateManager.disableTexture2D();
        GlStateManager.bindTexture(0);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, GL11.GL_TEXTURE_ENV_MODE, OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_COMBINE_RGB, GL11.GL_MODULATE);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND0_RGB, GL11.GL_SRC_COLOR);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND1_RGB, GL11.GL_SRC_COLOR);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE0_RGB, GL11.GL_TEXTURE);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE1_RGB, OpenGlHelper.GL_PREVIOUS);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_COMBINE_ALPHA, GL11.GL_MODULATE);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_OPERAND0_ALPHA, GL11.GL_SRC_ALPHA);
        GL11.glTexEnvi(GL11.GL_TEXTURE_ENV, OpenGlHelper.GL_SOURCE0_ALPHA, GL11.GL_TEXTURE);
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);

        if (Config.isShaders())
        {
            Shaders.setEntityColor(0.0F, 0.0F, 0.0F, 0.0F);
        }
    }

    protected void renderLivingAt(T entityLivingBaseIn, double x, double y, double z)
    {
        GlStateManager.translate((float)x, (float)y, (float)z);
    }

    protected void rotateCorpse(T livingEntity, float ageInTicks, float rotationYaw, float partialTicks)
    {
        GlStateManager.rotate(180.0F - rotationYaw, 0.0F, 1.0F, 0.0F);

        if (livingEntity.deathTime > 0)
        {
            float deathProgress = ((float)livingEntity.deathTime + partialTicks - 1.0F) / 20.0F * 1.6F;
            deathProgress = MathHelper.sqrt_float(deathProgress);

            if (deathProgress > 1.0F)
            {
                deathProgress = 1.0F;
            }

            GlStateManager.rotate(deathProgress * this.getDeathMaxRotation(livingEntity), 0.0F, 0.0F, 1.0F);
        }
        else
        {
            String cleanName = EnumChatFormatting.getTextWithoutFormattingCodes(livingEntity.getName());

            if (cleanName != null && (cleanName.equals("Dinnerbone") || cleanName.equals("Grumm")) && (!(livingEntity instanceof EntityPlayer) || ((EntityPlayer)livingEntity).isWearing(EnumPlayerModelParts.CAPE)))
            {
                GlStateManager.translate(0.0F, livingEntity.height + 0.1F, 0.0F);
                GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
            }
        }
    }

    protected float getSwingProgress(T livingBase, float partialTickTime)
    {
        return livingBase.getSwingProgress(partialTickTime);
    }

    protected float handleRotationFloat(T livingBase, float partialTicks)
    {
        return (float)livingBase.ticksExisted + partialTicks;
    }

    protected void renderLayers(T entitylivingbaseIn, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scaleIn)
    {
        for (LayerRenderer<T> layerrenderer : this.layerRenderers)
        {
            boolean hasBrightness = this.setBrightness(entitylivingbaseIn, partialTicks, layerrenderer.shouldCombineTextures());

            if (EmissiveTextures.isActive())
            {
                EmissiveTextures.beginRender();
            }

            if (this.renderLayersPushMatrix)
            {
                GlStateManager.pushMatrix();
            }

            layerrenderer.doRenderLayer(entitylivingbaseIn, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scaleIn);

            if (this.renderLayersPushMatrix)
            {
                GlStateManager.popMatrix();
            }

            if (EmissiveTextures.isActive())
            {
                if (EmissiveTextures.hasEmissive())
                {
                    this.renderLayersPushMatrix = true;
                    EmissiveTextures.beginRenderEmissive();
                    GlStateManager.pushMatrix();
                    layerrenderer.doRenderLayer(entitylivingbaseIn, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scaleIn);
                    GlStateManager.popMatrix();
                    EmissiveTextures.endRenderEmissive();
                }

                EmissiveTextures.endRender();
            }

            if (hasBrightness)
            {
                this.unsetBrightness();
            }
        }
    }

    protected float getDeathMaxRotation(T entityLivingBaseIn)
    {
        return 90.0F;
    }

    protected int getColorMultiplier(T entitylivingbaseIn, float lightBrightness, float partialTickTime)
    {
        return 0;
    }

    protected void preRenderCallback(T entitylivingbaseIn, float partialTickTime)
    {
    }

    public void renderName(T entity, double x, double y, double z)
    {
        if (!Reflector.RenderLivingEvent_Specials_Pre_Constructor.exists() || !Reflector.postForgeBusEvent(Reflector.RenderLivingEvent_Specials_Pre_Constructor, new Object[] {entity, this, Double.valueOf(x), Double.valueOf(y), Double.valueOf(z)}))
        {
            if (entity instanceof EntityPlayer && (NameTags.activeState3 || NoNameTags.activeState))
            {
                return;
            }

            if (this.canRenderName(entity))
            {
                double distanceSq = entity.getDistanceSqToEntity(this.renderManager.livingPlayer);
                float maxRange = entity.isSneaking() ? NAME_TAG_RANGE_SNEAK : NAME_TAG_RANGE;

                if (distanceSq < (double)(maxRange * maxRange))
                {
                    String formattedName = entity.getDisplayName().getFormattedText();
                    GlStateManager.alphaFunc(516, 0.1F);

                    if (entity.isSneaking())
                    {
                        FontRenderer fontrenderer = this.getFontRendererFromRenderManager();
                        GlStateManager.pushMatrix();
                        GlStateManager.translate((float)x, (float)y + entity.height + 0.5F - (entity.isChild() ? entity.height / 2.0F : 0.0F), (float)z);
                        GL11.glNormal3f(0.0F, 1.0F, 0.0F);
                        GlStateManager.rotate(-this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
                        GlStateManager.rotate(this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
                        GlStateManager.scale(-0.02666667F, -0.02666667F, 0.02666667F);
                        GlStateManager.translate(0.0F, 9.374999F, 0.0F);
                        GlStateManager.disableLighting();
                        GlStateManager.depthMask(false);
                        GlStateManager.enableBlend();
                        GlStateManager.disableTexture2D();
                        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                        int halfWidth = fontrenderer.getStringWidth(formattedName) / 2;
                        Tessellator tessellator = Tessellator.getInstance();
                        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
                        worldrenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
                        worldrenderer.pos((double)(-halfWidth - 1), -1.0D, 0.0D).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                        worldrenderer.pos((double)(-halfWidth - 1), 8.0D, 0.0D).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                        worldrenderer.pos((double)(halfWidth + 1), 8.0D, 0.0D).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                        worldrenderer.pos((double)(halfWidth + 1), -1.0D, 0.0D).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                        tessellator.draw();
                        GlStateManager.enableTexture2D();
                        GlStateManager.depthMask(true);
                        fontrenderer.drawString(formattedName, -fontrenderer.getStringWidth(formattedName) / 2, 0, 553648127);
                        GlStateManager.enableLighting();
                        GlStateManager.disableBlend();
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        GlStateManager.popMatrix();
                    }
                    else
                    {
                        this.renderOffsetLivingLabel(entity, x, y - (entity.isChild() ? (double)(entity.height / 2.0F) : 0.0D), z, formattedName, 0.02666667F, distanceSq);
                    }
                }
            }

            if (Reflector.RenderLivingEvent_Specials_Post_Constructor.exists())
            {
                Reflector.postForgeBusEvent(Reflector.RenderLivingEvent_Specials_Post_Constructor, new Object[] {entity, this, Double.valueOf(x), Double.valueOf(y), Double.valueOf(z)});
            }
        }
    }

    protected boolean canRenderName(T entity)
    {
        EntityPlayerSP entityplayersp = Minecraft.getMinecraft().thePlayer;

        if (entity instanceof EntityPlayer && entity != entityplayersp)
        {
            Team entityTeam = entity.getTeam();
            Team playerTeam = entityplayersp.getTeam();

            if (entityTeam != null)
            {
                Team.EnumVisible visibility = entityTeam.getNameTagVisibility();

                switch (visibility)
                {
                    case ALWAYS:
                        return true;

                    case NEVER:
                        return false;

                    case HIDE_FOR_OTHER_TEAMS:
                        return playerTeam == null || entityTeam.isSameTeam(playerTeam);

                    case HIDE_FOR_OWN_TEAM:
                        return playerTeam == null || !entityTeam.isSameTeam(playerTeam);

                    default:
                        return true;
                }
            }
        }

        return Minecraft.isGuiEnabled() && entity != this.renderManager.livingPlayer && !entity.isInvisibleToPlayer(entityplayersp) && entity.riddenByEntity == null;
    }

    public void setRenderOutlines(boolean renderOutlinesIn)
    {
        this.renderOutlines = renderOutlinesIn;
    }

    public List<LayerRenderer<T>> getLayerRenderers()
    {
        return this.layerRenderers;
    }

    static
    {
        int[] textureData = textureBrightness.getTextureData();

        for (int idx = 0; idx < 256; ++idx)
        {
            textureData[idx] = -1;
        }

        textureBrightness.updateDynamicTexture();
    }
}
