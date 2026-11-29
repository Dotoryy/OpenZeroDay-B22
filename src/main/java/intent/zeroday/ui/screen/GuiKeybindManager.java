package intent.zeroday.ui.screen;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.ui.clickgui.GuiTabClickGui;
import intent.zeroday.util.ClickGuiModuleButton;
import java.io.IOException;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.input.Keyboard;

public final class GuiKeybindManager extends GuiScreen {
   private transient int offsetPx;
   private transient int keyBindJump;
   transient int offsetPx2 = 0;
   transient GuiButton guiButton;
   public static boolean hasButtonList;
   public static String labelText = "";

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      new ScaledResolution(this.mc);
      this.processFontRenderer2(this.fontRendererObj, I18n.format("Bind " + ClickGuiModuleButton.textValue), this.width / 2, 40.0F, 16777215);
      this.processFontRenderer2(
         this.fontRendererObj,
         I18n.format("Current Key: " + Keyboard.getKeyName(ZeroDayClient.resolveModule(ClickGuiModuleButton.textValue).keyBind)),
         this.width / 2,
         110.0F,
         16777215
      );
      super.drawScreen(mouseX, mouseY, partialTicks);
   }

   @Override
   public void initGui() {
      
      
      
      byte byteData = ((byte) ((((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).hudBlurSetting.isEnabled()) ? 1 : 0));
      if (byteData != 0 && OpenGlHelper.shadersSupported && this.mc.getRenderViewEntity() instanceof EntityPlayer) {
            if (this.mc.entityRenderer.theShaderGroup != null) {
               this.mc.entityRenderer.theShaderGroup.deleteShaderGroup();
            }

            this.mc.entityRenderer.loadShader(EntityRenderer.shaderResourceLocations[18]);
         }

         this.mc.gameSettings.keyBindForward.pressed = false;
         this.mc.gameSettings.keyBindLeft.pressed = false;
         this.mc.gameSettings.keyBindBack.pressed = false;
         this.mc.gameSettings.keyBindRight.pressed = false;
         this.mc.gameSettings.keyBindJump.pressed = false;
         this.keyBindJump = 0;
         this.buttonList.clear();
         byteData = -16;

      byte byteData2 = byteData;
      this.buttonList
         .add(
            new GuiButton(
               0, this.width / 2 - 54, this.height / 4 + 80 + byteData2, 108, 20, I18n.format(!hasButtonList ? "Re-Bind" : "Binding - Press a Key")
            )
         );
      this.buttonList.add(new GuiButton(1, this.width / 2 - 54, this.height / 4 + 140 + byteData2, 108, 20, I18n.format("Done")));
      this.buttonList.add(new GuiButton(2, this.width / 2 - 54, this.height / 4 + 110 + byteData2, 108, 20, I18n.format("Un-Bind")));
   }

   @Override
   public void updateScreen() {
      
      super.updateScreen();
      this.offsetPx++;
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) throws IOException {
      
      if (hasButtonList) {
         this.buttonList.clear();
         this.initGui();
         ZeroDayClient.resolveModule(ClickGuiModuleButton.textValue).keyBind = keyCode;
         hasButtonList = false;
         ZeroDayClient.updateState7();
         this.buttonList.clear();
         this.initGui();
      }
   }

   @Override
   public void onGuiClosed() {
      this.mc.entityRenderer.theShaderGroup = null;
      hasButtonList = false;
      ZeroDayClient.updateState7();
   }

   @Override
   public void actionPerformed(GuiButton guiButton2) throws IOException {
      
      
      
      switch (guiButton2.id) {
         case 0:
            hasButtonList = !hasButtonList;
            this.buttonList.clear();
            this.initGui();
            break;
         case 1:
            hasButtonList = false;
            this.mc.displayGuiScreen(new GuiTabClickGui());
            break;
         case 2:
            ZeroDayClient.resolveModule(ClickGuiModuleButton.textValue).keyBind = 0;
            hasButtonList = false;
            this.buttonList.clear();
            this.initGui();
      }
   }
}
