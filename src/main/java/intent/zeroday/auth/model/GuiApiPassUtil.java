package intent.zeroday.auth.model;

import intent.zeroday.alt.AltAccountManager;
import java.time.Instant;
import java.util.List;

public final class GuiApiPassUtil {
   public static Thread threadRef;
   public static Thread threadRef2;

   public static final boolean isActive() {
      return GuiApiAltsUtil.guiApiDataHelper == null && threadRef != null && threadRef.isAlive();
   }

   public static final void updateFlag(boolean enabled) {
      (threadRef2 = new Thread((() -> GuiApiPassUtil.updateFlag2(enabled)))).start();
   }

   public static final boolean isActive2() {
      return GuiApiAltsUtil.guiApiDataHelper == null && (threadRef == null || !threadRef.isAlive());
   }

   public static final void handleString(String str, List list) {
      
      
      String[] textArr;
      int length = (textArr = str.split("\\r?\\n")).length;
      for (int idx = 0; idx < length; idx++) {
            String str2 = textArr[idx];
            String[] textArr2 = str2.split(":");
            boolean enabled = false;
            String str3 = null;
            String str4 = null;
            String str5 = null;
            String str6 = null;
            String[] textArr3 = textArr2;
            int length2 = textArr2.length;

            for (int idx2 = 0; idx2 < length2; idx2++) {
               String str7 = textArr3[idx2];
               boolean enabled2 = str2.contains("@alt.com");
               if (enabled2) {
                  boolean enabled3 = str7.contains("@alt.com");
                  if (enabled3) {
                     enabled = true;
                     
                     str3 = str7;
                     
                     str4 = "pass";
                     break;
                  }

                  if (!str7.contains("@alt.com")) {
                     str6 = str7;
                  }
               }
            }

            boolean enabled4 = str2.contains("@alt.com");
            if (!enabled4) {
               int length3 = textArr2.length;
               byte byteData = 2;
               int value = length3;
               if (value == byteData) {
                  str3 = textArr2[0];
                  str4 = textArr2[1];
               }

               int length4 = textArr2.length;
               byte byteData2 = 3;
               int value2 = length4;
               if (value2 == byteData2) {
                  str6 = textArr2[0];
                  str3 = textArr2[1];
                  str4 = textArr2[2];
               }

               if (textArr2.length == 4) {
                  String str8 = textArr2[0];
                  if (str8.contains("-")) {
                     str6 = textArr2[1];
                     str5 = textArr2[0];
                  } else {
                     str6 = textArr2[0];
                     str5 = textArr2[1];
                  }

                  str3 = textArr2[2];
                  str4 = textArr2[3];
               }
            }

            String str9 = str6;
            if (str9 != null && !str6.isEmpty() && (str3 == null || str4 == null) && !enabled) {
               GuiApiAltsUtil.updateAltAccountManager(new AltAccountManager(str6));
            } else {
               String str10 = str3;
               if (str10 != null) {
                  String str11 = str4;
                  if (str11 != null) {
                     String str12 = str6;
                     GuiApiAltsUtil.updateAltAccountManager(
                        str12 != null
                           ? (str5 != null ? new AltAccountManager(str6, str5, str3, str4, enabled) : new AltAccountManager(str6, str3, str4, enabled))
                           : new AltAccountManager(str3, str4, enabled)
                     );
                  }
               }
            }
         }
   }

   public static final boolean isActive3() {
      return isActive4() && (threadRef2 == null || !threadRef2.isAlive());
   }

   private static final void updateFlag2(boolean enabled) {
      
      
      AuthAccountServicePassword authAccountServicePasswo = new AuthAccountServicePassword(GuiApiAltsUtil.guiApiDataHelper);
      authAccountServicePasswo.syncStorage();
      if (authAccountServicePasswo.getPasswordInfoDataModel() != null) {
         AltAccountManager altAccountManager = new AltAccountManager(
            authAccountServicePasswo.getPasswordInfoDataModel().getUsername(), authAccountServicePasswo.getPasswordInfoDataModel().getToken(), authAccountServicePasswo.getPasswordInfoDataModel().getPassword(), true
         );
         altAccountManager.hypixelLevel = authAccountServicePasswo.getPasswordInfoDataModel().getInfo().getHypixelLvl();
         altAccountManager.mineplexLevel = authAccountServicePasswo.getPasswordInfoDataModel().getInfo().getMineplexLvl();
         if (authAccountServicePasswo.getPasswordInfoDataModel().getInfo().getHypixelRank() != null) {
            altAccountManager.hypixelRank = authAccountServicePasswo.getPasswordInfoDataModel().getInfo().getHypixelRank();
         }

         if (authAccountServicePasswo.getPasswordInfoDataModel().getInfo().getMineplexRank() != null) {
            altAccountManager.mineplexRank = authAccountServicePasswo.getPasswordInfoDataModel().getInfo().getMineplexRank();
         }

         altAccountManager.alteningExpiration = Instant.now().getEpochSecond() + 86400L;
         if (GuiApiAltsUtil.hasAddGenerated) {
            GuiApiAltsUtil.updateAltAccountManager(altAccountManager);
         }

         GuiApiAltsUtil.handleAltAccountManager(altAccountManager, true, enabled);
      }
   }

   public static final boolean isActive4() {
      return GuiApiAltsUtil.guiApiDataHelper != null;
   }

   public static final boolean isActive5() {
      return isActive4() && threadRef2 != null && threadRef2.isAlive();
   }
}
