package intent.zeroday.module.impl.render;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.audio.ISound;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.util.MovingObjectPosition;
import java.util.Iterator;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.impl.EventRenderWorld;
import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.event.impl.EventMouseClick;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.ESPEnumFacingUtil;
import intent.zeroday.util.WaypointsMibbitHelper;
import java.awt.Color;
import java.util.List;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.opengl.GL11;
import intent.zeroday.ui.component.GuiZeroGuiZero;

public final class Waypoints extends Module {
   public transient BooleanSetting friendsOnlySetting;
   public transient List<Waypoints$Vec3Entry> pingpointsofinterestforyouandyourteamList;
   public static boolean hasTimerUtil;
   public transient BooleanSetting soundsSetting;
   transient int timerUtil2;
   public static boolean hasZCoord;
   
   public static boolean activeState;
   public transient TimerUtil timerUtil;
   public static boolean activeState2;
   
   public static WaypointsMibbitHelper waypointsMibbitHelper;
   public transient NumberSetting widthSetting;
   

   @Override
   public void onEnable() {
      
      activeState2 = true;
      if (NameTags.activeState3) {
         ZeroDayClient.computeObjectFromClass(NameTags.class).toggle();
         ZeroDayClient.computeObjectFromClass(NameTags.class).toggle();
      }
   }

   public void onMouseClick(EventMouseClick eventMouseClick) {
      if (this.timerUtil2 == 0) {
         this.timerUtil.reset();
      }

      if (this.timerUtil.hasTimeElapsed(250L, true)) {
         this.timerUtil2 = 0;
      }

      this.timerUtil2++;
      if (this.timerUtil2 >= 2) {
         hasTimerUtil = true;
         activeState = true;
         this.timerUtil2 = 0;
      }
   }

   static {
      activeState2 = false;
      waypointsMibbitHelper = new WaypointsMibbitHelper(mc.getSession().getUsername());
   }




   @Override
   public void onMinecraft2(EventMinecraft eventMinecraft) {
      if (mc.thePlayer != null) {
         for (Waypoints$Vec3Entry vec3Entry3 : this.pingpointsofinterestforyouandyourteamList) {
            vec3Entry3.animationTimer.interpolate(1.0F, 2.0F);
         }
      }
   }

   

   public boolean canAcceptVec3(Vec3 vec, double amountD) {
      double amountD2 = KillAura.transformAngle(mc.thePlayer.rotationYaw, ESPEnumFacingUtil.resolveAngleArray7(new BlockPos(vec))[0]);
      double amountD3;
      return amountD2 > 0.0 && amountD2 < amountD || -(amountD3 = amountD * (0.5)) < amountD2 && amountD2 < 0.0;
   }

   @Override
   public void renderOverlay() {
      
      if (this.isEnabled()) {
         if (this.timerUtil.hasTimeElapsed(250L, true) && this.timerUtil2 == 1) {
            hasTimerUtil = false;
            activeState = true;
            this.timerUtil2 = 0;
         }

         if (hasZCoord && mc.objectMouseOver != null && mc.objectMouseOver.typeOfHit != null && mc.objectMouseOver.typeOfHit == MovingObjectType.BLOCK) {
            java.util.ArrayList list = new java.util.ArrayList();
            Waypoints$Vec3Entry vec3Entry4 = new Waypoints$Vec3Entry(
               mc.objectMouseOver.getBlockPos().getX() + 0.5F,
               mc.objectMouseOver.getBlockPos().getY(),
               mc.objectMouseOver.getBlockPos().getZ() + 0.5F,
               hasTimerUtil ? 2 : 0,
               mc.getSession().getUsername()
            );
            int value = hasTimerUtil ? 2 : 1;
            boolean enabled = false;

            for (Waypoints$Vec3Entry vec3Entry5 : this.pingpointsofinterestforyouandyourteamList) {
               if (vec3Entry5 != vec3Entry4
                  && Math.abs(vec3Entry4.vec3.xCoord - vec3Entry5.vec3.xCoord) < 3.0
                  && Math.abs(vec3Entry4.vec3.zCoord - vec3Entry5.vec3.zCoord) < 3.0) {
                  list.add(vec3Entry5);
                  enabled = true;
                  this.updateString("REMOVE " + value + " " + vec3Entry5.vec3.xCoord + ":" + vec3Entry5.vec3.yCoord + ":" + vec3Entry5.vec3.zCoord);
               }
            }

            this.pingpointsofinterestforyouandyourteamList.removeAll(list);
            if (!enabled) {
               this.pingpointsofinterestforyouandyourteamList.add(vec3Entry4);
               this.updateIndex(hasTimerUtil ? 2 : 1);
               this.updateString("ADD " + value + " " + vec3Entry4.vec3.xCoord + ":" + vec3Entry4.vec3.yCoord + ":" + vec3Entry4.vec3.zCoord);
            }
         }

         hasZCoord = false;
      }
   }

