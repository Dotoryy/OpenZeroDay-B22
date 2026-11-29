package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;

// $VF: synthetic class
public final class AnticheatCommand$1 extends Thread {
   
   transient AnticheatCommand anticheatCommand;

   @Override
   public void run() {
      

      try {
         sleep(100L);
      } catch (InterruptedException interruptedException) {
      }

      ZeroDayClient.updateString("/aac");
   }

   

   

   AnticheatCommand$1(AnticheatCommand anticheatCommand2) {
      super();
      this.anticheatCommand = anticheatCommand2;
      
   }
}
