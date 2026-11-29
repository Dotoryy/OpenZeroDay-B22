package intent.zeroday.setting.impl;

import intent.zeroday.module.Module;
import intent.zeroday.setting.Setting;
import intent.zeroday.ui.anim.AnimationTimer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public final class ModeSetting extends Setting {
   public transient AnimationTimer animationTimer;
   private transient String[] textValueArray;
   private transient int textValueArray2;
   public transient boolean active;
   public transient Map<String, AnimationTimer> lookupMap;
   private transient String textValueArray3;
   private transient String nameText;
   public transient AnimationTimer animationTimer2 = new AnimationTimer();

   public boolean is(String str) {
      return this.getMode().equals(str);
   }

   public ModeSetting(String str, String str2, Module module2, String... textArr) {
      this(str, str2, module2, null, textArr);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public boolean canAcceptString(String str) {
      int textValueArray2 = 0;
      
      String[] textArr2 = this.textValueArray;
      int length = this.textValueArray.length;
      
      int value = 0;
      if ((value >= length)) {
         return false;
      }

      do {
         String textValueArray3 = textArr2[value];
         if (textValueArray3.equalsIgnoreCase(str)) {
               this.textValueArray3 = textValueArray3;
               this.textValueArray2 = textValueArray2;
               return true;
            }

            textValueArray2++;
      } while (++value < length);

      return false;
   }

   @Override
   public String getMode() {
      return this.textValueArray3;
   }

   public void cycle() {
      label14: {
         
         ModeSetting modeSetting = this;
         if (this.textValueArray2 < this.textValueArray.length - 1) {
               this.textValueArray2++;
               break label14;
            }

            modeSetting = this;

         modeSetting.textValueArray2 = 0;
      }

      this.textValueArray3 = this.textValueArray[this.textValueArray2];
   }

   @Override
   public String toString() {
      return this.textValueArray3;
   }

   public ModeSetting(String nameText, String str, Module module3, Supplier<Boolean> supplier, String... textArr3) {
      super(module3, nameText, supplier);
      this.animationTimer = new AnimationTimer();
      this.lookupMap = new HashMap<>();
      this.textValueArray = textArr3;
      this.textValueArray3 = str != null ? textArr3[Arrays.asList(textArr3).indexOf(str)] : textArr3[0];
      this.nameText = nameText;
      this.animationTimer.setImmediate(this.active ? 1 : 0);
      String[] textArr4 = textArr3;
      int length = textArr3.length;

      for (int idx = 0; idx < length; idx++) {
         String str2 = textArr4[idx];
         AnimationTimer animationTimer3 = new AnimationTimer();
         animationTimer3.setImmediate(this.is(str2) ? 1 : 0);
         this.lookupMap.put(str2, animationTimer3);
      }
   }

   public ModeSetting(String str, Module module4, Supplier<Boolean> supplier2, String... textArr5) {
      this(str, null, module4, supplier2, textArr5);
   }

   public String[] getModes() {
      return this.textValueArray;
   }

   public ModeSetting(String str, Module module5, String... textArr6) {
      this(str, module5, null, textArr6);
   }

   public String getNameText() {
      return this.nameText;
   }

   public void setTextValueArray(String[] textArr7) {
      this.textValueArray = textArr7;
   }

   public void setMode(String textValueArray3) {
      this.textValueArray3 = textValueArray3;
   }
}
