package intent.zeroday.ui.font;

import intent.zeroday.util.GuiFeaturesHelper;
import java.awt.Font;
import java.util.List;
import intent.zeroday.ui.component.ZeroDayFontRenderer;

public class CustomFontRenderer {
   
   
   

   public float resolveAngle(String replaceAll, double amountD, double amountD2, int value) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0.0F;
   }

   public int resolveIndex(String replaceAll, float amountF, float amountF2, int value) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0;
   }

   public static final Font resolveFont(String str, int value) {
      

      Font font2;
      try {
         font2 = Font.createFont(0, new Object().getClass().getResourceAsStream("/" + str + ".ttf"));
      } catch (Exception ex) {
         return null;
      }

      return font2.deriveFont(0, value);
   }

   public float getStringWidth(String replaceAll) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0.0F;
   }

   public int resolveIndex2(String replaceAll, double amountD, float amountF, int value) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0;
   }

   public List resolveList(String replaceAll, double amountD) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return null;
   }

   public float resolveAngle2(String replaceAll, float amountF, float amountF2, int value) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0.0F;
   }

   public static final CustomFontRenderer createFromFont(Font font3, boolean enabled) {
      
      
      return new ZeroDayFontRenderer(font3, true, true, enabled);
   }

   

   public int resolveIndex3(String replaceAll, float amountF, float amountF2, int value, int value2) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0;
   }

   public List resolveList2(String replaceAll, double amountD) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return null;
   }

   public int getHeight() {
      return 0;
   }

   public String trimStringToWidth(String replaceAll, int value, boolean enabled) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return "";
   }

   public String transformString(String replaceAll, int value, boolean enabled) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return "";
   }

   public float resolveAngle3(String replaceAll, float amountF, float amountF2, double amountD, int value, float amountF3, int value2, GuiFeaturesHelper guiFeaturesHelper) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0.0F;
   }

   public int resolveIndex4(String replaceAll) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0;
   }

   public String trimStringToWidth(String replaceAll, int value) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return "";
   }

   public int resolveIndex5(String replaceAll, float amountF, float amountF2, int value) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0;
   }

   

   public float resolveAngle4(String replaceAll, float amountF, float amountF2, int value) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0.0F;
   }

   public float resolveAngle5(String replaceAll, float amountF, float amountF2, int value) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0.0F;
   }

   public int resolveIndex6(String replaceAll, float amountF, float amountF2, int value) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0;
   }

   public int resolveIndex7(String replaceAll, double amountD, float amountF, int value) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0;
   }

   public float resolveAngle6(String replaceAll, float amountF, float amountF2, int value) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0.0F;
   }

   public float resolveAngle7(String replaceAll, float amountF, float amountF2, double amountD, int value, float amountF3, GuiFeaturesHelper guiFeaturesHelper2) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0.0F;
   }

   public int resolveIndex8(String replaceAll, float amountF, float amountF2, int value) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0;
   }

   public float resolveAngle8(String replaceAll, float amountF, float amountF2, int value) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0.0F;
   }

   public String transformString2(String replaceAll, int value) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return "";
   }

   public int resolveIndex9(String replaceAll, float amountF, float amountF2, int value) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0;
   }

   public int resolveIndex10(String replaceAll, float amountF, float amountF2, int value) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0;
   }

   public double resolveDistance(String replaceAll) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return 0.0;
   }

   public String transformString3(String replaceAll, int value, boolean enabled) {
      replaceAll = replaceAll.replaceAll("\u00c3\u201a", "");
      return "";
   }

   
}
