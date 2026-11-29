package intent.zeroday.module.impl.combat;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;

public final class Team extends Module {
   public static boolean activeState = false;

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   public Team() {
      super("Team", "KillAura and other hacks won't attack teammates.", 0, -1113857, Category.COMBAT);
      
      
      
      this.updateState13();
   }
}
