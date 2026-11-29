package intent.zeroday.setting.impl;

import intent.zeroday.module.Module;
import intent.zeroday.setting.Setting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.widget.CustomGuiTextField;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;

public final class StringSetting extends Setting {
   public transient CustomGuiTextField customGuiTextField;
   private transient String nameText;
   private transient String empty;
   private transient String nameText2;
   public transient AnimationTimer animationTimer;

   @Override
   public String getMode() {
      return this.nameText;
   }

   public String transformString(String replaceAll) {
      
      String nameText2 = this.nameText2;
      if (this.nameText2 != null && !this.nameText2.isEmpty()) {
            replaceAll = replaceAll.replaceAll(this.nameText2, "");
         }

         nameText2 = replaceAll;

      return nameText2;
   }

   public void updateString(String empty) {
      
      
      if (this.nameText2 != null && !this.nameText2.isEmpty()) {
         empty = empty.replaceAll(this.nameText2, "");
      }

      this.empty = empty;
      if (!this.customGuiTextField.getText().equals(empty)) {
         this.customGuiTextField.predicate2 = empty;
      }
   }

   public StringSetting(String str, String str2, String str3, Module module2) {
      this(str, str2, str3, module2, null);
      
      
   }

   public StringSetting(String str, String str2, Module module3) {
      this(str, str2, module3, null);
      
      
   }

   public String getValue() {
      return this.empty;
   }

   @Override
   public String toString() {
      return this.empty;
   }

   public StringSetting(String nameText, String str, String nameText2, Module module4, Supplier supplier) {
      super(module4, nameText, supplier);
      
      
      this.customGuiTextField = new CustomGuiTextField(0, Minecraft.getMinecraft().fontRendererObj, 0.0F, 0.0F, 0.0F, 0.0F);
      this.animationTimer = new AnimationTimer();
      this.nameText = nameText;
      this.nameText2 = nameText2;
      this.updateString(str);
   }

   public StringSetting(String str, String str2, Module module5, Supplier supplier2) {
      this(str, str2, null, module5, supplier2);
      
      
   }
}
