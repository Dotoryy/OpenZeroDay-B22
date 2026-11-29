package intent.zeroday.module.impl.zerodays;

import intent.zeroday.event.impl.EventMcDisplayGui;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.network.play.client.C0DPacketCloseWindow;

public final class Inv extends Module {
   public static boolean activeState = true;
   public static boolean activeState2 = false;

   public static final boolean isActive() {
      return false;
   }

   static final Minecraft getMc() {
      return mc;
   }

   @Override
   public void onDisable() {
      
      activeState2 = false;
      super.onDisable();
   }

   @Override
   public void onEnable() {
      activeState2 = true;
   }

   public void onMcDisplayGui(EventMcDisplayGui eventMcDisplayGui) {
      if (eventMcDisplayGui.getGuiScreen() instanceof GuiInventory) {
         new Inv$1(this, "boi").start();
      }
   }

   public void onPacket(EventPacket eventPacket) {
      
      EventPacket eventPacket2 = eventPacket;
      if (!(eventPacket.getPacket() instanceof C0DPacketCloseWindow)) {
            return;
         }

         eventPacket2 = eventPacket;

      eventPacket2.setCancelled(true);
   }

   public Inv() {
      super("Inv+", "Store items in the crafting area of your inventory.", 0, -16640, Category.ZERODAYS);
      
      
      
      this.updateModuleStateTypeArray(Module$StateType.NCP);
      this.updateState13();
   }
}
