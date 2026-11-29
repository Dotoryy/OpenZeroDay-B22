package intent.zeroday.module.impl.ghost;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.CommandManager;
import intent.zeroday.command.impl.ConfigCommand;
import intent.zeroday.command.impl.SelfdestructCommand;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.GuiFalseZeroDevelop;
import java.io.File;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;

public final class SelfDestruct extends Module {
   public static boolean activeState;
   public static File removed;
   public static boolean activeState2;
   public static boolean hasTemporarilyremovetheclientforscreensharesTimerUtil;
   transient TimerUtil temporarilyremovetheclientforscreensharesTimerUtil;
   
   
   

   static {
      activeState = false;
      activeState2 = true;
      removed = GuiFalseZeroDevelop.resolveFile4("Removed");
      hasTemporarilyremovetheclientforscreensharesTimerUtil = false;
   }




   public SelfDestruct() {
      super("SelfDestruct", "Temporarily remove the client for screenshares.", 0, -1113857, Category.GHOST);
      
      
      
      this.temporarilyremovetheclientforscreensharesTimerUtil = new TimerUtil();
      this.active12 = true;
      this.updateState13();
   }

   @Override
   public void updateState() {
      
      boolean enabled = this.isEnabled();
         if (!enabled && !this.temporarilyremovetheclientforscreensharesTimerUtil.hasTimeElapsed(10L, false) && SelfdestructCommand.hasShowGUISetting && activeState2) {
            hasTemporarilyremovetheclientforscreensharesTimerUtil = true;
            activeState2 = false;
         }

         boolean enabled2 = hasTemporarilyremovetheclientforscreensharesTimerUtil;
         if (enabled2 && this.temporarilyremovetheclientforscreensharesTimerUtil.hasTimeElapsed(400L, true)) {
            hasTemporarilyremovetheclientforscreensharesTimerUtil = false;
         }

         boolean enabled3 = this.isEnabled();
         if (enabled3) {
            if (this.temporarilyremovetheclientforscreensharesTimerUtil.hasTimeElapsed(100L, true)) {
               this.toggle();
            }
         }
   }

   

   @Override
   public void onEnable() {
      
      
      activeState = true;
      ConfigCommand.writeString3("LF4Kt7xGH20vB");
      ArrayList list = new ArrayList();
      list.add("true");
      GuiFalseZeroDevelop.writeFile(removed, list, true);
      mc.gameSettings.chatVisibility = EntityPlayer.EnumChatVisibility.FULL;
      ZeroDayClient.updateString(CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "selfdestruct");
   }

   @Override
   public void onDisable() {
      activeState = false;
      this.temporarilyremovetheclientforscreensharesTimerUtil.reset();
   }
}
