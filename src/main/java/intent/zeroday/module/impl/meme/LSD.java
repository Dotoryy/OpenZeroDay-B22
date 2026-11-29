package intent.zeroday.module.impl.meme;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.player.EntityPlayer;

public final class LSD extends Module {
   
   
   
   public static boolean activeState;

   @Override
   public void onDisable() {
      activeState = false;
      if (mc.entityRenderer.theShaderGroup != null) {
         mc.entityRenderer.theShaderGroup.deleteShaderGroup();
         mc.entityRenderer.theShaderGroup = null;
      }
   }

   static {
      activeState = false;
   }




   

   public LSD() {
      super("LSD", "Ever want to play minecraft high? Now you can.", 0, -37376, Category.MEME);
      
      
      
      this.updateState13();
   }

   @Override
   public void updateState() {
      
      
      if (this.isEnabled()) {
         if (OpenGlHelper.shadersSupported && mc.getRenderViewEntity() instanceof EntityPlayer && mc.entityRenderer.getShaderGroup() == null) {
            if (mc.entityRenderer.theShaderGroup != null) {
               mc.entityRenderer.theShaderGroup.deleteShaderGroup();
            }

            mc.entityRenderer.shaderIndex = 19;
            if (mc.entityRenderer.shaderIndex != EntityRenderer.shaderCount) {
               mc.entityRenderer.loadShader(EntityRenderer.shaderResourceLocations[19]);
            } else {
               mc.entityRenderer.theShaderGroup = null;
            }
         }
      }
   }

   @Override
   public void onEnable() {
      
      activeState = true;
      if (OpenGlHelper.shadersSupported && mc.getRenderViewEntity() instanceof EntityPlayer) {
         if (mc.entityRenderer.theShaderGroup != null) {
            mc.entityRenderer.theShaderGroup.deleteShaderGroup();
         }

         mc.entityRenderer.shaderIndex = 19;
         if (mc.entityRenderer.shaderIndex != EntityRenderer.shaderCount) {
            mc.entityRenderer.loadShader(EntityRenderer.shaderResourceLocations[19]);
         } else {
            mc.entityRenderer.theShaderGroup = null;
         }
      }
   }
}
