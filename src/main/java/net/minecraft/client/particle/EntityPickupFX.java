package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.src.Config;
import net.minecraft.world.World;
import net.optifine.shaders.Program;
import net.optifine.shaders.Shaders;

public class EntityPickupFX extends EntityFX
{
    private Entity entityRef;
    private Entity entityRef2;
    private int age;
    private int maxAge;
    private float floatValue;
    private RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();

    public EntityPickupFX(World worldIn, Entity entityRef, Entity entityRef2, float floatValue)
    {
        super(worldIn, entityRef.posX, entityRef.posY, entityRef.posZ, entityRef.motionX, entityRef.motionY, entityRef.motionZ);
        this.entityRef = entityRef;
        this.entityRef2 = entityRef2;
        this.maxAge = 3;
        this.floatValue = floatValue;
    }

    public void renderParticle(WorldRenderer worldRendererIn, Entity entityIn, float partialTicks, float rotationX, float rotationZ, float rotationYZ, float rotationXY, float rotationXZ)
    {
        Program program = null;

        if (Config.isShaders())
        {
            program = Shaders.activeProgram;
            Shaders.nextEntity(this.entityRef);
        }

        float f = ((float)this.age + partialTicks) / (float)this.maxAge;
        f = f * f;
        double d0 = this.entityRef.posX;
        double d1 = this.entityRef.posY;
        double d2 = this.entityRef.posZ;
        double d3 = this.entityRef2.lastTickPosX + (this.entityRef2.posX - this.entityRef2.lastTickPosX) * (double)partialTicks;
        double d4 = this.entityRef2.lastTickPosY + (this.entityRef2.posY - this.entityRef2.lastTickPosY) * (double)partialTicks + (double)this.floatValue;
        double d5 = this.entityRef2.lastTickPosZ + (this.entityRef2.posZ - this.entityRef2.lastTickPosZ) * (double)partialTicks;
        double d6 = d0 + (d3 - d0) * (double)f;
        double d7 = d1 + (d4 - d1) * (double)f;
        double d8 = d2 + (d5 - d2) * (double)f;
        int i = this.getBrightnessForRender(partialTicks);
        int j = i % 65536;
        int k = i / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, (float)j / 1.0F, (float)k / 1.0F);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        d6 = d6 - interpPosX;
        d7 = d7 - interpPosY;
        d8 = d8 - interpPosZ;
        this.renderManager.renderEntityWithPosYaw(this.entityRef, (double)((float)d6), (double)((float)d7), (double)((float)d8), this.entityRef.rotationYaw, partialTicks);

        if (Config.isShaders())
        {
            Shaders.setEntityId((Entity)null);
            Shaders.useProgram(program);
        }
    }

    public void onUpdate()
    {
        ++this.age;

        if (this.age == this.maxAge)
        {
            this.setDead();
        }
    }

    public int getFXLayer()
    {
        return 3;
    }
}
