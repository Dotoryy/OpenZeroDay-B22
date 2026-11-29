package intent.zeroday.module.impl.combat;

import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.ClickPearlMinecraftUtil;
import net.minecraft.block.BlockAir;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C09PacketHeldItemChange;

public final class ClickPearl extends Module {
   public static boolean activeState;
   private transient int hotbarSlot;
   private transient TimerUtil middleClicktothrowenderpearlnomatterwhereinhotbarTimerUtil;

   public ClickPearl() {
      super("ClickPearl", "Middle Click to throw enderpearl, nomatter where in hotbar.", 0, -13638656, Category.COMBAT);
      
      
      
      this.middleClicktothrowenderpearlnomatterwhereinhotbarTimerUtil = new TimerUtil();
      this.updateState13();
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public void onMinecraft(EventMinecraft eventMinecraft) {
      
      
      
      if (this.isEnabled()) {
         EntityPlayerSP player = mc.thePlayer;
         if (player != null) {
            ItemStack stack = mc.thePlayer.inventory.getCurrentItem();
            if (stack != null) {
               if (mc.thePlayer.inventory.getCurrentItem().getItem() != null) {
                  boolean keyDown = mc.gameSettings.keyBindPickBlock.isKeyDown();
                  if (keyDown) {
                     if (ClickPearlMinecraftUtil.transformIndex3(368, 1) != -1) {
                        Minecraft mcClient = mc;
                        if (mcClient.objectMouseOver.getBlockPos() != null) {
                           boolean matchesType = mc.theWorld.getBlockState(mc.objectMouseOver.getBlockPos()).getBlock() instanceof BlockAir;
                           if (matchesType) {
                              boolean timeElapsed = this.middleClicktothrowenderpearlnomatterwhereinhotbarTimerUtil.hasTimeElapsed(500L, true);
                              if (timeElapsed) {
                                 mc.gameSettings.keyBindUseItem.pressed = false;
                                 this.hotbarSlot = mc.thePlayer.inventory.currentItem;
                                 mc.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(ClickPearlMinecraftUtil.transformIndex3(368, 1)));
                                 mc.playerController.sendUseItem(mc.thePlayer, mc.theWorld, mc.thePlayer.inventory.getCurrentItem());
                                 mc.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(this.hotbarSlot));
                                 this.resetState2();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
