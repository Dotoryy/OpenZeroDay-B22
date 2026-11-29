package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;

// $VF: synthetic class
public final class AnticheatCommand$2 extends Thread {
   
   transient AnticheatCommand anticheatCommand;

   AnticheatCommand$2(AnticheatCommand anticheatCommand2) {
      super();
      this.anticheatCommand = anticheatCommand2;
      
   }

   

   @Override
   public void run() {
      

      try {
         sleep(300L);
      } catch (InterruptedException interruptedException) {
      }

      ZeroDayClient.updateString("/spartan");
   }

   
}
