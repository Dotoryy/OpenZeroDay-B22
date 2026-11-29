package intent.zeroday.auth.model;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.AddGeneratedAltsData;
import intent.zeroday.util.GuiFalseZeroDevelop;
import intent.zeroday.util.ServerUtil;
import intent.zeroday.util.TelemetryHelper;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import intent.zeroday.alt.AltAccountManager;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.apache.commons.io.FileUtils;

public final class GuiApiAltsUtil {
   public static GuiApiDataHelper guiApiDataHelper;
   public static AltAccountManager altAccountManager;
   public static String alteningToken;
   public static boolean hasAddGenerated;
   public static AltAuthWorkerThread altAuthWorkerThread;
   public static GuiApiModeType guiApiModeType;
   public static boolean activeState;
   public static LinkedList<AltAccountManager> linkedList;
   
   public static File alts;
   
   public static List<AltAccountManager> entries;
   

   public static final void handleAltAccountManager(AltAccountManager altAccountManager2, boolean enabled, boolean enabled2) {
      
      
      if (altAccountManager2.canAcceptFlag(enabled, enabled2)) {
         altAccountManager = altAccountManager2;
         if (linkedList.contains(altAccountManager2)) {
            linkedList.remove(altAccountManager2);
         }

         linkedList.push(altAccountManager2);
      }
   }

   public static final AltAccountManager getAltAccountManager() {
      return linkedList.peek();
   }

   public static final void syncStorage() {
      
      
      AddGeneratedAltsData addGeneratedAltsData = new AddGeneratedAltsData();
      addGeneratedAltsData.setAlts(new ArrayList<>());
      addGeneratedAltsData.setAlteningToken(alteningToken);
      addGeneratedAltsData.setAddGenerated(hasAddGenerated);
      addGeneratedAltsData.setSort(guiApiModeType.labelText);

      try {
         for (AltAccountManager altAccountManager3 : entries) {
            addGeneratedAltsData.getAlts().add(altAccountManager3.getAltAccountDataHelper());
         }

         boolean enabled = false;
         boolean enabled2 = false;

         try {
            String toJson = new GsonBuilder().setPrettyPrinting().create().toJson(addGeneratedAltsData, AddGeneratedAltsData.class);
            enabled = true;
            FileUtils.write(alts, toJson);
            enabled2 = true;
         } catch (Exception ex) {
            
            
            GuiZeroCustomUtil.handleString2(
               "Alts Error", "Failed to write alts list to file, serialized: " + enabled + " written: " + enabled2, GuiZeroModeType.IMPORTANT
            );
            System.err.println("Failed to write alts list to file, serialized: " + enabled + " written: " + enabled2);
            ex.printStackTrace();
         }
      } catch (Exception ex2) {
         
         
         GuiZeroCustomUtil.handleString2("Alts Error", "Failed to serialize alt list", GuiZeroModeType.IMPORTANT);
         System.err.println("Failed to serialize alt list");
         ex2.printStackTrace();
      }
   }

   

