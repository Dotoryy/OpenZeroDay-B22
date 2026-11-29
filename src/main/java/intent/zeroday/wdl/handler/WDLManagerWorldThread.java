package intent.zeroday.wdl.handler;

import intent.zeroday.wdl.WDLManager;

public final class WDLManagerWorldThread extends Thread {
   

   

   public WDLManagerWorldThread(String str) {
      super(str);
   }

   @Override
   public void run() {
      
      
      

      try {
         WDLManager.updateState6();
         WDLManager.activeState = false;
         WDLManager.updateState4();
      } catch (Throwable err) {
         WDLManager.handleThrowable(err, "World Downloader Mod: Saving world");
      }
   }

   
}
