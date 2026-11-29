package intent.zeroday.util;

import intent.zeroday.module.impl.player.Zero;
import java.util.Scanner;

public final class OccuredThread extends Thread {
   public transient HttpPipelineReceiverExt httpPipelineReceiverExt;
   private transient String nameText;

   public OccuredThread(HttpPipelineReceiverExt httpPipelineReceiverExt2, String str, String nameText) {
      super(str);
      this.httpPipelineReceiverExt = httpPipelineReceiverExt2;
      this.nameText = nameText;
      
   }

   @Override
   public void run() {
      
      
      
      if (Zero.hasAizasyboti4mmX9wdnzijieyeu21oHttpPipelineReceiverExt) {
            Scanner scanner = HttpPipelineReceiverExt.resolveScanner(this.httpPipelineReceiverExt, this.nameText);
            Scanner scanner2 = scanner;
            if (scanner2 == null) {
               System.out.println("Error has occured");
               return;
            }

            while (scanner.hasNext()) {
               Scanner scanner3 = scanner;
               String nextLine;
               if ((nextLine = scanner3.nextLine()) == null) {
                  break;
               }

               if (nextLine.length() > 17) {
                  ZeroHelper zeroHelper = new ZeroHelper();
                  HttpPipelineReceiverExt.handleHttpPipelineReceiverExt2(this.httpPipelineReceiverExt, nextLine, zeroHelper);
                  HttpPipelineReceiverExt.handleHttpPipelineReceiverExt3(this.httpPipelineReceiverExt, zeroHelper);
               }
            }

            scanner.close();
            System.out.println("Finished write on down stream...");
         }
   }
}