   public static final void updateState() {
      new Thread(GuiApiAltsUtil::updateState4).start();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final void writeString(String str, String str2, boolean enabled) {
      boolean enabled2;
      boolean enabled3;
      
      
      
      if (altAccountManager != null) {
         String str3 = str;
         String str4;
         if (str3 == null) {
               return;
            }

            str4 = str;

         String str5 = str4;
         if (str5.isEmpty()) {
               return;
            }

            str4 = str2;

         String str6 = str4;
         if (str6 == null) {
               return;
            }

            str4 = str2;

         if (!str4.isEmpty()) {
            AltAccountModeHelper[] altAccountModeHelperArr;
            int length = (altAccountModeHelperArr = AltAccountModeHelper.values()).length;
            int value = 0;
            if ((value < length)) {
               do {
                  AltAccountModeHelper altAccountModeHelper2 = altAccountModeHelperArr[value];
                  boolean enabled4 = str.toLowerCase().contains(altAccountModeHelper2.nameText.toLowerCase());
                  boolean enabled5;
                  if (!enabled4) {
                        value++;
                        continue;
                     }

                     enabled5 = str2.contains("banned");

                  if (enabled5) {
                     GuiApiAnimationTimer guiApiAnimationTimer = new GuiApiAnimationTimer(altAccountModeHelper2);
                     
                     
                     Pattern pattern = Pattern.compile("\\d{1,}d\\s\\d{1,}h\\s\\d{1,}m\\s\\d{1,}s");
                     
                     
                     Pattern pattern2 = Pattern.compile("\\d{1,}(?=d)");
                     
                     
                     Pattern pattern3 = Pattern.compile("\\d{1,}(?=h)");
                     
                     
                     Pattern pattern4 = Pattern.compile("\\d{1,}(?=m)");
                     
                     
                     Pattern pattern5 = Pattern.compile("\\d{1,}(?=s)");
                     Matcher matcher2 = pattern.matcher(str2);
                     boolean enabled6 = matcher2.find();
                     boolean enabled7;
                     if (enabled6) {
                           String group = matcher2.group(0);
                           int value2 = 0;
                           int value3 = 0;
                           int value4 = 0;
                           int value5 = 0;
                           int value6 = 0;
                           Matcher matcher3 = null;
                           Matcher matcher4 = null;
                           Matcher matcher5 = null;
                           Matcher matcher6 = null;
                           if ((matcher3 = pattern2.matcher(group)).find()) {
                              value2 = Integer.valueOf(matcher3.group(0));
                              value6++;
                           }

                           if ((matcher4 = pattern3.matcher(group)).find()) {
                              value3 = Integer.valueOf(matcher4.group(0));
                              value6++;
                           }

                           if ((matcher5 = pattern4.matcher(group)).find()) {
                              value4 = Integer.valueOf(matcher5.group(0));
                              value6++;
                           }

                           if ((matcher6 = pattern5.matcher(group)).find()) {
                              value5 = Integer.valueOf(matcher6.group(0));
                              value6++;
                           }

                           if (value6 == 4) {
                              long timestampMs = System.currentTimeMillis() / 1000L + value2 * 24 * 60 * 60 + value3 * 60 * 60 + value4 * 60 + value5;
                              guiApiAnimationTimer.lastTimeMs = timestampMs;
                           }
                        }

                        enabled7 = str2.toLowerCase().contains("banned");

                     label227: {
                        boolean enabled8 = enabled7;
                        boolean enabled9;
                        if (!enabled8) {
                              break label227;
                           }

                           enabled9 = str2.toLowerCase().contains("watchdog");

                        label228: {
                           label229: {
                              boolean enabled10 = enabled9;
                              boolean enabled11;
                              if (enabled10) {
                                    break label229;
                                 }

                                 enabled11 = str2.toLowerCase().contains("gwen");

                              boolean enabled12 = enabled11;
                              boolean enabled13;
                              if (enabled12) {
                                    break label229;
                                 }

                                 enabled13 = str2.toLowerCase().contains("sentinel");

                              boolean enabled14 = enabled13;
                              boolean enabled15;
                              if (enabled14) {
                                    break label229;
                                 }

                                 enabled15 = str2.toLowerCase().contains("anticheat");

                              boolean enabled16 = enabled15;
                              

                              if (!enabled16) {
                                 enabled2 = str2.toLowerCase().contains("unfair game advantages");
                                 break label228;
                              }
                           }

                           guiApiAnimationTimer.altAccountModeType = AltAccountModeType.ANTI_CHEAT;
                           enabled2 = str2.toLowerCase().contains("unfair game advantages");
                        }

                        label230: {
                           label231: {
                              boolean enabled17 = enabled2;
                              boolean enabled18;
                              if (enabled17) {
                                    break label231;
                                 }

                                 enabled18 = str2.toLowerCase().contains("blacklisted");

                              boolean enabled19 = enabled18;
                              boolean enabled20;
                              if (enabled19) {
                                    break label231;
                                 }

                                 enabled20 = str2.toLowerCase().contains("staff");

                              boolean enabled21 = enabled20;
                              boolean enabled22;
                              if (enabled21) {
                                    break label231;
                                 }

                                 enabled22 = str2.toLowerCase().contains("moderator");

                              boolean enabled23 = enabled22;
                              boolean enabled24;
                              if (enabled23) {
                                    break label231;
                                 }

                                 enabled24 = str2.toLowerCase().contains("admin");

                              boolean enabled25 = enabled24;
                              

                              if (!enabled25) {
                                 enabled3 = str2.toLowerCase().contains("compromise");
                                 break label230;
                              }
                           }

                           guiApiAnimationTimer.altAccountModeType = AltAccountModeType.STAFF;
                           enabled3 = str2.toLowerCase().contains("compromise");
                        }

                        label232: {
                           boolean enabled26 = enabled3;
                           boolean enabled27;
                           if (enabled26) {
                                 break label232;
                              }

                              enabled27 = str2.toLowerCase().contains("security");

                           boolean enabled28 = enabled27;
                           boolean enabled29;
                           if (enabled28) {
                                 break label232;
                              }

                              enabled29 = str2.toLowerCase().contains("alert");

                           if (!enabled29) {
                              System.out.println(str2);
                              break label227;
                           }
                        }

                        guiApiAnimationTimer.altAccountModeType = AltAccountModeType.ACCOUNT_SECURITY_ALERT;
                        System.out.println(str2);
                     }

                     try {
                        new TelemetryHelper(guiApiAnimationTimer, enabled).updateState2();
                     } catch (Exception ex3) {
                        ex3.printStackTrace();
                     }

                     altAccountManager.handleAltAccountModeHelper2(guiApiAnimationTimer.altAccountModeHelper, guiApiAnimationTimer.altAccountModeType, guiApiAnimationTimer.lastTimeMs);
                     value++;
                  } else {
                     value++;
                  }
               } while (value < length);
            }
         }
      }
   }

   public static final AltAccountManager resolveAltAccountManager(String str) {
      for (AltAccountManager altAccountManager4 : entries) {
         if (altAccountManager4.email.equals(str)) {
            return altAccountManager4;
         }
      }

      return null;
   }

   private static final void updateState2() {
      
      getAltAccountManager3();
   }

   public static final void updateState3() {
      new Thread(GuiApiAltsUtil::updateState2).start();
   }

   private static final boolean canAcceptAltAccountManager(AltAccountManager altAccountManager5) {
      return !altAccountManager5.canAcceptString(ServerUtil.getServerData().serverIP);
   }

   private static final void updateState4() {
      
      syncStorage();
   }

   public static final void updateAltAccountManager(AltAccountManager altAccountManager6) {
      if (altAccountManager6 != null && altAccountManager6.email != null && resolveAltAccountManager(altAccountManager6.email) == null) {
         entries.add(altAccountManager6);
      }
   }

   public static final AltAccountManager getAltAccountManager2() {
      
      
      
      if (!entries.isEmpty()) {
         List list = entries.stream().filter(GuiApiAltsUtil::canAcceptAltAccountManager).collect(Collectors.toList());
         if (!list.isEmpty()) {
            AltAccountManager altAccountManager7 = (AltAccountManager)list.get(new Random().nextInt(list.size()));
            handleAltAccountManager3(altAccountManager7, true);
            return altAccountManager7;
         } else {
            return getAltAccountManager3();
         }
      } else {
         return null;
      }
   }

   static {
      entries = new ArrayList<>();
      linkedList = new LinkedList<>();
      activeState = true;
      alts = GuiFalseZeroDevelop.resolveFile3("Alts");
      guiApiModeType = GuiApiModeType.DATE_ADDED;
   }




   public static final void initialize() {
      
      
      (altAuthWorkerThread = new AltAuthWorkerThread()).start();

      try {
         AddGeneratedAltsData addGeneratedAltsData2 = (AddGeneratedAltsData)new Gson().fromJson(FileUtils.readFileToString(alts), AddGeneratedAltsData.class);

         try {
            hasAddGenerated = addGeneratedAltsData2.isAddGenerated();
            alteningToken = addGeneratedAltsData2.getAlteningToken();
            guiApiModeType = GuiApiModeType.resolveGuiApiModeType(addGeneratedAltsData2.getSort());
            if (guiApiModeType == null) {
               guiApiModeType = GuiApiModeType.DATE_ADDED;
            }
         } catch (Exception ex4) {
            throw ex4;
         }

         for (AltAccountDataHelper altAccountDataHelper : addGeneratedAltsData2.getAlts()) {
            if (resolveAltAccountManager(altAccountDataHelper.getEmail()) == null) {
               try {
                  updateAltAccountManager(new AltAccountManager().resolveAltAccountManager2(altAccountDataHelper));
               } catch (Exception ex5) {
                  System.err.println("Failed to load alt " + altAccountDataHelper.getEmail());
                  ex5.printStackTrace();
               }
            }
         }
      } catch (Exception ex6) {
         System.err.println("Failed to load alts list");
         ex6.printStackTrace();
      }
   }

   public static final AltAccountManager getAltAccountManager3() {
      
      
      if (!entries.isEmpty()) {
         AltAccountManager altAccountManager8 = entries.get(new Random().nextInt(entries.size()));
         handleAltAccountManager3(altAccountManager8, true);
         return altAccountManager8;
      } else {
         return null;
      }
   }

   public static final void handleAltAccountManager2(AltAccountManager altAccountManager9, boolean enabled) {
      new Thread((() -> GuiApiAltsUtil.handleAltAccountManager4(altAccountManager9, enabled))).start();
   }

   public static final void handleAltAccountManager3(AltAccountManager altAccountManager10, boolean enabled) {
      
      
      handleAltAccountManager(altAccountManager10, enabled, false);
   }

   private static final void handleAltAccountManager4(AltAccountManager altAccountManager11, boolean enabled) {
      
      handleAltAccountManager3(altAccountManager11, enabled);
   }

   public static final boolean isActive() {
      return entries.isEmpty();
   }
}
