package intent.zeroday.module.impl.render;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.impl.TargetCommand;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.player.MurdererFinder;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.MultiBooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.module.KillAuraMapEntry;
import intent.zeroday.util.TracersUtil;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;

public final class Tracers extends Module {
   public transient MultiBooleanSetting animalsSetting;
   public transient BooleanSetting chestsBooleanSetting;
   public transient NumberSetting opacitySetting;
   public transient ModeSetting solidSetting;
   public static boolean activeState = false;
   public transient BooleanSetting backgroundSetting;
   public transient NumberSetting thicknessSetting;

   public void updateTileEntityChest(TileEntityChest tileEntityChest) {
      
      
      int value = this.solidSetting.getMode().equals("Solid")
         ? ZeroDayClient.getIndex()
         : Color.HSBtoRGB(
            Math.max(
                  0.0F,
                  Math.min(
                     1.0F,
                     (float)(Minecraft.getMinecraft().thePlayer.getDistance(tileEntityChest.getPos().getX(), tileEntityChest.getPos().getY(), tileEntityChest.getPos().getZ()) / (60.0))
                  )
               )
               / 2.8333333F,
            1.0F,
            1.0F
         );
      float amountF = (value >> 16 & 0xFF) / 255.0F;
      float amountF2 = (value >> 8 & 0xFF) / 255.0F;
      float amountF3 = (value & 0xFF) / 255.0F;
      double deltaX = tileEntityChest.getPos().getX() + 0.5F - RenderManager.renderPosX;
      double deltaY = tileEntityChest.getPos().getY() + 0.5F - RenderManager.renderPosY;
      double deltaZ = tileEntityChest.getPos().getZ() + 0.5F - RenderManager.renderPosZ;
      if (this.backgroundSetting.isActive()) {
         TracersUtil.renderDistance(
            deltaX, deltaY, deltaZ, 0.0F, 0.0F, 0.0F, (float)this.opacitySetting.getValue() / 2.0F, (float)this.thicknessSetting.getValue() + 2.0F
         );
      }

      this.handleAngle(amountF, amountF2, amountF3, deltaX, deltaY, deltaZ);
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public void handleAngle(float amountF, float amountF2, float amountF3, double posX, double posY, double posZ) {
      TracersUtil.renderDistance(posX, posY, posZ, amountF, amountF2, amountF3, (float)this.opacitySetting.getValue(), (float)this.thicknessSetting.getValue());
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void renderOverlay() {
      
      
      
      if (this.isEnabled()) {
         this.setDisplayName("Tracers \u00a77" + this.solidSetting.getMode());
         if (this.animalsSetting.canAcceptString3("Players")) {
            for (EntityPlayer player2 : mc.theWorld.playerEntities) {
               if (player2 != mc.thePlayer && !player2.isInvisible()) {
                  this.renderEntityLivingBase(player2);
               }
            }
         }

         if (this.animalsSetting.canAcceptString3("Animals") || this.animalsSetting.canAcceptString3("Monsters")) {
            for (Entity entity2 : mc.theWorld.loadedEntityList) {
               if (entity2 != mc.thePlayer && !entity2.isInvisible() && entity2 instanceof EntityLivingBase) {
                  EntityLivingBase living = (EntityLivingBase)entity2;
                  if (this.animalsSetting.canAcceptString3("Animals") && entity2 instanceof EntityAnimal) {
                     this.renderEntityLivingBase(living);
                  }

                  if (this.animalsSetting.canAcceptString3("Monsters") && entity2 instanceof EntityMob) {
                     this.renderEntityLivingBase(living);
                  }
               }
            }
         }

         if (this.chestsBooleanSetting.isActive()) {
            for (TileEntity tileEntity : mc.theWorld.loadedTileEntityList) {
               if (tileEntity instanceof TileEntityChest) {
                  this.updateTileEntityChest((TileEntityChest)tileEntity);
               }
            }
         }
      }
   }

   public void renderEntityLivingBase(EntityLivingBase living2) {
      
      
      
      
      int value;
         label62: {
            boolean activeState2 = MurdererFinder.activeState2;
            if (activeState2) {
               boolean enabled = MurdererFinder.entries.contains(living2.getName());
               if (enabled) {
                  value = 1;
                  break label62;
               }
            }

            value = 0;
         }

         boolean condition;
         label57: {
            condition = (boolean)((value) != 0);
            boolean activeState3 = MurdererFinder.activeState2;
            if (activeState3) {
               boolean enabled2 = MurdererFinder.entries2.contains(living2.getName());
               if (enabled2) {
                  value = (((boolean)true) ? 1 : 0);
                  break label57;
               }
            }

            value = (((boolean)false) ? 1 : 0);
         }

         boolean condition2 = ((value) != 0);
         boolean playerSleeping = living2.isPlayerSleeping();
         String replace = living2.getDisplayName().getUnformattedText().replace(living2.getName(), "");
         String str = replace;
         char charCode = str.isEmpty() ? '\u247f' : replace.charAt(1);
         int colorCode = mc.fontRendererObj.getColorCode(charCode);
         boolean hasEmpty = TargetCommand.hasEmpty;
         if (hasEmpty && TargetCommand.entries2.contains(living2.getName())) {
            value = -65536;
         } else {
            boolean enabled3 = condition;
            if (enabled3) {
               value = -16777216;
            } else {
               boolean enabled4 = condition2;
               if (enabled4) {
                  value = -1;
               } else {
                  boolean enabled5 = this.solidSetting.getMode().equals("Team");
                  if (enabled5) {
                     value = colorCode;
                  } else {
                     boolean enabled6 = this.solidSetting.getMode().equals("Solid");
                     value = enabled6
                        ? ZeroDayClient.getIndex()
                        : Color.HSBtoRGB(
                           Math.max(0.0F, Math.min(1.0F, Minecraft.getMinecraft().thePlayer.getDistanceToEntity(living2) / 60.0F)) / 2.8333333F, 1.0F, 1.0F
                        );
                  }
               }
            }
         }

         int value2 = value;
         float amountF = (value2 >> 16 & 0xFF) / 255.0F;
         float amountF2 = (value2 >> 8 & 0xFF) / 255.0F;
         float amountF3 = (value2 & 0xFF) / 255.0F;
         double deltaX = living2.lastTickPosX + (living2.posX - living2.lastTickPosX) * mc.timer.renderPartialTicks - RenderManager.renderPosX;
         double deltaY = living2.lastTickPosY + (living2.posY - living2.lastTickPosY) * mc.timer.renderPartialTicks + (1.0) - RenderManager.renderPosY;
         double deltaZ = living2.lastTickPosZ + (living2.posZ - living2.lastTickPosZ) * mc.timer.renderPartialTicks - RenderManager.renderPosZ;
         boolean enabled7 = playerSleeping;
         if (!enabled7) {
            if (this.backgroundSetting.isActive()) {
               TracersUtil.renderDistance(
                  deltaX, deltaY, deltaZ, 0.0F, 0.0F, 0.0F, (float)this.opacitySetting.getValue() / 2.0F, (float)this.thicknessSetting.getValue() + 2.0F
               );
            }

            this.handleAngle(amountF, amountF2, amountF3, deltaX, deltaY, deltaZ);
         }
   }

   public Tracers() {
      super("Tracers", "Draw a line to other players.", 26, -597760, Category.RENDER);
      
      
      
      this.backgroundSetting = new BooleanSetting("Background", true, this);
      this.chestsBooleanSetting = new BooleanSetting("Chests", false, this);
      this.animalsSetting = new MultiBooleanSetting(
         "Entities", this, new KillAuraMapEntry<>("Players", true), new KillAuraMapEntry<>("Monsters", false), new KillAuraMapEntry<>("Animals", false)
      );
      this.solidSetting = new ModeSetting("Color", this, "Distance", "Team", "Solid");
      this.opacitySetting = new NumberSetting("Opacity", 1.0, 0.1, 1.0, 0.01, this);
      this.thicknessSetting = new NumberSetting("Thickness", 2.0, 1.0, 3.0, 0.5, this);
      this.updateState13();
   }
}
