package intent.zeroday.alt;

import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.screen.GuiApi;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.auth.model.GuiApiAnimationTimer;
import intent.zeroday.auth.model.AltAccountHelper;
import intent.zeroday.auth.model.AltAccountModeType;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.auth.model.AltAccountModeHelper;
import intent.zeroday.auth.model.AltAccountDataModel;
import intent.zeroday.auth.model.GuiApiMojangUtil;
import intent.zeroday.auth.model.AltAccountDataHelper;
import intent.zeroday.auth.model.GuiApiAltsUtil;
import java.time.Instant;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

public final class AltAccountManager {
   public transient boolean hasCracked;
   public transient boolean hasAltening;
   public transient int session2;
   
   public transient Session session;
   public transient UUID uuiD;
   public transient long alteningExpiration;
   public transient int hypixelLevel;
   public transient int mineplexLevel;
   public transient AltAccountHelper altAccountHelper;
   public transient boolean hasMicrosoft;
   public transient String password;
   public transient String mineplexRank;
   public transient long added;
   public transient long lastLogin;
   public transient String username;
   public transient AnimationTimer animationTimer;
   public transient boolean active;
   
   public transient int count;
   public transient boolean active2;
   public transient String uuid = "";
   
   public transient String hypixelRank;
   public transient String email;

   


   

   public AltAccountManager getAltAccountManager() {
      
      if (this.email != null && !this.email.endsWith("@alt.com")) {
         this.hasMicrosoft = true;
      }

      return this;
   }

   public boolean canAcceptAltAccountModeHelper(AltAccountModeHelper altAccountModeHelper) {
      return this.altAccountHelper != null && altAccountModeHelper != null ? this.altAccountHelper.canAcceptAltAccountModeHelper2(altAccountModeHelper) : false;
   }

   public AltAccountManager resolveAltAccountManager(boolean hasMicrosoft) {
      
      if (this.email != null && !this.email.endsWith("@alt.com")) {
         this.hasMicrosoft = hasMicrosoft;
      }

      return this;
   }

   public AltAccountManager resolveAltAccountManager2(AltAccountDataHelper altAccountDataHelper) {
      
      this.added = altAccountDataHelper.getAdded();
      this.lastLogin = altAccountDataHelper.getLastLogin();
      this.hypixelLevel = altAccountDataHelper.getHypixelLevel();
      this.hypixelRank = altAccountDataHelper.getHypixelRank();
      this.mineplexLevel = altAccountDataHelper.getMineplexLevel();
      this.mineplexRank = altAccountDataHelper.getMineplexRank();
      this.hasMicrosoft = altAccountDataHelper.isMicrosoft();
      this.uuid = altAccountDataHelper.getUuid();
      this.username = altAccountDataHelper.getUsername();
      this.email = altAccountDataHelper.getEmail();
      this.password = altAccountDataHelper.getPassword();
      this.hasAltening = altAccountDataHelper.isAltening();
      this.hasCracked = altAccountDataHelper.isCracked();
      this.alteningExpiration = altAccountDataHelper.getAlteningExpiration();

      for (AltAccountDataModel altAccountDataModel : altAccountDataHelper.getBans()) {
         if (this.altAccountHelper == null) {
            this.altAccountHelper = new AltAccountHelper();
         }

         try {
            this.altAccountHelper
               .entries
               .add(new GuiApiAnimationTimer(AltAccountModeHelper.resolveAltAccountModeHelper(altAccountDataModel.getServer()), AltAccountModeType.resolveAltAccountModeType(altAccountDataModel.getReason()), altAccountDataModel.getExpires()));
         } catch (Exception ex) {
            System.out.println("Error parsing ban for " + this.email);
         }
      }

      return this;
   }

   public AltAccountManager(String str, String str2, String str3, String str4, boolean enabled) {
      this(str, str2, str3, str4, enabled, new AltAccountHelper(), 0L, Instant.now().getEpochSecond());
   }

   public AltAccountManager(String str, String str2) {
      this(null, null, str, str2, str.contains("@alt.com"), new AltAccountHelper(), 0L, Instant.now().getEpochSecond());
      
   }

   public AltAccountManager() {
      this.session2 = -1;
      this.animationTimer = new AnimationTimer();
   }

   public void handleAltAccountModeHelper(AltAccountModeHelper altAccountModeHelper2, AltAccountModeType altAccountModeType2) {
      this.handleAltAccountModeHelper2(altAccountModeHelper2, altAccountModeType2, -1L);
   }

   public AltAccountManager(String str, String str2, boolean enabled) {
      this(null, null, str, str2, enabled, new AltAccountHelper(), 0L, Instant.now().getEpochSecond());
   }

   public void handleAltAccountModeHelper2(AltAccountModeHelper altAccountModeHelper3, AltAccountModeType altAccountModeType3, long timestampMs) {
      if (this.altAccountHelper == null) {
         this.altAccountHelper = new AltAccountHelper();
      }

      if (this.altAccountHelper.canAcceptAltAccountModeHelper2(altAccountModeHelper3)) {
         this.altAccountHelper.updateAltAccountModeHelper(altAccountModeHelper3);
      }

      this.altAccountHelper.handleAltAccountModeHelper(altAccountModeHelper3, altAccountModeType3, timestampMs);
   }

