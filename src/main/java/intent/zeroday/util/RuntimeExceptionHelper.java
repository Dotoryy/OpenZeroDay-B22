package intent.zeroday.util;

public final class RuntimeExceptionHelper extends RuntimeException {
   public static RuntimeExceptionHelper runtimeExceptionHelper = new RuntimeExceptionHelper();

   private RuntimeExceptionHelper() {
      this.setStackTrace(new StackTraceElement[0]);
   }

   @Override
   public synchronized Throwable fillInStackTrace() {
      this.setStackTrace(new StackTraceElement[0]);
      return this;
   }
}
