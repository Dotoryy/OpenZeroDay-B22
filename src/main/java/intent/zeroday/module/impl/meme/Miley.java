package intent.zeroday.module.impl.meme;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.util.TimerUtil;
import java.util.Random;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0BPacketEntityAction.Action;

public final class Miley extends Module {
   transient Random random;
   private transient TimerUtil twerkserversideTimerUtil;
   public static boolean activeState = false;

   public Miley() {
      super("Miley", "Twerk server side.", 0, -37376, Category.MEME);
      
      
      
      this.twerkserversideTimerUtil = new TimerUtil();
      this.random = new Random();
      this.updateModuleStateTypeArray(Module$StateType.NCP);
      this.updateState13();
   }

   @Override
   public void updateState() {
      
      boolean timeElapsed = this.twerkserversideTimerUtil.hasTimeElapsed(200L, true);
         if (timeElapsed) {
            boolean enabled = this.isEnabled();
            if (!enabled) {
               return;
            }

            mc.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(mc.thePlayer, Action.START_SNEAKING));
            this.resetState2();
            if (this.random.nextFloat() < 0.5) {
               mc.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(mc.thePlayer, Action.STOP_SNEAKING));
            }
         }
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
