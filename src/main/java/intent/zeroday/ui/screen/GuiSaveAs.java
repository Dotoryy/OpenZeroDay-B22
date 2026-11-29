package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiShadersExtUtil;
import intent.zeroday.util.GuiFalseZeroDevelop;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;

public final class GuiSaveAs extends GuiScreen {
   private transient GuiScreen guiScreen;
   private transient GuiTextField guiTextField;
   public static String labelText;
   private transient GuiTextField guiTextField2;
   public transient boolean expanded = false;
   public transient GuiTextField guiTextField3;
   public transient FontRenderer fontRenderer;
   private transient String labelText2;
   public transient String labelText3 = "";

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      
      
      
      this.drawDefaultBackground();
      
      ScaledResolution scaledRes = new ScaledResolution(this.mc);
      
      this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/nebulalitzoom.jpg"));
      Gui.processDouble10(
         0.0,
         0.0,
         0.0,
         0.0,
         (double)scaledRes.getScaledWidth(),
         (double)scaledRes.getScaledHeight(),
         (double)scaledRes.getScaledWidth(),
         (double)scaledRes.getScaledHeight()
      );
      this.guiTextField3.drawTextBox();
      boolean empty = this.guiTextField3.getText().isEmpty();
      if (empty && !this.guiTextField3.isFocused()) {
            this.processFontRenderer(
               this.mc.fontRendererObj,
               "Save As",
               this.width / 2 - this.mc.fontRendererObj.getStringWidth("Save As") / 2,
               this.height / 2 - this.mc.fontRendererObj.FONT_HEIGHT / 2,
               -7829368
            );
         }

         this.mc
            .fontRendererObj
            .drawStringWithShadow(
               "\u00a7aSuccess, Config Found!",
               this.width / 2 - this.mc.fontRendererObj.getStringWidth("Success, Config Found!") / 2,
               this.height / 2 - 60,
               -1
            );

      super.drawScreen(mouseX, mouseY, partialTicks);
   }

   private BufferedReader resolveBufferedReader(String str) throws Exception, FileNotFoundException {
      return new BufferedReader(new InputStreamReader(new URL(str).openStream()));
   }

   @Override
   public void initGui() {
      
      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(1, this.width / 2 - 37, this.height / 2 + 20, 75, 20, "Back"));
      this.buttonList.add(new GuiButton(2, this.width / 2 - 37, this.height / 2 - 40, 75, 20, "Save"));
      int value = this.width / 2 - 37;
      this.guiTextField3 = new GuiTextField(3, Minecraft.getMinecraft().fontRendererObj, value, this.height / 2 - 10, 75, 20);
      this.guiTextField3.setText(this.labelText3);
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      super.mouseClicked(mouseX, mouseY, mouseButton);
      this.guiTextField3.mouseClicked(mouseX, mouseY, mouseButton);
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   public void actionPerformed(GuiButton guiButton) {
      
      
      
      
      
      boolean enabled = guiButton.enabled;
         if (enabled) {
            byte byteData = 1;
            int value = guiButton.id;
            if (value == byteData) {
               this.mc.displayGuiScreen(this.guiScreen);
            }

            if (guiButton.id == 2) {
               GuiShadersExtUtil.writeString4(GuiFalseZeroDevelop.resolveFile(this.guiTextField3.getText()).getAbsolutePath(), GuiBackScreen.entries);
               this.mc.displayGuiScreen(new GuiConfigManager(this));
            }
         }
   }

   public GuiSaveAs(GuiScreen guiScreen2, String labelText3) {
      this.fontRenderer = Minecraft.getMinecraft().fontRendererObj;
      this.guiScreen = guiScreen2;
      this.labelText3 = labelText3;
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      
      if (keyCode != 200 && keyCode != 208 && keyCode != 57) {
         this.guiTextField3.textboxKeyTyped(typedChar, keyCode);
      }
   }
}
