package intent.zeroday.auth.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class AltAccountDataModel {
   @Expose
   @SerializedName("reason")
   private String reason;
   @SerializedName("expires")
   @Expose
   private long expires;
   @Expose
   @SerializedName("server")
   private String server;

   public long getExpires() {
      return this.expires;
   }

   public void setServer(String server) {
      this.server = server;
   }

   public void setReason(String reason) {
      this.reason = reason;
   }

   public String getReason() {
      return this.reason;
   }

   public String getServer() {
      return this.server;
   }

   public void setExpires(long expires) {
      this.expires = expires;
   }
}
