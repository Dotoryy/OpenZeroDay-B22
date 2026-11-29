package intent.zeroday.module.impl.player;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.impl.EventEnumFacingDispatch;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.ui.component.GuiZeroCustomUtil;

public final class MLG extends Module {
   private transient boolean onGround;
   public static boolean activeState = false;

   public MLG() {
      super("MLG", "Automatically flawlessly water bucket.", 0, -13638656, Category.PLAYER);
      
      
      
      this.updateState13();
   }

   @Override
   public void onEnable() {
      
      activeState = true;
      if (!ZeroDayClient.autoEatBlockHelper.isActive13()) {
         GuiZeroCustomUtil.handleString(
            "Module Warning", "Water bucket not detected, MLG will not work without water bucket in hotbar", 2000L, GuiZeroModeType.IMPORTANT
         );
      }
   }

   public void updateState2() {
      
      
      
      if (!this.onGround && mc.thePlayer.fallDistance > 5.0F && !mc.thePlayer.onGround && ZeroDayClient.autoEatBlockHelper.isActive13()) {
         mc.thePlayer.rotationPitch = mc.thePlayer.moveForward > 0.0F ? 80 : 90;
         ZeroDayClient.autoEatBlockHelper.updateIndex(ZeroDayClient.autoEatBlockHelper.getIndex9());
         mc.playerController.sendUseItem(mc.thePlayer, mc.theWorld, mc.thePlayer.inventory.getCurrentItem());
         this.resetState2();
      } else if (mc.thePlayer.onGround) {
         this.onGround = false;
      }
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void updateState() {
      
      
      if (this.isEnabled()) {
         this.updateState2();
         super.updateState();
      }
   }

   public void onEnumFacingDispatch(EventEnumFacingDispatch eventEnumFacingDispatch) {
      this.onGround = true;
   }
}
