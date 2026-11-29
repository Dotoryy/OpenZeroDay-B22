package intent.zeroday.browser;

import org.cef.misc.IntRef;

public final class CefByteOutStream implements ICefByteOutStream {
   private transient int count;
   private transient IntRef intRef;
   private transient byte[] byteValArray;

   public CefByteOutStream(byte[] byteValArr, int count, IntRef intRef2) {
      this.byteValArray = byteValArr;
      this.count = count;
      this.intRef = intRef2;
   }

   @Override
   public int getCount() {
      return this.count;
   }

   @Override
   public byte[] getByteValArray() {
      return this.byteValArray;
   }

   @Override
   public void updateIndex(int value) {
      this.intRef.set(value);
   }
}
