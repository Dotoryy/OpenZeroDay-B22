package intent.zeroday.module.impl.zerodays;

// $VF: synthetic class
public final class Inv$1 extends Thread {
   transient Inv inv;

   @Override
   public void run() {
      

      try {
         Inv.getMc().playerController.windowClick(0, 1, 0, 1, Inv.getMc().thePlayer);
         this.inv.resetState2();
         Thread.sleep(100L);
         Inv.getMc().playerController.windowClick(0, 1, 0, 1, Inv.getMc().thePlayer);
         this.inv.resetState2();
      } catch (Exception ex) {
      }
   }

   Inv$1(Inv inv2, String str) {
      super(str);
      this.inv = inv2;
      
   }
}
