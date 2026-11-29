package intent.zeroday.audio;
import intent.zeroday.util.ExceptionHelper;



public final class DecoderHelper extends ExceptionHelper implements Mp3DecoderErrorCodes {
   
   private transient int count = 512;

   public DecoderHelper(String str, Throwable throwable) {
      super(str, throwable);
   }

   public DecoderHelper(int count, Throwable throwable2) {
      this(resolveString(count), throwable2);
      
      
      this.count = count;
   }

   public int getCount() {
      return this.count;
   }

   public static final String resolveString(int value) {
      
      return "Decoder errorcode " + Integer.toHexString(value);
   }

   

   
}
