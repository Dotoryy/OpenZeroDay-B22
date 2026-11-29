package intent.zeroday.module.impl.player;

import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;

// $VF: synthetic class
public final class Zero$1 extends Thread {
   transient Zero zero;

   Zero$1(Zero zero2) {
      super();
      this.zero = zero2;
      
   }

   @Override
   public void run() {
      

      try {
         try {
            if (Zero.hasAizasyboti4mmX9wdnzijieyeu21oHttpPipelineReceiverExt) {
               this.zero
                  .aizasyboti4mmX9wdnzijieyeu21oHttpPipelineReceiverExt
                  .handleTargetDataLine(this.zero.zeroCloseableHelper.getTargetDataLine(), this.zero.zeroCloseableHelper.getAudioFormat());
            }
         } catch (IOException ioException) {
            ioException.printStackTrace();
         } catch (LineUnavailableException lineUnavailableException) {
            lineUnavailableException.printStackTrace();
         } catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
         }
      } catch (Exception ex) {
         ex.printStackTrace();
      }
   }
}
