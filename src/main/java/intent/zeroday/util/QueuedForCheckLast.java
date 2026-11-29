package intent.zeroday.util;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class QueuedForCheckLast {
   @Expose
   @SerializedName("queuedForCheck")
   private boolean queuedForCheck;
   @SerializedName("lastCheck")
   @Expose
   private String lastCheck;
   @SerializedName("isChecking")
   @Expose
   private boolean isChecking;

   public boolean isChecking() {
      return this.isChecking;
   }

   public void setIsChecking(boolean isChecking) {
      this.isChecking = isChecking;
   }

   public void setLastCheck(String lastCheck) {
      this.lastCheck = lastCheck;
   }

   public void setQueuedForCheck(boolean queuedForCheck) {
      this.queuedForCheck = queuedForCheck;
   }

   public boolean isQueuedForCheck() {
      return this.queuedForCheck;
   }

   public String getLastCheck() {
      return this.lastCheck;
   }
}
