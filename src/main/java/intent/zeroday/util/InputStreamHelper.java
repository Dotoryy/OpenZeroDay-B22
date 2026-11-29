package intent.zeroday.util;

import java.io.IOException;
import java.io.InputStream;

public final class InputStreamHelper extends InputStream {
   private transient long lastTimeMs;
   private transient InputStream inputStream;
   private transient long inputStream2;

   @Override
   public synchronized void reset() throws IOException {
      this.inputStream.reset();
   }

   @Override
   public int read(byte[] byteValArr, int value, int value2) throws IOException {
      
      int value3 = this.inputStream.read(byteValArr, value, value2);
      
      int value4 = value3;
      if (value3 > 0) {
            this.inputStream2 += value3;
         }

         value4 = value3;

      return value4;
   }

   public long getTime() {
      long inputStream2 = this.inputStream2;
      this.inputStream2 = 0L;
      return inputStream2;
   }

   @Override
   public long skip(long timestampMs) throws IOException {
      
      long timestampMs2 = this.inputStream.skip(timestampMs);
      
      long timestampMs3 = timestampMs2;
      if (timestampMs2 > 0L) {
            this.inputStream2 += timestampMs2;
         }

         timestampMs3 = timestampMs2;

      return timestampMs3;
   }

   @Override
   public int read() throws IOException {
      int value = this.inputStream.read();
      if (value >= 0) {
         this.inputStream2++;
      }

      return value;
   }

   @Override
   public boolean markSupported() {
      return this.inputStream.markSupported();
   }

   @Override
   public int available() throws IOException {
      return this.inputStream.available();
   }

   @Override
   public int read(byte[] byteValArr2) throws IOException {
      
      int value = this.inputStream.read(byteValArr2);
      
      int value2 = value;
      if (value > 0) {
            this.inputStream2 += value;
         }

         value2 = value;

      return value2;
   }

   public InputStreamHelper(InputStream inputStream2, long lastTimeMs) {
      this.inputStream = inputStream2;
      this.lastTimeMs = lastTimeMs;
      this.inputStream2 = 0L;
   }

   public long getLastTimeMs() {
      return this.lastTimeMs;
   }

   @Override
   public void close() throws IOException {
      this.inputStream.close();
   }

   @Override
   public synchronized void mark(int value) {
      this.inputStream.mark(value);
   }
}