   @Override
   public void updateState() {
      if (this.isEnabled()) {
         ;
      }
   }

   public void handleString(String str, String str2, String str3, String str4, String str5) {
        block15: {
            if (str2.length() < 2 || str5.length() > 120) {
                return;
            }
            if (this.friendsOnlySetting.isActive() && !GuiZeroGuiZero.canAcceptString((String)str2.substring(1))) {
                return;
            }
            String[] stringArray = str5.split(" ");
            if (stringArray.length != 3) break block15;
            String str6 = stringArray[0];
            String str7 = stringArray[1];
            String str8 = stringArray[2];
            String[] stringArray2 = str8.split(":");
            if (stringArray2.length != 3) break block15;
            String str9 = stringArray2[0];
            String str10 = stringArray2[1];
            String str11 = stringArray2[2];
            try {
                double amountD = Double.parseDouble(str9);
                double amountD2 = Double.parseDouble(str10);
                double amountD3 = Double.parseDouble(str11);
                int value = Integer.parseInt(str7);
                switch (str6) {
                    case "ADD": {
                        this.updateIndex(value == 2 ? 2 : 1);
                        this.pingpointsofinterestforyouandyourteamList.add(new Waypoints$Vec3Entry(amountD, amountD2, amountD3, value == 2 ? 2 : 0, str2.substring(1)));
                        break;
                    }
                    case "REMOVE": {
                        ArrayList<Waypoints$Vec3Entry> list = new ArrayList<Waypoints$Vec3Entry>();
                        Waypoints$Vec3Entry vec3Entry = new Waypoints$Vec3Entry(amountD, amountD2, amountD3, value == 2 ? 2 : 0, str2.substring(1));
                        for (Waypoints$Vec3Entry vec3Entry2 : this.pingpointsofinterestforyouandyourteamList) {
                            if (vec3Entry2 == vec3Entry || !(Math.abs(vec3Entry.vec3.xCoord - vec3Entry2.vec3.xCoord) < 3.0) || !(Math.abs(vec3Entry.vec3.zCoord - vec3Entry2.vec3.zCoord) < 3.0)) continue;
                            list.add(vec3Entry2);
                        }
                        this.pingpointsofinterestforyouandyourteamList.removeAll(list);
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {}
        }
    }

   public static final float transformAngle(float amountF, float amountF2) {
      float amountF3 = Math.abs(amountF2 - amountF) % 360.0F;
      return amountF3 > 180.0F ? 360.0F - amountF3 : amountF3;
   }

   public void updateIndex(int value) {
      
      
      
      if (this.soundsSetting.isActive()) {
         mc.getSoundHandler().playSound(PositionedSoundRecord.create(new ResourceLocation(value == 1 ? "gui.ping" : "gui.enemy"), 1.0F));
      }
   }

   public void onRenderWorld(EventRenderWorld eventRenderWorld) {
      

      for (Waypoints$Vec3Entry vec3Entry6 : this.pingpointsofinterestforyouandyourteamList) {
         if (this.canAcceptWaypointsVec3Entry(vec3Entry6)) {
            this.renderWaypointsVec3Entry(vec3Entry6);
         }
      }
   }

   public void updateString(String str) {
   }

   public boolean canAcceptWaypointsVec3Entry(Waypoints$Vec3Entry vec3Entry7) {
      return mc.gameSettings.thirdPersonView != 0 || this.canAcceptVec3(vec3Entry7.vec3, mc.gameSettings.fovSetting);
   }

   public Waypoints() {
      super("Waypoints", "Ping points of interest for you and your team.", 0, -597760, Category.RENDER);
      
      
      
      this.pingpointsofinterestforyouandyourteamList = new java.util.ArrayList<>();
      this.friendsOnlySetting = new BooleanSetting("Friends Only", false, this);
      this.soundsSetting = new BooleanSetting("Sounds", true, this);
      this.widthSetting = new NumberSetting("Width", 50.0, 20.0, 100.0, 10.0, this);
      this.timerUtil = new TimerUtil();
      this.updateState13();
   }

   public void renderWaypointsVec3Entry(Waypoints$Vec3Entry vec3Entry8) {
      
      
      
      
      
      double amountD = vec3Entry8.vec3.xCoord - RenderManager.renderPosX;
      double amountD2 = vec3Entry8.vec3.yCoord - mc.thePlayer.getEyeHeight() - (1.0) - RenderManager.renderPosY;
      double amountD3 = vec3Entry8.vec3.zCoord - RenderManager.renderPosZ;
      GL11.glPushMatrix();
      float amountF = mc.thePlayer.computeFloatFromDouble(vec3Entry8.vec3.xCoord, vec3Entry8.vec3.yCoord, vec3Entry8.vec3.zCoord);
      float amountF2 = 0.02672F;
      float amountF3 = 0.15F;
      double amountD4 = 6.0;
      float amountF4 = (float)(amountF <= amountD4 ? amountD4 * amountF3 : amountF * amountF3);
      amountF2 *= amountF4;
      GL11.glTranslated(amountD, amountD2 + (2.5) + (0.3) - (0.5), amountD3);
      GL11.glNormal3f(0.0F, 1.0F, 0.0F);
      if (mc.gameSettings.thirdPersonView == 2) {
         GL11.glRotatef(-RenderManager.playerViewX, 1.0F, 0.0F, 0.0F);
      } else {
         GlStateManager.rotate(-mc.thePlayer.rotationYaw, 0.0F, 1.0F, 0.0F);
      }

      GL11.glScalef((float)(-amountF2 * (1.5) / (2.0)), (float)(-amountF2 * (1.5) / (2.0)), (float)(amountF2 * (1.5)) / 2.0F);
      GlStateManager.disableLighting();
      GlStateManager.depthMask(false);
      GL11.glDisable(2929);
      float amountF5 = vec3Entry8.animationTimer.getOutput() * (1.0F + Math.max(-1.0F, Math.min(0.0F, (amountF - 3.0F - 6.0F) / 6.0F)));
      int value = (int)(vec3Entry8.animationTimer.getOutput() * 190.0F);
      Color color2 = new Color(0, 100, 255, 0);
      Color color3 = new Color(0, 120, 255, value);
      Color color4 = new Color(0, 150, 255, 0);
      Color color5 = new Color(0, 150, 255, value);
      if (vec3Entry8.count == 1) {
         color2 = new Color(0, 255, 50, 0);
         color3 = new Color(0, 255, 60, value);
         color4 = new Color(0, 255, 75, 0);
         color5 = new Color(0, 255, 75, value);
      }

      if (vec3Entry8.count == 0) {
         color2 = new Color(0, 100, 255, 0);
         color3 = new Color(0, 120, 255, value);
         color4 = new Color(0, 150, 255, 0);
         color5 = new Color(0, 150, 255, value);
      }

      if (vec3Entry8.count == 2) {
         color2 = new Color(255, 0, 0, 0);
         color3 = new Color(255, 0, 0, 0);
         color4 = new Color(255, 0, 0, 0);
         color5 = new Color(255, 0, 0, value % 50 + 150);
      }

      net.minecraft.client.gui.Gui.gui
         .processDouble8(
            -this.widthSetting.getValue(),
            (-5000.0),
            0.0,
            -20 - (190 - value),
            color2.getRGB(),
            color3.getRGB(),
            color4.getRGB(),
            color5.getRGB()
         );
      net.minecraft.client.gui.Gui.gui
         .processDouble8(
            0.0,
            (-5000.0),
            this.widthSetting.getValue(),
            -20 - (190 - value),
            color3.getRGB(),
            color2.getRGB(),
            color5.getRGB(),
            color4.getRGB()
         );
      if (amountF > 2.0F) {
         int rgbColor = new Color(0.0F, 0.0F, 0.0F, amountF5).getRGB();
         int rgbColor2 = new Color(1.0F, 1.0F, 1.0F, amountF5).getRGB();
         GlStateManager.rotate(-mc.thePlayer.rotationPitch, 1.0F, 0.0F, 0.0F);
         FontManager.customFontRenderer7.resolveAngle5(vec3Entry8.nameText, 1.0F, -84 - (190 - value), rgbColor);
         FontManager.customFontRenderer7.resolveAngle5(vec3Entry8.nameText, 0.0F, -85 - (190 - value), rgbColor2);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         FontManager.customFontRenderer24.resolveAngle5(vec3Entry8.getString(), 1.0F, -59 - (190 - value), rgbColor);
         FontManager.customFontRenderer24.resolveAngle5(vec3Entry8.getString(), 0.0F, -60 - (190 - value), rgbColor2);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         FontManager.customFontRenderer24.resolveAngle5((int)amountF + " blocks away", 1.0F, -39 - (190 - value), rgbColor);
         FontManager.customFontRenderer24.resolveAngle5((int)amountF + " blocks away", 0.0F, -40 - (190 - value), rgbColor2);
         GlStateManager.rotate(mc.thePlayer.rotationPitch, 1.0F, 0.0F, 0.0F);
      }

      GL11.glEnable(2929);
      GlStateManager.depthMask(true);
      GlStateManager.enableLighting();
      GL11.glPopMatrix();
   }

   @Override
   public void onDisable() {
      
      
      activeState2 = false;
      if (waypointsMibbitHelper.isActive()) {
         waypointsMibbitHelper.updateState7();
      }
   }
}
