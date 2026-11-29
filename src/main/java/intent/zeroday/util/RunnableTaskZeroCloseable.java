package intent.zeroday.util;

import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.AudioFileFormat.Type;

public final class RunnableTaskZeroCloseable implements Runnable {
   public transient ZeroCloseableHelper zeroCloseableHelper;

   @Override
   public void run() {
      try {
         Type type = this.zeroCloseableHelper.getType();
         File file = this.zeroCloseableHelper.getDataFile();
         this.zeroCloseableHelper.updateState();
         AudioSystem.write(new AudioInputStream(this.zeroCloseableHelper.getTargetDataLine()), type, file);
      } catch (Exception ex) {
         ex.printStackTrace();
      }
   }

   private RunnableTaskZeroCloseable(ZeroCloseableHelper zeroCloseableHelper2) {
      this.zeroCloseableHelper = zeroCloseableHelper2;
      
   }

   public RunnableTaskZeroCloseable(ZeroCloseableHelper zeroCloseableHelper3, RunnableTaskZeroCloseable runnableTaskZeroCloseabl) {
      this(zeroCloseableHelper3);
   }
}
