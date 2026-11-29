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

public final class GuiDone extends GuiScreen {
   public transient FontRenderer fontRenderer = Minecraft.getMinecraft().fontRendererObj;
   private transient GuiTextField guiTextField;
   private transient String labelText;
   private transient GuiScreen guiScreen;
   private transient GuiTextField guiTextField2;

   public GuiDone(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   private BufferedReader resolveBufferedReader(String str) throws Exception, FileNotFoundException {
      return new BufferedReader(new InputStreamReader(new URL(str).openStream()));
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, 200, "Done"));
   }

   @Override
   public void actionPerformed(GuiButton guiButton) {
      
      
      int value = ((guiButton.enabled) ? 1 : 0);
      if (!guiButton.enabled) {
            return;
         }

         value = guiButton.id;

      if (value == 1) {
         this.mc.displayGuiScreen(this.guiScreen);
      }
   }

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
      this.processFontRenderer2(this.mc.fontRendererObj, "To use the alt direct login feature,", this.width / 2, 20.0F, -1);
      this.processFontRenderer2(this.mc.fontRendererObj, "grab your alt from wherever and simply", this.width / 2, 30.0F, -1);
      this.processFontRenderer2(this.mc.fontRendererObj, "copy and paste the email/username and", this.width / 2, 40.0F, -1);
      this.processFontRenderer2(this.mc.fontRendererObj, "password into a combo field. (username:password)", this.width / 2, 50.0F, -1);
      this.processFontRenderer2(this.mc.fontRendererObj, "Next, press the 'Add/Login' button and if", this.width / 2, 70.0F, -1);
      this.processFontRenderer2(this.mc.fontRendererObj, "you had the correct credentials, the", this.width / 2, 80.0F, -1);
      this.processFontRenderer2(this.mc.fontRendererObj, "new username will show up at the top, left", this.width / 2, 90.0F, -1);
      this.processFontRenderer2(this.mc.fontRendererObj, "corner of the main menu.", this.width / 2, 100.0F, -1);
      this.processFontRenderer2(this.mc.fontRendererObj, "If you do not have the password, you will not be logged", this.width / 2, 120.0F, -1);
      this.processFontRenderer2(this.mc.fontRendererObj, "into an account no matter what.", this.width / 2, 130.0F, -1);
      this.processFontRenderer2(this.mc.fontRendererObj, "Make sure not to log in too many times too quickly,", this.width / 2, 150.0F, -1);
      this.processFontRenderer2(this.mc.fontRendererObj, "because if you do, you may get locked out of", this.width / 2, 160.0F, -1);
      this.processFontRenderer2(this.mc.fontRendererObj, "mojang login servers from 10 mins to 10 hours. (VPN is advised)", this.width / 2, 170.0F, -1);
      super.drawScreen(mouseX, mouseY, partialTicks);
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      
      if (typedChar == '\r') {
         this.actionPerformed(this.buttonList.get(0));
      }
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      super.mouseClicked(mouseX, mouseY, mouseButton);
   }
}
