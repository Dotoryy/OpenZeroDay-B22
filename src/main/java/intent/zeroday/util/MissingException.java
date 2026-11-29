package intent.zeroday.util;

public final class MissingException extends Throwable {
   public transient int count;
   public transient String message;
   private static long lastTimeMs;

   @Override
   public String getMessage() {
      switch (this.count) {
         case 400:
            return "Missing Parameters";
         case 401:
            return "Incorrect Details";
         case 402:
            return "Payment not Completed";
         case 404:
            return "Order Not Found";
         case 503:
            return "API Error";
         default:
            return "Unknown Error";
      }
   }

   public void setMessage(String message) {
      this.message = message;
   }

   public int getCount() {
      return this.count;
   }

   public void setCount(int count) {
      this.count = count;
   }

   public MissingException(int count) {
      this.count = count;
      this.message = this.getMessage();
   }
}
