package intent.zeroday.util;

import java.io.PrintStream;

public class ExceptionHelper extends Exception {
   private transient Throwable throwable;

   public Throwable getThrowable() {
      return this.throwable;
   }

   public ExceptionHelper(String str, Throwable throwable2) {
      super(str);
      this.throwable = throwable2;
   }

   public ExceptionHelper() {
   }

   public ExceptionHelper(String str) {
      super(str);
   }

   @Override
   public void printStackTrace(PrintStream printStream) {
      
      Throwable throwable3 = this.throwable;
      if (this.throwable == null) {
            super.printStackTrace(printStream);
            return;
         }

         throwable3 = this.throwable;

      throwable3.printStackTrace();
   }

   @Override
   public void printStackTrace() {
      this.printStackTrace(System.err);
   }
}
