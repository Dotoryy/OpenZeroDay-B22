package intent.zeroday.module.impl.ghost;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.combat.Team;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.ui.component.GuiZeroGuiZero;
import intent.zeroday.util.AimbotMinecraftHelper;
import intent.zeroday.util.module.KillAuraEntityUtil;
import intent.zeroday.ui.component.GuiZeroUtil;
import intent.zeroday.util.AimbotMinecraftUtil;
import java.util.Iterator;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemSword;
import net.minecraft.util.MathHelper;

public final class Aimbot extends Module {
   public transient BooleanSetting smoothSetting;
   public transient NumberSetting rangeSetting;
   transient float asmoothcustomizeableaimbotField;
   public transient NumberSetting speedSetting;
   public transient BooleanSetting ignoreNakedsSetting;
   transient float factor;
   public transient BooleanSetting verticalAssistSetting;
   public transient BooleanSetting ignoreMenusSetting;
   public transient BooleanSetting weaponsOnlySetting;
   public transient NumberSetting fOVSetting;
   public static boolean activeState = false;

   public Aimbot() {
      super("Aimbot", "A smooth, customizeable aimbot.", 0, -16711775, Category.GHOST);
      
      
      
      this.asmoothcustomizeableaimbotField = 1.0F;
      this.factor = 1.0E-4F;
      this.rangeSetting = new NumberSetting("Range", 4.0, 1.0, 10.0, 0.1, this);
      this.speedSetting = new NumberSetting("Speed", 18.0, 1.0, 20.0, 0.5, this);
      this.fOVSetting = new NumberSetting("FOV", 40.0, 0.0, 180.0, 1.0, "\u00b0", this);
      this.verticalAssistSetting = new BooleanSetting("Vertical Assist", false, this);
      this.smoothSetting = new BooleanSetting("Smooth", true, this);
      this.ignoreMenusSetting = new BooleanSetting("Ignore Menus", false, this);
      this.ignoreNakedsSetting = new BooleanSetting("Ignore Nakeds", false, this);
      this.weaponsOnlySetting = new BooleanSetting("Weapons Only", false, this);
      this.updateState13();
   }

   public boolean canAcceptEntityPlayer(EntityPlayer player2) {
      return player2.getTotalArmorValue() != 0;
   }

   public float transformAngle(float amountF, float amountF2) {
      return Math.abs(amountF % 360.0F - amountF2 % 360.0F) % 360.0F;
   }

