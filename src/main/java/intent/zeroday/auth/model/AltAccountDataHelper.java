package intent.zeroday.auth.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public final class AltAccountDataHelper {
   @Expose
   @SerializedName("altening")
   private boolean altening;
   @Expose
   @SerializedName("mineplexLevel")
   private int mineplexLevel;
   @SerializedName("email")
   @Expose
   private String email;
   @Expose
   @SerializedName("uuid")
   private String uuid;
   @SerializedName("username")
   @Expose
   private String username;
   @Expose
   @SerializedName("mineplexRank")
   private String mineplexRank;
   @SerializedName("lastLogin")
   @Expose
   private long lastLogin;
   @SerializedName("hypixelRank")
   @Expose
   private String hypixelRank;
   @Expose
   @SerializedName("hypixelLevel")
   private int hypixelLevel;
   @Expose
   @SerializedName("alteningExpiration")
   private long alteningExpiration;
   @SerializedName("microsoft")
   @Expose
   private boolean microsoft;
   @SerializedName("password")
   @Expose
   private String password;
   @SerializedName("bans")
   @Expose
   private List<AltAccountDataModel> bans = new ArrayList<>();
   @SerializedName("added")
   @Expose
   private long added;
   @Expose
   @SerializedName("cracked")
   private boolean cracked;

   public void setPassword(String password) {
      this.password = password;
   }

   public void setHypixelRank(String hypixelRank) {
      this.hypixelRank = hypixelRank;
   }

   public void setEmail(String email) {
      this.email = email;
   }

   public String getHypixelRank() {
      return this.hypixelRank;
   }

   public void setMicrosoft(boolean microsoft) {
      this.microsoft = microsoft;
   }

   public void setLastLogin(long lastLogin) {
      this.lastLogin = lastLogin;
   }

   public String getUuid() {
      return this.uuid;
   }

   public List<AltAccountDataModel> getBans() {
      return this.bans;
   }

   public void setBans(List<AltAccountDataModel> list) {
      this.bans = list;
   }

   public void setMineplexLevel(int mineplexLevel) {
      this.mineplexLevel = mineplexLevel;
   }

   public void setAdded(long added) {
      this.added = added;
   }

   public int getHypixelLevel() {
      return this.hypixelLevel;
   }

   public long getAdded() {
      return this.added;
   }

   public void setAlteningExpiration(long alteningExpiration) {
      this.alteningExpiration = alteningExpiration;
   }

   public int getMineplexLevel() {
      return this.mineplexLevel;
   }

   public void setCracked(boolean cracked) {
      this.cracked = cracked;
   }

   public boolean isMicrosoft() {
      return this.microsoft;
   }

   public boolean isCracked() {
      return this.cracked;
   }

   public String getUsername() {
      return this.username;
   }

   public void setAltening(boolean altening) {
      this.altening = altening;
   }

   public void setUsername(String username) {
      this.username = username;
   }

   public boolean isAltening() {
      return this.altening;
   }

   public String getMineplexRank() {
      return this.mineplexRank;
   }

   public String getPassword() {
      return this.password;
   }

   public long getAlteningExpiration() {
      return this.alteningExpiration;
   }

   public String getEmail() {
      return this.email;
   }

   public void setHypixelLevel(int hypixelLevel) {
      this.hypixelLevel = hypixelLevel;
   }

   public void setUuid(String uuid) {
      this.uuid = uuid;
   }

   public void setMineplexRank(String mineplexRank) {
      this.mineplexRank = mineplexRank;
   }

   public long getLastLogin() {
      return this.lastLogin;
   }
}
