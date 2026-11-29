package intent.zeroday.browser;
import intent.zeroday.util.GuiClientApi;
import intent.zeroday.util.GuiClientApiEntry;
import intent.zeroday.util.GuiClientApiHelper;
import intent.zeroday.util.GuiClientApiUtil;
import intent.zeroday.util.MCEFUtil;



public class MCEFHelper implements GuiClientApi {
   private static int count;
   private static int count2;
   
   
   private static int count3;
   
   private static int count4;
   private static int count5;
   private static int count6;

   public void syncStorage() {
      
      MCEFUtil.processString3("MCEF is running on server. Nothing to do.");
   }

   @Override
   public void updateString(String str) {
      
      MCEFUtil.processString2("A mod called API.openExampleBrowser() from server! URL: %s", str);
   }

   

   private static final String resolveString(int[] intValArr) {
      
      StringBuilder builder = new StringBuilder();

      for (int idx = 0; idx < intValArr.length; idx++) {
         if (intValArr[idx] < 128) {
            builder.append((char)intValArr[idx]);
         }
      }

      int value = 128;
      int value2 = 0;
      int value3 = 72;
      int count = builder.length();
      int value4 = count;
      if (value4 > 0) {
         builder.append('-');
      }

      while (count < intValArr.length) {
         int value5 = Integer.MAX_VALUE;

         for (int idx2 = 0; idx2 < intValArr.length; idx2++) {
            if (intValArr[idx2] >= value && intValArr[idx2] < value5) {
               value5 = intValArr[idx2];
            }
         }

         value2 += (value5 - value) * (count + 1);
         value = value5;

         for (int idx3 = 0; idx3 < intValArr.length; idx3++) {
            int value6 = intValArr[idx3];
            if (value6 < value) {
               value2++;
            }

            if (value6 == value) {
               handleStringBuilder(builder, value2, value3);
               value3 = transformIndex(value2, count + 1, count == value4);
               value2 = 0;
               count++;
            }
         }

         value2++;
         value++;
      }

      return "xn--" + builder.toString();
   }

   


   

   @Override
   public void updateGuiClientApiUtil(GuiClientApiUtil guiClientApiUtil) {
      
      MCEFUtil.processString2("A mod called API.registerJSQueryHandler() from server!");
   }

   private static final int transformIndex(int value, int value2, boolean enabled) {
      if (enabled) {
         value /= 700;
      } else {
         value /= 2;
      }

      byte byteData = 0;

      for (value += value / value2; value > 455; byteData += 36) {
         value /= 35;
      }

      return byteData + 36 * value / (value + 38);
   }

   @Override
   public GuiClientApiHelper resolveGuiClientApiHelper(String str, boolean enabled) {
      
      MCEFUtil.processString2("A mod called API.createBrowser() from server! Returning null...");
      return null;
   }

   

   private static final void handleStringBuilder(StringBuilder builder2, int value, int value2) {
      boolean enabled = true;

      for (byte byteData = 36; enabled; byteData += 36) {
         int value3 = byteData - value2;
         if (value3 < 1) {
            value3 = 1;
         } else if (value3 > 26) {
            value3 = 26;
         }

         int value4;
         if (value < value3) {
            value4 = value;
            enabled = false;
         } else {
            value4 = value3 + (value - value3) % (36 - value3);
            value = (value - value3) / (36 - value3);
         }

         if (value4 < 26) {
            builder2.append((char)(97 + value4));
         } else {
            builder2.append((char)(48 + value4 - 26));
         }
      }
   }

   @Override
   public void handleString(
      String str, Class targetClass, boolean enabled, boolean enabled2, boolean enabled3, boolean enabled4, boolean enabled5, boolean enabled6, boolean enabled7
   ) {
      
      MCEFUtil.processString2("A mod called API.registerScheme() from server!");
   }

   @Override
   public boolean isActive() {
      return true;
   }

   @Override
   public void updateGuiClientApiEntry(GuiClientApiEntry guiClientApiEntry) {
      
      MCEFUtil.processString2("A mod called API.registerDisplayHandler() from server!");
   }

   @Override
   public String transformString(String str) {
      
      MCEFUtil.processString2("A mod called API.mimeTypeFromExtension() from server!");
      return null;
   }

   public void updateState() {
   }

   @Override
   public String transformString2(String str) {
      
      
      int value = str.indexOf("://");
      if (value < 0) {
         value = 0;
      } else {
         value += 3;
      }

      int value2 = str.indexOf(47, value);
      if (value2 < 0) {
         value2 = str.length();
      }

      String substring = str.substring(value, value2);
      boolean enabled = false;

      for (int idx = 0; idx < substring.length(); idx++) {
         if (substring.charAt(idx) >= 128) {
            enabled = true;
            break;
         }
      }

      if (!enabled) {
         return str;
      }

      String[] textArr = substring.split("\\.");
      StringBuilder builder3 = new StringBuilder();
      boolean enabled2 = true;
      builder3.append(str, 0, value);
      String[] textArr2 = textArr;
      int length = textArr.length;

      for (int idx2 = 0; idx2 < length; idx2++) {
         String str2 = textArr2[idx2];
         enabled = false;

         for (int idx3 = 0; idx3 < str2.length(); idx3++) {
            if (str2.charAt(idx3) >= 128) {
               enabled = true;
               break;
            }
         }

         if (enabled2) {
            enabled2 = false;
         } else {
            builder3.append('.');
         }

         if (enabled) {
            builder3.append(resolveString(str2.codePoints().toArray()));
         } else {
            builder3.append(str2);
         }
      }

      builder3.append(str, value2, str.length());
      return builder3.toString();
   }

   public void renderOverlay() {
   }

   @Override
   public boolean canAcceptString(String str) {
      
      MCEFUtil.processString2("A mod called API.isSchemeRegistered() from server!");
      return false;
   }

   @Override
   public GuiClientApiHelper resolveGuiClientApiHelper2(String str) {
      
      return this.resolveGuiClientApiHelper(str, false);
   }
}
