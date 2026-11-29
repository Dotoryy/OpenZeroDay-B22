package intent.zeroday.auth.model;

import net.minecraft.client.Minecraft;

public final class AltAuthWorkerThread extends Thread {
   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void run() {
      
      

      while (true) {
         for (; Minecraft.getMinecraft().running; GuiApiAltsUtil.updateState()) {
            try {
               Thread.sleep(30000L);
            } catch (InterruptedException interruptedException) {
               interruptedException.printStackTrace();
            }
         }

         return;

         
      }
   }
}
