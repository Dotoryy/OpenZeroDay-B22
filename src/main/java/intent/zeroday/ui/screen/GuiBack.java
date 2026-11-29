package intent.zeroday.ui.screen;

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

public final class GuiBack extends GuiScreen {
   private transient String labelText;
   private transient GuiTextField guiTextField;
   private transient GuiTextField guiTextField2;
   public transient FontRenderer fontRenderer = Minecraft.getMinecraft().fontRendererObj;
   private transient GuiScreen guiScreen;

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      this.drawDefaultBackground();
      ScaledResolution scaledRes = new ScaledResolution(this.mc);
      this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/background.png"));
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
      this.processFontRenderer2(this.mc.fontRendererObj, "Here you can find the client help!", this.width / 2, 50.0F, -1);
      super.drawScreen(mouseX, mouseY, partialTicks);
   }

   public GuiBack(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, 200, "Back"));
      this.buttonList.add(new GuiButton(2, this.width / 2 - 100, 100, "Is Client Crashing?"));
      this.buttonList.add(new GuiButton(3, this.width / 2 - 100, 124, "How to use 'Alts'"));
      this.buttonList.add(new GuiButton(4, this.width / 2 - 100, 148, "Module Info"));
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      super.mouseClicked(mouseX, mouseY, mouseButton);
   }

   private BufferedReader resolveBufferedReader(String str) throws Exception, FileNotFoundException {
      return new BufferedReader(new InputStreamReader(new URL(str).openStream()));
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

            byte byteData2 = 2;
            int value2 = guiButton.id;
            if (value2 == byteData2) {
               this.mc.displayGuiScreen(new GuiFalse(this));
            }

            byte byteData3 = 3;
            int value3 = guiButton.id;
            if (value3 == byteData3) {
               this.mc.displayGuiScreen(new GuiDone(this));
            }

            if (guiButton.id == 4) {
               this.mc.displayGuiScreen(new GuiBackModule(this));
            }
         }
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }
}
