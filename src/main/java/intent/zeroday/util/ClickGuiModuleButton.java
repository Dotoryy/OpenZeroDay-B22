package intent.zeroday.util;
import intent.zeroday.ui.component.ClickGuiRectComponent;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.ui.screen.GuiKeybindManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;

public final class ClickGuiModuleButton extends ClickGuiRectComponent {
   private static boolean activeState;
   private transient float renderPos;
   public static int keyBind;
   private transient Module module;
   private transient Category category;
   private transient boolean expanded;
   public static String textValue;
   private transient float renderPos2;

   public boolean canAcceptIndex(int value, int value2) {
      return value >= this.getCount2() + this.getCount3() - 18
         && value <= this.getCount2() + this.getCount3()
         && value2 >= this.getCount()
         && value2 <= this.getCount() + 16;
   }

   public Module getModule() {
      return this.module;
   }

   @Override
   public void handleIndex(int posX, int posY, int posZ) {
      
      
      if (posZ == 0 && this.canAcceptIndex2(posX, posY)) {
         this.getModule().toggle();
      }

      if (posZ == 1 && this.canAcceptIndex2(posX, posY)) {
         textValue = this.getModule().getName();
         keyBind = this.getModule().getKeyBind();
         Minecraft.getMinecraft().displayGuiScreen(new GuiKeybindManager());
      }
   }

   public Category getCategory() {
      return this.category;
   }

   @Override
   public void renderIndex(int value, int value2, float amountF) {
      
      
      
      
      
      float textWidth = Minecraft.getMinecraft().fontRendererObj.getStringWidth(this.getString());
      
      this.module.isEnabled();
      ScaledResolution scaledRes = new ScaledResolution(Minecraft.getMinecraft());
      if (this.canAcceptIndex2(value, value2)) {
         Gui.processInt14(
            this.getCount2() + this.getCount3() + 96 > scaledRes.getScaledWidth()
               ? this.getCount2() + this.getCount3() - 182
               : this.getCount2() + this.getCount3() + 97,
            value2 - 6,
            this.getCount2() + this.getCount3() + 7 > scaledRes.getScaledWidth() - 89
               ? this.getCount2() + this.getCount3() - 92
               : this.getCount2() + this.getCount3() + 7,
            value2 + 6,
            -1895825408
         );
         Minecraft.getMinecraft()
            .fontRendererObj
            .drawStringWithShadow(
               "Right Click to Bind",
               this.getCount2() + 96 + Minecraft.getMinecraft().fontRendererObj.getStringWidth("Right Click to Bind") > scaledRes.getScaledWidth()
                  ? this.getCount2() - 95
                  : this.getCount2() + 94,
               value2 - 4,
               -1
            );
         Gui.processInt14(
            this.getCount2() - 2,
            this.getCount() + 0,
            this.getCount2() + this.getCount3() + 4,
            this.getCount() + 17,
            -1895825408
         );
      }

      if (this.module.isEnabled()) {
         Minecraft.getMinecraft()
            .fontRendererObj
            .computeIntFromString(
               this.getString(),
               this.getCount2() + 5,
               this.getCount() + 5,
               this.module.isEnabled() ? ZeroDayClient.getIndex2() : -1
            );
      } else {
         Minecraft.getMinecraft()
            .fontRendererObj
            .computeIntFromString(
               this.getString(),
               this.getCount2() + 5,
               this.getCount() + 5,
               this.module.isEnabled() ? ZeroDayClient.getIndex2() : -1
            );
      }
   }

   public boolean isActive() {
      return this.getModule().isEnabled();
   }

   public void setModule(Module module2) {
      this.module = module2;
   }

   public String getString() {
      return this.getModule().getName();
   }

   public ClickGuiModuleButton(Module module3, Category category2) {
      this.setModule(module3);
      this.setCategory(category2);
   }

   public boolean canAcceptIndex2(int value, int value2) {
      return value >= this.getCount2()
         && value <= this.getCount2() + this.getCount3()
         && value2 >= this.getCount()
         && value2 <= this.getCount() + 16;
   }

   public void setCategory(Category category3) {
      this.category = category3;
   }

   @Override
   public int getIndex() {
      return 16;
   }
}
