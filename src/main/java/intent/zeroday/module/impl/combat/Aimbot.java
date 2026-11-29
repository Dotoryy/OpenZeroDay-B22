package intent.zeroday.module.impl.combat;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.module.SpeedEntityLivingBase;
import intent.zeroday.ui.component.GuiZeroGuiZero;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.entity.Entity;

public final class Aimbot extends Module {
   private transient TimerUtil aimatotherplayersautomaticallyTimerUtil;
   public static boolean activeState = false;
   public transient NumberSetting rangeSetting;

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void updateState() {
      
      
      
      if (this.isEnabled()) {
         for (Object target : Minecraft.getMinecraft().theWorld.loadedEntityList) {
            if (target instanceof EntityOtherPlayerMP) {
               Entity entity2 = (Entity)target;
               String unformattedText = mc.thePlayer.getDisplayName().getUnformattedText();
               String replace = unformattedText.replace(mc.thePlayer.getName(), "");
               String unformattedText2 = entity2.getDisplayName().getUnformattedText();
               String replace2 = unformattedText2.replace(entity2.getName(), "");
               EntityOtherPlayerMP entityOtherPlayerMP;
               if (target instanceof EntityOtherPlayerMP
                  && activeState
                  && (entityOtherPlayerMP = (EntityOtherPlayerMP)target).getName() != mc.thePlayer.getName()
                  && Minecraft.getMinecraft().thePlayer.getDistanceToEntity(entity2) <= this.rangeSetting.getValue()
                  && !GuiZeroGuiZero.canAcceptString(entityOtherPlayerMP.getName())
                  && (!Team.activeState || replace == "" || !replace.equalsIgnoreCase(replace2))) {
                  if (this.aimatotherplayersautomaticallyTimerUtil.hasTimeElapsed(20L, true) && entityOtherPlayerMP.canEntityBeSeen(mc.thePlayer)) {
                     SpeedEntityLivingBase.updateEntityLivingBase(entityOtherPlayerMP);
                     this.resetState2();
                  }
                  break;
               }
            }
         }
      }
   }

   public Aimbot() {
      super("Aimbot", "Aim at other players automatically.", 0, -1113857, Category.COMBAT);
      
      
      
      this.aimatotherplayersautomaticallyTimerUtil = new TimerUtil();
      this.rangeSetting = new NumberSetting("Range", 5.0, 1.0, 7.0, 0.1, this);
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
