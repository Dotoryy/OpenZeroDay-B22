package intent.zeroday.util;
import intent.zeroday.audio.StreamCloseState;


import java.io.Closeable;
import java.io.File;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.TargetDataLine;
import javax.sound.sampled.AudioFileFormat.Type;
import javax.sound.sampled.DataLine.Info;

public class ZeroCloseableHelper implements Closeable {
   private transient TargetDataLine targetDataLine;
   private transient File dataFile;
   private transient Type type;
   public transient StreamCloseState streamCloseState;

   private void setStreamCloseState(StreamCloseState streamCloseState) {
      this.streamCloseState = streamCloseState;
   }

   public ZeroCloseableHelper(Type type2) {
      this.setStreamCloseState(StreamCloseState.CLOSED);
      this.setType(type2);
      this.updateState2();
   }

   public void writeString(String str) throws LineUnavailableException {
      File file = new File(str);
      this.updateFile(file);
   }

   public Type getType() {
      return this.type;
   }

   public void setDataFile(File file2) {
      this.dataFile = file2;
   }

   public void setTargetDataLine(TargetDataLine targetDataLine2) {
      this.targetDataLine = targetDataLine2;
   }

   public StreamCloseState getStreamCloseState() {
      return this.streamCloseState;
   }

   public void updateState() {
      
      TargetDataLine targetDataLine3 = this.getTargetDataLine();
      TargetDataLine targetDataLine4;
      if (targetDataLine3 == null) {
            this.updateState2();
         }

         targetDataLine4 = this.getTargetDataLine();

      boolean open = targetDataLine4.isOpen();
      boolean running;
      if (open) {
            return;
         }

         running = this.getTargetDataLine().isRunning();

      boolean enabled = running;
      boolean active;
      if (enabled) {
            return;
         }

         active = this.getTargetDataLine().isActive();

      if (!active) {
         try {
            this.setStreamCloseState(StreamCloseState.PROCESSING_AUDIO);
            this.getTargetDataLine().open(this.getAudioFormat());
            this.getTargetDataLine().start();
         } catch (LineUnavailableException lineUnavailableException) {
            lineUnavailableException.printStackTrace();
            return;
         }
      }
   }

   public void setType(Type type3) {
      this.type = type3;
   }

   public AudioFormat getAudioFormat() {
      float amountF = 8000.0F;
      return new AudioFormat(amountF, 16, 1, true, false);
   }

   @Override
   public void close() {
      if (this.getStreamCloseState() != StreamCloseState.CLOSED) {
         this.getTargetDataLine().stop();
         this.getTargetDataLine().close();
         this.setStreamCloseState(StreamCloseState.CLOSED);
      }
   }

   public File getDataFile() {
      return this.dataFile;
   }

   public void updateFile(File file3) throws LineUnavailableException {
      this.setStreamCloseState(StreamCloseState.STARTING_CAPTURE);
      this.setDataFile(file3);
      if (this.getTargetDataLine() == null) {
         this.updateState2();
      }

      new Thread(new RunnableTaskZeroCloseable(this, null)).start();
   }

   private void updateState2() {
      Info info = new Info(TargetDataLine.class, this.getAudioFormat());

      try {
         this.setTargetDataLine((TargetDataLine)AudioSystem.getLine(info));
      } catch (LineUnavailableException lineUnavailableException2) {
         lineUnavailableException2.printStackTrace();
      }
   }

   public TargetDataLine getTargetDataLine() {
      return this.targetDataLine;
   }
}
