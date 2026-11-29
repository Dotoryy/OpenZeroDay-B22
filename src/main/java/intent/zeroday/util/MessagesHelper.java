package intent.zeroday.util;
import intent.zeroday.ui.component.GuiClickHelper;
import intent.zeroday.ui.component.GuiClickRoundHelper;
import intent.zeroday.ui.component.GuiZeroClickGUI;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.ui.screen.GuiMainMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;

public final class MessagesHelper extends GuiClickHelper {
   private transient ModeSetting modeSetting;
   private transient int guiClickAnimationTimer;
   private transient int guiClickAnimationTimer2;
   private transient GuiZeroClickGUI guiZeroClickGUI;
   public transient AnimationTimer animationTimer = new AnimationTimer();
   private transient int count;
   private transient boolean active;

   @Override
   public void handleIndex(int posX, int posY, int posZ) {
      
      
      if (this.canAcceptIndex(posX, posY) && posZ == 0 && this.guiZeroClickGUI.hasModule) {
         this.modeSetting.cycle();
         if (this.modeSetting.getMode().equals("Messages") && this.guiZeroClickGUI.module.getName().equals("Speak")) {
            Minecraft.getMinecraft().displayGuiScreen(new GuiMainMenu(Minecraft.getMinecraft().currentScreen));
         }

         if (this.modeSetting.getMode().equals("Blueprint") && this.guiZeroClickGUI.module.getName().equals("AutoBuild")) {
            ZeroDayClient.guiAutoBuildEditor.mainMenuText = "Main Menu";
            Minecraft.getMinecraft().displayGuiScreen(ZeroDayClient.guiAutoBuildEditor);
         }
      }
   }

   public boolean canAcceptIndex(int value, int value2) {
      float output = ((GuiClickRoundHelper)this.guiZeroClickGUI.guiClickAnimationTimer).animationTimer.getOutput();
      return value > this.guiClickAnimationTimer
         && value < this.guiClickAnimationTimer + 88
         && value2 > this.guiClickAnimationTimer2 - output
         && value2 < this.guiClickAnimationTimer2 + 13 - output;
   }

   @Override
   public void resetState() {
      
      
      
      
      float output = ((GuiClickRoundHelper)this.guiZeroClickGUI.guiClickAnimationTimer).animationTimer.getOutput();
      if (this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92()
            + this.guiZeroClickGUI.guiClickAnimationTimer.animationTimer2.getOutput()
         > this.guiClickAnimationTimer2 - output) {
         Gui.processDouble9(
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 2,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 1.0F - output,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx() * 1 - 2,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 13.0F - output,
            this.active ? -1872732064 : -1874837440
         );
         
         GL11.glPushMatrix();
         
         if (!((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).defaultSetting.getMode().equals("Custom")) {
            Minecraft.getMinecraft()
               .fontRendererObj
               .drawStringWithShadow(
                  this.modeSetting.getNameText() + ": " + this.modeSetting.getMode(),
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 4,
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 2.0F + 1.0F - output,
                  -1
               );
         } else {
            FontManager.customFontRenderer15
               .resolveIndex9(
                  this.modeSetting.getNameText() + ": " + this.modeSetting.getMode(),
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 4,
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 2.0F + 1.0F - output,
                  -1
               );
         }

         GL11.glPopMatrix();
      }
   }

   public MessagesHelper(ModeSetting modeSetting2, GuiZeroClickGUI guiZeroClickGUI2, int count) {
      this.modeSetting = modeSetting2;
      this.guiZeroClickGUI = guiZeroClickGUI2;
      this.guiClickAnimationTimer = guiZeroClickGUI2.guiClickAnimationTimer.getOffsetPx8() + guiZeroClickGUI2.guiClickAnimationTimer.getOffsetPx();
      this.guiClickAnimationTimer2 = guiZeroClickGUI2.guiClickAnimationTimer.getOffsetPx92() + guiZeroClickGUI2.offsetPx3;
      this.count = count;
   }

   @Override
   public void handleIndex2(int value, int value2) {
      this.active = this.canAcceptIndex(value, value2);
      this.guiClickAnimationTimer2 = this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + (int)this.animationTimer.getOutput();
      this.guiClickAnimationTimer = this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8();
   }

   @Override
   public void updateIndex(int count) {
      this.count = count;
   }

   @Override
   public void updateAngle(float amountF) {
      this.animationTimer.interpolate(this.count, 2.0F);
   }
}
