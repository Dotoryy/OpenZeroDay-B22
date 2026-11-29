package intent.zeroday.module.impl.combat;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemStack;

public final class BowAimbot extends Module {
   public static boolean activeState = false;

   @Override
   public void updateState() {
      
      boolean enabled = this.isEnabled();
         if (enabled) {
            int hotbarSlot = mc.thePlayer.inventory.currentItem;
            ItemStack stack = ZeroDayClient.minecraft.thePlayer.inventory.getStackInSlot(hotbarSlot);
            if (mc.thePlayer.isUsingItem()) {
               ItemStack stack2 = stack;
               if (stack2 != null && stack.getItem() instanceof ItemBow) {
                  Entity entity2 = ZeroDayClient.getKillAuraSOUTHWidget().resolveEntity(45.0, 360.0F, true, 0, 0, 1, 0, 0, 0);
                  if (entity2 != null) {
                     mc.thePlayer.rotationYaw = this.resolveAngleArray(entity2)[0];
                     mc.thePlayer.rotationPitch = this.resolveAngleArray(entity2)[1];
                     this.resetState2();
                  }
               }
            }
         }
   }

   private final float[] resolveAngleArray(Entity entity3) {
      double deltaX = entity3.posX - entity3.lastTickPosX;
      double deltaZ = entity3.posZ - entity3.lastTickPosZ;
      
      double distance = mc.thePlayer.getDistanceToEntity(entity3);
      distance -= distance % (0.8);
      double amountD = 1.0;
      double amountD2 = 1.0;
         if (entity3.isSprinting()) {
            double amountD3 = distance / (0.8);
            double amountD4 = deltaX;
            double amountD5 = amountD3;
            double amountD6 = amountD5 * amountD4;
            amountD = amountD6 * (1.25);
            double amountD7 = distance / (0.8);
            double amountD8 = deltaZ;
            double amountD9 = amountD7;
            double amountD10 = amountD9 * amountD8;
            amountD2 = amountD10 * (1.25);
            double deltaX2 = entity3.posX + amountD / (2.0) - mc.thePlayer.posX;
            double deltaZ2 = entity3.posZ + amountD2 / (2.0) - mc.thePlayer.posZ;
            double deltaY = mc.thePlayer.posY + mc.thePlayer.getEyeHeight() - (entity3.posY + entity3.getEyeHeight());
            double distance2 = mc.thePlayer.getDistanceToEntity(entity3);
            float amountF = (float)Math.toDegrees(Math.atan2(deltaZ2, deltaX2)) - 90.0F;
            float deltaY2 = (float)Math.toDegrees(Math.atan2(deltaY, distance2))
               - mc.thePlayer.getDistanceToEntity(entity3) / 7.0F
               + mc.thePlayer.getEyeHeight()
               - (float)(entity3.getEyeHeight() + entity3.posY - mc.thePlayer.posY);
            return new float[]{amountF, deltaY2};
         } else {
            double amountD11 = distance / (0.8);
            double amountD12 = deltaX;
            double amountD13 = amountD11;
            double amountD14 = amountD13 * amountD12;
            amountD = amountD14 * (1.0);
            double amountD15 = distance / (0.8);
            double amountD16 = deltaZ;
            double amountD17 = amountD15;
            double amountD18 = amountD17 * amountD16;
            amountD2 = amountD18 * (1.0);
            double deltaX3 = entity3.posX + amountD / (2.0) - mc.thePlayer.posX;
            double deltaZ3 = entity3.posZ + amountD2 / (2.0) - mc.thePlayer.posZ;
            double deltaY3 = mc.thePlayer.posY + mc.thePlayer.getEyeHeight() - (entity3.posY + entity3.getEyeHeight());
            double distance3 = mc.thePlayer.getDistanceToEntity(entity3);
            float amountF2 = (float)Math.toDegrees(Math.atan2(deltaZ3, deltaX3)) - 90.0F;
            float deltaY4 = (float)Math.toDegrees(Math.atan2(deltaY3, distance3))
               - mc.thePlayer.getDistanceToEntity(entity3) / 7.0F
               + mc.thePlayer.getEyeHeight()
               - (float)(entity3.getEyeHeight() + entity3.posY - mc.thePlayer.posY);
            return new float[]{amountF2, deltaY4};
         }
   }

   public BowAimbot() {
      super("BowAimbot", "Automatically aims bow at players.", 0, -1113857, Category.COMBAT);
      
      
      
      this.updateState13();
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
