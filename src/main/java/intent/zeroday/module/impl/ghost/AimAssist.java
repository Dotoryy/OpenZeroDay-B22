package intent.zeroday.module.impl.ghost;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.util.AimAssistHelper;
import intent.zeroday.ui.component.GuiZeroGuiZero;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class AimAssist extends Module {
   private transient float mouseSensitivity;
   public static boolean hasGameSettings = false;
   private transient float factor;
   private transient AimAssistHelper aimAssistHelper;
   private transient Entity slowdowncursorsensitivitywhenlookingatplayersEntity;
   transient Random random;

   @Override
   public void onDisable() {
      mc.gameSettings.mouseSensitivity = this.mouseSensitivity;
      hasGameSettings = false;
   }

   @Override
   public void updateState() {
      
      if (this.isEnabled()) {
         Minecraft mcClient = mc;
         if (mcClient.currentScreen == null) {
            Minecraft mcClient2 = mc;
            if (mcClient2.gameSettings.mouseSensitivity != this.mouseSensitivity && !GuiZeroGuiZero.canAcceptString(this.slowdowncursorsensitivitywhenlookingatplayersEntity.getName())) {
               mc.gameSettings.mouseSensitivity = this.mouseSensitivity;
               this.resetState2();
            }

            MovingObjectPosition movingObjectPosition = mc.objectMouseOver;
            if (movingObjectPosition.entityHit != null) {
               MovingObjectPosition movingObjectPosition2 = mc.objectMouseOver;
               if (movingObjectPosition2.typeOfHit == MovingObjectType.ENTITY) {
                  Entity entity2 = mc.objectMouseOver.entityHit;
                  boolean enabled = ZeroDayClient.triggerBotMinecraftHelper.canAcceptEntity(entity2);
                  if (enabled) {
                     this.slowdowncursorsensitivitywhenlookingatplayersEntity = entity2;
                     if (mc.gameSettings.mouseSensitivity != this.factor && !GuiZeroGuiZero.canAcceptString(entity2.getName())) {
                        mc.gameSettings.mouseSensitivity = this.factor;
                     }

                     this.aimAssistHelper.updateState();
                  }
               }
            }
         }
      }
   }

   public AimAssist() {
      super("AimAssist", "Slow down cursor sensitivity when looking at players.", 0, -16711775, Category.GHOST);
      
      
      
      this.slowdowncursorsensitivitywhenlookingatplayersEntity = null;
      this.random = new Random();
      this.aimAssistHelper = new AimAssistHelper();
      this.updateState13();
   }

   @Override
   public void onEnable() {
      this.mouseSensitivity = mc.gameSettings.mouseSensitivity;
      this.factor = this.mouseSensitivity / 3.0F;
      hasGameSettings = true;
   }
}