   public boolean canAcceptEntity(Entity entity2) {
      if (!(entity2 instanceof EntityLivingBase)) {
         return false;
      }

      float[] floatValArr = this.resolveAngleArray((EntityLivingBase)entity2);
      float amountF = floatValArr[0];
      float amountF2 = floatValArr[1];
      return this.transformAngle(mc.thePlayer.rotationYaw, amountF) < this.fOVSetting.getValue()
         && this.transformAngle(mc.thePlayer.rotationPitch, amountF2) < this.fOVSetting.getValue();
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   private EntityPlayer resolveEntityPlayer(float amountF) {
      
      
      float amountF2 = amountF;
      EntityPlayer player3 = null;

      for (Object target : mc.theWorld.playerEntities) {
         if (target instanceof EntityPlayer) {
            EntityPlayer player4 = (EntityPlayer)target;
            if (this.canAcceptEntityPlayer2(player4) && player4.ticksExisted > 100 && player4 != mc.thePlayer && player4 != null) {
               AimbotMinecraftUtil.resolveAngleArray(mc.thePlayer, player4);
               float amountF3 = AimbotMinecraftHelper.resolveAngle(player4);
               float amountF4 = AimbotMinecraftHelper.resolveAngle3(player4);
               if (amountF3 <= amountF && amountF4 <= amountF) {
                  float amountF5 = (amountF3 + amountF4) / 2.0F;
                  if (amountF5 <= amountF2) {
                     amountF2 = amountF5;
                     player3 = player4;
                  }
               }
            }
         }
      }

      return player3;
   }

   private boolean canAcceptEntityPlayer2(EntityPlayer player5) {
      
      
      
      return player5 != null
         && player5.isEntityAlive()
         && player5.getDistanceToEntity(mc.thePlayer) <= this.rangeSetting.getValue()
         && player5.ticksExisted > 20
         && !player5.isInvisibleToPlayer(mc.thePlayer);
   }

   @Override
   public void updateState() {
      
      
      
      boolean enabled = this.isEnabled();
         if (enabled) {
            this.setDisplayName(this.getName() + " \u00a77" + GuiZeroUtil.transformDistance(this.speedSetting.getValue(), 1));
            boolean active = this.ignoreMenusSetting.isActive();
            if (active || mc.currentScreen == null) {
               if (this.smoothSetting.isActive()) {
                  EntityPlayer player6 = this.resolveEntityPlayer(180.0F);
                  if (player6 != null) {
                     boolean enabled2 = this.weaponsOnlySetting.isEnabled();
                     if (!enabled2
                        || mc.thePlayer.getHeldItem() != null
                           && (mc.thePlayer.getHeldItem().getItem() instanceof ItemSword || mc.thePlayer.getHeldItem().getItem() instanceof ItemAxe)) {
                        boolean enabled3 = this.ignoreNakedsSetting.isEnabled();
                        if (!enabled3 || player6 instanceof EntityPlayer && this.canAcceptEntityPlayer(player6)) {
                           boolean enabled4 = this.canAcceptEntity(player6);
                           if (enabled4) {
                              boolean enabled5 = mc.thePlayer.canEntityBeSeen(player6);
                              if (enabled5) {
                                 boolean enabled6 = GuiZeroGuiZero.canAcceptString(player6.getName());
                                 if (!enabled6) {
                                    boolean activeState = Team.activeState;
                                    if (!activeState || !KillAuraEntityUtil.canAcceptEntity(player6)) {
                                       AimbotMinecraftUtil.resolveAngleArray(mc.thePlayer, player6);
                                       mc.thePlayer.rotationYaw = (float)(
                                          mc.thePlayer.rotationYaw + AimbotMinecraftHelper.resolveAngle(player6) / (20.0 - this.speedSetting.getValue())
                                       );
                                       this.resetState2();
                                       if (this.verticalAssistSetting.isEnabled()) {
                                          mc.thePlayer.rotationPitch = (float)(
                                             mc.thePlayer.rotationPitch + AimbotMinecraftHelper.resolveAngle3(player6) / (20.0 - this.speedSetting.getValue())
                                          );
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  for (Entity entity3 : mc.theWorld.loadedEntityList) {
                     boolean matchesType = entity3 instanceof EntityPlayer;
                     if (matchesType
                        && !(mc.currentScreen instanceof GuiContainer)
                        && !(mc.currentScreen instanceof GuiChat)
                        && !(mc.currentScreen instanceof GuiScreen)
                        && !(entity3 instanceof EntityPlayerSP)
                        && !mc.thePlayer.isDead
                        && mc.thePlayer.canEntityBeSeen(entity3)
                        && this.canAcceptEntity(entity3)
                        && mc.thePlayer.getDistanceToEntity(entity3) <= this.rangeSetting.getValue()
                        && !entity3.isDead
                        && !GuiZeroGuiZero.canAcceptString(entity3.getName())
                        && (!Team.activeState || !KillAuraEntityUtil.canAcceptEntity(entity3))
                        && (
                           !this.weaponsOnlySetting.isEnabled()
                              || mc.thePlayer.getHeldItem() != null
                                 && (mc.thePlayer.getHeldItem().getItem() instanceof ItemSword || mc.thePlayer.getHeldItem().getItem() instanceof ItemAxe)
                        )
                        && (!this.ignoreNakedsSetting.isEnabled() || entity3 instanceof EntityPlayer && this.canAcceptEntityPlayer((EntityPlayer)entity3))) {
                        this.handleEntity(
                           entity3, (float)(this.asmoothcustomizeableaimbotField / ((20.0 - this.speedSetting.getValue()) / (10.0))), this.factor
                        );
                        this.resetState2();
                     }
                  }
               }
            }
         }
   }

   public void handleEntity(Entity entity4, float amountF, float amountF2) {
      if (entity4 != null) {
         double deltaX = entity4.posX - mc.thePlayer.posX;
         double deltaZ = entity4.posZ - mc.thePlayer.posZ;
         double deltaY;
         if (entity4 instanceof EntityLivingBase) {
            EntityLivingBase living = (EntityLivingBase)entity4;
            deltaY = living.posY + living.getEyeHeight() - (mc.thePlayer.posY + mc.thePlayer.getEyeHeight());
         } else {
            deltaY = (entity4.boundingBox.minY + entity4.boundingBox.maxY) / (2.0) - (mc.thePlayer.posY + mc.thePlayer.getEyeHeight());
         }

         double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
         float amountF3 = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (3.141592653589793)) - 90.0F;
         float amountF4 = (float)(-(Math.atan2(deltaY, amountD) * (180.0) / (3.141592653589793)));
         mc.thePlayer.rotationYaw = this.transformAngle2(mc.thePlayer.rotationYaw, amountF3, amountF);
         if (this.verticalAssistSetting.isEnabled()) {
            mc.thePlayer.rotationPitch = this.transformAngle2(mc.thePlayer.rotationPitch, amountF4, amountF);
         }
      }
   }

   private float transformAngle2(float amountF, float amountF2, float amountF3) {
      float angleDeg = MathHelper.wrapAngleTo180_float(amountF2 - amountF);
      if (angleDeg > amountF3) {
         angleDeg = amountF3;
      }

      if (angleDeg < -amountF3) {
         angleDeg = -amountF3;
      }

      return amountF + angleDeg;
   }

   public float[] resolveAngleArray(Entity entity5) {
      if (entity5 == null) {
         return null;
      }

      double deltaX = entity5.posX - mc.thePlayer.posX;
      double deltaZ = entity5.posZ - mc.thePlayer.posZ;
      double deltaY;
      if (entity5 instanceof EntityLivingBase) {
         EntityLivingBase living2 = (EntityLivingBase)entity5;
         deltaY = living2.posY + living2.getEyeHeight() - (mc.thePlayer.posY + mc.thePlayer.getEyeHeight());
      } else {
         deltaY = (entity5.getEntityBoundingBox().minY + entity5.getEntityBoundingBox().maxY) / (2.0) - (mc.thePlayer.posY + mc.thePlayer.getEyeHeight());
      }

      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (3.141592653589793)) - 90.0F;
      float amountF2 = (float)(-(Math.atan2(deltaY, amountD) * (180.0) / (3.141592653589793)));
      return new float[]{
         mc.thePlayer.rotationYaw + MathHelper.wrapAngleTo180_float(amountF - mc.thePlayer.rotationYaw),
         mc.thePlayer.rotationPitch + MathHelper.wrapAngleTo180_float(amountF2 - mc.thePlayer.rotationPitch)
      };
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
