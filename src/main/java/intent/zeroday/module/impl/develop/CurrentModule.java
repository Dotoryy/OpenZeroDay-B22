package intent.zeroday.module.impl.develop;

import com.google.common.collect.Lists;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.ui.component.GuiZeroGroundHelper;
import intent.zeroday.ui.component.GuiZeroJumpUtil;
import intent.zeroday.util.EntityExt;
import intent.zeroday.ui.component.GuiZeroSpeedHelper;
import intent.zeroday.ui.component.GuiZeroMotionHelper;
import intent.zeroday.util.VertexFormatElementExt;
import intent.zeroday.ui.component.GuiZeroTimerHelper;
import intent.zeroday.ui.component.GuiZeroKeybindHelper;
import intent.zeroday.ui.component.GuiZeroClientUtil;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.ui.component.GuiZeroMinecraftHelper;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.Timer;

public final class CurrentModule extends Module {
   public static boolean activeState = false;
   public transient List<GuiZeroClientUtil> testthemoduleselectedinZeroDevelopList;

   public void onMotion(EventMotion eventMotion) {
      
      
      if (eventMotion.getState() == EventState.PRE) {
         if (ZeroDayClient.guiZeroDevelopManager.guiZeroHelperHandler != null) {
            for (GuiZeroClientUtil guiZeroClientUtil : ZeroDayClient.guiZeroDevelopManager.guiZeroHelperHandler.copyOnWriteArrayList) {
               boolean enabled = true;

               for (GuiZeroMinecraftHelper guiZeroMinecraftHelper : guiZeroClientUtil.copyOnWriteArrayList) {
                  if (!guiZeroMinecraftHelper.isActive2()) {
                     enabled = false;
                  }
               }

               if (guiZeroClientUtil.expanded ? !enabled : enabled) {
                  if (guiZeroClientUtil instanceof GuiZeroMotionHelper) {
                     if (((GuiZeroMotionHelper)guiZeroClientUtil).getDistance3() != 0.0) {
                        mc.thePlayer.motionX = ((GuiZeroMotionHelper)guiZeroClientUtil).getDistance3();
                     }

                     mc.thePlayer.motionY = ((GuiZeroMotionHelper)guiZeroClientUtil).getDistance();
                     if (((GuiZeroMotionHelper)guiZeroClientUtil).getDistance2() != 0.0) {
                        mc.thePlayer.motionZ = ((GuiZeroMotionHelper)guiZeroClientUtil).getDistance2();
                     }
                  }

                  if (guiZeroClientUtil instanceof GuiZeroJumpUtil) {
                     mc.thePlayer.jump();
                  }

                  if (guiZeroClientUtil instanceof GuiZeroSpeedHelper) {
                     mc.thePlayer.setSpeed((float)((GuiZeroSpeedHelper)guiZeroClientUtil).getDistance());
                  }

                  if (guiZeroClientUtil instanceof GuiZeroGroundHelper) {
                     eventMotion.setOnGround(((GuiZeroGroundHelper)guiZeroClientUtil).isActive());
                  }

                  if (guiZeroClientUtil instanceof GuiZeroTimerHelper) {
                     Timer.timerSpeed = (float)((GuiZeroTimerHelper)guiZeroClientUtil).getDistance();
                  }

                  if (guiZeroClientUtil instanceof VertexFormatElementExt) {
                     mc.thePlayer
                        .setPosition(
                           mc.thePlayer.posX + ((VertexFormatElementExt)guiZeroClientUtil).getDistance(),
                           mc.thePlayer.posY + ((VertexFormatElementExt)guiZeroClientUtil).getDistance2(),
                           mc.thePlayer.posZ + ((VertexFormatElementExt)guiZeroClientUtil).getDistance3()
                        );
                  }

                  if (guiZeroClientUtil instanceof EntityExt) {
                     mc.thePlayer.rotationYaw = (float)((EntityExt)guiZeroClientUtil).getDistance();
                     mc.thePlayer.rotationPitch = (float)((EntityExt)guiZeroClientUtil).getDistance2();
                  }
               }
            }
         }
      }
   }

   @Override
   public void onEnable() {
      
      
      activeState = true;
      if (ZeroDayClient.guiZeroDevelopManager.guiZeroHelperHandler == null) {
         GuiZeroCustomUtil.handleString("ZeroDevelop", "Select a module in the studio before toggling this", 2000L, GuiZeroModeType.DEVELOP);
         this.toggle();
      }
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void updateState() {
      
      if (this.isEnabled()) {
         if (ZeroDayClient.guiZeroDevelopManager.guiZeroHelperHandler != null) {
            for (GuiZeroClientUtil guiZeroClientUtil2 : ZeroDayClient.guiZeroDevelopManager.guiZeroHelperHandler.copyOnWriteArrayList) {
               boolean enabled = true;

               for (GuiZeroMinecraftHelper guiZeroMinecraftHelper2 : guiZeroClientUtil2.copyOnWriteArrayList) {
                  if (!guiZeroMinecraftHelper2.isActive2()) {
                     enabled = false;
                  }
               }

               if (enabled && guiZeroClientUtil2 instanceof GuiZeroKeybindHelper) {
                  ArrayList list = new ArrayList<>(Arrays.asList(mc.gameSettings.keyBindings));
                  if (((GuiZeroKeybindHelper)guiZeroClientUtil2).getIndex() >= 0
                     && ((GuiZeroKeybindHelper)guiZeroClientUtil2).getIndex() < Minecraft.getMinecraft().gameSettings.keyBindings.length
                     && new ArrayList<>(Arrays.asList(Minecraft.getMinecraft().gameSettings.keyBindings)).get(((GuiZeroKeybindHelper)guiZeroClientUtil2).getIndex()) != null) {
                     KeyBinding keyBinding = new ArrayList<>(Arrays.asList(Minecraft.getMinecraft().gameSettings.keyBindings)).get(((GuiZeroKeybindHelper)guiZeroClientUtil2).getIndex());
                     if (!keyBinding.getKeyDescription().equals("Zoom")) {
                        for (KeyBinding keyBinding2 : (java.lang.Iterable<net.minecraft.client.settings.KeyBinding>) (java.lang.Iterable<?>) (list)) {
                           if (list.indexOf(keyBinding2) == ((GuiZeroKeybindHelper)guiZeroClientUtil2).getIndex()) {
                              keyBinding2.pressed = ((GuiZeroKeybindHelper)guiZeroClientUtil2).isActive();
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public CurrentModule() {
      super("CurrentModule", "Test the module selected in ZeroDevelop.", 0, -1113857, Category.DEVELOP);
      
      
      
      this.testthemoduleselectedinZeroDevelopList = Lists.newArrayList();
      this.updateState13();
   }
}
