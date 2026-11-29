package intent.zeroday.audio;
import intent.zeroday.util.ExceptionHelper;



public final class BitstreamHelper extends ExceptionHelper implements Mp3BitstreamErrorCodes {
   private transient int count = 256;
   

   public static final String resolveString(int value) {
      
      return "Bitstream errorcode " + Integer.toHexString(value);
   }

   public BitstreamHelper(String str, Throwable throwable) {
      super(str, throwable);
   }

   

   public int getCount() {
      return this.count;
   }

   public BitstreamHelper(int count, Throwable throwable2) {
      this(resolveString(count), throwable2);
      
      
      this.count = count;
   }

   
}
