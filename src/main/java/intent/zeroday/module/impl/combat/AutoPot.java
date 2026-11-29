package intent.zeroday.module.impl.combat;

import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.TimerUtil;
import java.util.List;
import java.util.Random;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C03PacketPlayer.C05PacketPlayerLook;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.MovementInput;

public final class AutoPot extends Module {
   public transient NumberSetting healthCutoffSetting;
   public static boolean activeState = false;
   public transient TimerUtil timerUtil;

   public void onMotion(EventMotion eventMotion) {
      
      
      
      
      
      
      
      if (eventMotion.getState() != EventState.POST) {
         this.setDisplayName("AutoPot \u00a77" + this.getIndex());
         if (!mc.thePlayer.isUsingItem()) {
            if (mc.thePlayer.onGround) {
               if (!mc.thePlayer.capabilities.isCreativeMode) {
                  if (this.timerUtil.hasTimeElapsed(500L, false)) {
                     for (Slot slot : mc.thePlayer.inventoryContainer.inventorySlots) {
                        if (slot.getHasStack()) {
                           ItemStack stack = slot.getStack();
                           if (stack.getItem() != null && stack.getItem() instanceof ItemPotion && slot.slotNumber >= 36) {
                              ItemPotion itemPotion = (ItemPotion)stack.getItem();
                              List list = itemPotion.getEffects(stack);
                              boolean enabled = false;
                              boolean enabled2 = false;
                              boolean enabled3 = false;
                              boolean enabled4 = false;
                              boolean enabled5 = false;
                              boolean splash = ItemPotion.isSplash(stack.getMetadata());
                              if (splash) {
                                 for (PotionEffect potionEffect : (java.lang.Iterable<net.minecraft.potion.PotionEffect>) (java.lang.Iterable<?>) (list)) {
                                    enabled = mc.thePlayer.getHealth() <= this.healthCutoffSetting.getValue() && potionEffect.getPotionID() == Potion.heal.getId();
                                    enabled2 = !mc.thePlayer.isPotionActive(Potion.regeneration) && potionEffect.getPotionID() == Potion.regeneration.getId();
                                    enabled3 = !mc.thePlayer.isPotionActive(Potion.moveSpeed) && potionEffect.getPotionID() == Potion.moveSpeed.getId();
                                    enabled4 = !mc.thePlayer.isPotionActive(Potion.jump) && potionEffect.getPotionID() == Potion.jump.getId();
                                    enabled5 = !mc.thePlayer.isPotionActive(Potion.damageBoost) && potionEffect.getPotionID() == Potion.damageBoost.getId();
                                 }

                                 if (enabled || enabled2 || enabled3 || enabled4 || enabled5) {
                                    int hotbarSlot = mc.thePlayer.inventory.currentItem;
                                    mc.thePlayer
                                       .sendQueue
                                       .addToSendQueue(
                                          new C05PacketPlayerLook(
                                             eventMotion.getYaw(),
                                             MovementInput.moveForward > 0.0F ? 80.0F + new Random().nextFloat() : 90.0F - new Random().nextFloat(),
                                             eventMotion.isOnGround()
                                          )
                                       );
                                    mc.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(slot.slotNumber - 36));
                                    mc.playerController.updateController();
                                    mc.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(slot.getStack()));
                                    mc.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(hotbarSlot));
                                    mc.thePlayer.sendQueue.addToSendQueue(new C05PacketPlayerLook(eventMotion.getYaw(), eventMotion.getPitch(), eventMotion.isOnGround()));
                                    this.timerUtil.reset();
                                    this.resetState2();
                                    return;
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

   @Override
   public void onEnable() {
      activeState = true;
      this.timerUtil.reset();
   }

   public AutoPot() {
      super("AutoPot", "Automatically deploy healing potions when needed.", 0, -1113857, Category.COMBAT);
      
      
      
      this.healthCutoffSetting = new NumberSetting("Health Cutoff", 10.0, 1.0, 20.0, 1.0, this);
      this.timerUtil = new TimerUtil();
      this.updateModuleStateTypeArray(Module$StateType.NCP, Module$StateType.WATCHDOG);
      this.updateState13();
   }

   public int getIndex() {
      
      
      int value = 0;

      for (Slot slot2 : mc.thePlayer.inventoryContainer.inventorySlots) {
         if (slot2.getHasStack()) {
            ItemStack stack2 = slot2.getStack();
            if (stack2.getItem() != null && stack2.getItem() instanceof ItemPotion && slot2.slotNumber >= 36) {
               ItemPotion itemPotion2 = (ItemPotion)stack2.getItem();
               List list2 = itemPotion2.getEffects(stack2);
               boolean enabled = false;
               boolean enabled2 = false;
               boolean enabled3 = false;
               boolean enabled4 = false;
               boolean enabled5 = false;
               boolean splash = ItemPotion.isSplash(stack2.getMetadata());
               if (splash) {
                  for (PotionEffect potionEffect2 : (java.lang.Iterable<net.minecraft.potion.PotionEffect>) (java.lang.Iterable<?>) (list2)) {
                     enabled = potionEffect2.getPotionID() == Potion.heal.getId();
                     enabled2 = potionEffect2.getPotionID() == Potion.regeneration.getId();
                     enabled3 = potionEffect2.getPotionID() == Potion.moveSpeed.getId();
                     enabled4 = potionEffect2.getPotionID() == Potion.jump.getId();
                     enabled5 = potionEffect2.getPotionID() == Potion.damageBoost.getId();
                  }

                  if (enabled || enabled2 || enabled3 || enabled4 || enabled5) {
                     value += stack2.stackSize;
                  }
               }
            }
         }
      }

      return value;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