   public AltAccountManager(String str, String str2, String str3, boolean enabled) {
      this(str, null, str2, str3, enabled, new AltAccountHelper(), 0L, Instant.now().getEpochSecond());
   }

   public boolean canAcceptFlag(boolean enabled, boolean enabled2) {
      
      
      
      
      if (enabled) {
            AltAccountManager altAccountManager = this;
            if (altAccountManager.session != null) {
               Minecraft.getMinecraft().session = this.session;
               this.session2 = 2;
               this.active2 = false;
               return true;
            }
         }

         this.session2 = 0;
         boolean enabled3 = false;
         AltAccountManager altAccountManager2 = this;
         altAccountManager2.active2 = enabled3;
         this.session = GuiApiMojangUtil.resolveSession(this.email, this.password, this.hasMicrosoft);
         this.session2 = this.session == null ? 1 : 2;
         int session2 = this.session2;
         AltAccountManager altAccountManager3 = this;
         altAccountManager3.active2 = session2 == 1;
         boolean active2 = this.active2;
         if (active2) {
            return false;
         }

         Minecraft.getMinecraft().session = this.session;
         this.uuid = this.session.getPlayerID();
         this.username = this.session.getUsername();
         if ((this.password == null || this.password.isEmpty()) && !this.hasAltening) {
            GuiZeroCustomUtil.handleString2("Alt Manager", "Logged into cracked account " + this.email, GuiZeroModeType.INFO, GuiApi.class);
            this.hasCracked = true;
         }

         if (this.hasAltening) {
            GuiZeroCustomUtil.handleString("The Altening", "Successfully logged into " + this.username, 2000L, GuiZeroModeType.INFO, GuiApi.class);
         }

         if (enabled2) {
            Minecraft.getMinecraft().enabledFlag5 = true;
         }

         this.lastLogin = Instant.now().getEpochSecond();
         GuiApiAltsUtil.updateState();
         return true;
   }

   public AltAccountDataHelper getAltAccountDataHelper() {
      AltAccountDataHelper altAccountDataHelper2 = new AltAccountDataHelper();
      altAccountDataHelper2.setAdded(this.added);
      altAccountDataHelper2.setLastLogin(this.lastLogin);
      altAccountDataHelper2.setHypixelLevel(this.hypixelLevel);
      altAccountDataHelper2.setHypixelRank(this.hypixelRank);
      altAccountDataHelper2.setMineplexLevel(this.mineplexLevel);
      altAccountDataHelper2.setMineplexRank(this.mineplexRank);
      altAccountDataHelper2.setMicrosoft(this.hasMicrosoft);
      altAccountDataHelper2.setUuid(this.uuid);
      altAccountDataHelper2.setUsername(this.username);
      altAccountDataHelper2.setEmail(this.email);
      altAccountDataHelper2.setPassword(this.password);
      altAccountDataHelper2.setAltening(this.hasAltening);
      altAccountDataHelper2.setAlteningExpiration(this.alteningExpiration);
      altAccountDataHelper2.setCracked(this.hasCracked);
      ArrayList list = new ArrayList();
      if (this.altAccountHelper != null) {
         for (GuiApiAnimationTimer guiApiAnimationTimer : this.altAccountHelper.entries) {
            AltAccountDataModel altAccountDataModel2 = new AltAccountDataModel();
            altAccountDataModel2.setExpires(guiApiAnimationTimer.lastTimeMs);
            if (guiApiAnimationTimer.altAccountModeType != null) {
               altAccountDataModel2.setReason(guiApiAnimationTimer.altAccountModeType.nameText2);
            }

            altAccountDataModel2.setServer(guiApiAnimationTimer.getAltAccountModeHelper().nameText.toUpperCase());
            list.add(altAccountDataModel2);
         }
      }

      altAccountDataHelper2.setBans(list);
      return altAccountDataHelper2;
   }

   public AltAccountManager(String str) {
      this(str, null, null, null, false, new AltAccountHelper(), 0L, Instant.now().getEpochSecond());
      this.hasCracked = true;
   }

   

   public UUID getUUID() {
      

      try {
         this.uuiD = UUID.fromString(this.uuid);
         return this.uuiD;
      } catch (Exception ex2) {
         return UUID.fromString("8667ba71-b85a-4004-af54-457a9734eed7");
      }
   }

   public AltAccountManager(String username, String uuid, String email, String password, boolean hasAltening, AltAccountHelper altAccountHelper2, long lastLogin, long added) {
      this.session2 = -1;
      this.animationTimer = new AnimationTimer();
      if (hasAltening) {
         this.alteningExpiration = Instant.now().getEpochSecond() + 604800L;
      }

      this.username = username;
      this.uuid = uuid;
      this.email = email;
      this.password = password;
      this.hasAltening = hasAltening;
      this.altAccountHelper = altAccountHelper2;
      this.lastLogin = lastLogin;
      this.added = added;
   }

   

   public boolean canAcceptString(String str) {
      AltAccountModeHelper altAccountModeHelper4 = AltAccountModeHelper.resolveAltAccountModeHelper(str);
      return this.canAcceptAltAccountModeHelper(altAccountModeHelper4);
   }
}
