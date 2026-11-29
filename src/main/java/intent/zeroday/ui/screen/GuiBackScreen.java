package intent.zeroday.ui.screen;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.Keyboard;

public final class GuiBackScreen extends GuiScreen {
   public transient GuiTextField guiTextField;
   private transient GuiTextField guiTextField2;
   private transient String labelText;
   private transient GuiTextField guiTextField3;
   public static ArrayList<String> entries = new ArrayList<>();
   public transient FontRenderer fontRenderer;
   public transient boolean hasInputStream = false;
   public static String labelText2;
   private transient GuiScreen guiScreen;
   public static ArrayList<String> entries2 = new ArrayList<>();

   private BufferedReader resolveBufferedReader(String str) throws Exception, FileNotFoundException {
      return new BufferedReader(new InputStreamReader(new URL(str).openStream()));
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.hasInputStream = false;
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(1, this.width / 2 - 75, this.height / 2 + 20, 150, 20, "Back"));
      this.buttonList.add(new GuiButton(2, this.width / 2 - 75, this.height / 2 - 40, 150, 20, "Find"));
      int value = this.width / 2 - 75;
      this.guiTextField = new GuiTextField(3, Minecraft.getMinecraft().fontRendererObj, value, this.height / 2 - 10, 150, 20);
   }

   public GuiBackScreen(GuiScreen guiScreen2) {
      this.fontRenderer = Minecraft.getMinecraft().fontRendererObj;
      this.guiScreen = guiScreen2;
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      super.mouseClicked(mouseX, mouseY, mouseButton);
      this.guiTextField.mouseClicked(mouseX, mouseY, mouseButton);
   }

   @Override
   public void actionPerformed(GuiButton guiButton) {
      
      
      
      if (guiButton.enabled) {
         if (guiButton.id == 1) {
            this.mc.displayGuiScreen(this.guiScreen);
         }

         if (guiButton.id == 2) {
            String str = "";
            if (!this.guiTextField.getText().isEmpty()) {
               try {
                  URL urL = new URL("https://pastebin.com/raw/" + this.guiTextField.getText());
                  URLConnection urlConnection = urL.openConnection();
                  BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));

                  String readLine;
                  while ((readLine = bufferedReader.readLine()) != null) {
                     entries.add(readLine);
                  }

                  urL = new URL("https://pastebin.com/" + this.guiTextField.getText());
                  urlConnection = urL.openConnection();
                  bufferedReader = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));

                  while ((readLine = bufferedReader.readLine()) != null) {
                     String str2;
                     String str3;
                     try {
                        str2 = readLine;
                        str3 = "<title>";
                     } catch (Exception ex) {
                        throw ex;
                     }

                     if (str2.contains(str3)) {
                        str = readLine.split("<title>")[1].split(" ")[0];
                     }
                  }
               } catch (Exception ex2) {
                  ex2.printStackTrace();
                  this.hasInputStream = true;
               }

               this.mc.displayGuiScreen(new GuiSaveAs(this, str));
            } else {
               this.hasInputStream = true;
            }
         }
      }
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      this.applyLong6();
      new ScaledResolution(this.mc);
      this.guiTextField.drawTextBox();
      if (this.guiTextField.getText().isEmpty() && !this.guiTextField.isFocused()) {
         this.processFontRenderer(
            this.mc.fontRendererObj,
            "Config Code",
            this.width / 2 - this.mc.fontRendererObj.getStringWidth("Config Code") / 2,
            this.height / 2 - this.mc.fontRendererObj.FONT_HEIGHT / 2,
            -7829368
         );
      }

      if (this.hasInputStream) {
         this.mc
            .fontRendererObj
            .drawStringWithShadow(
               "\u00a7cError, Config not found.",
               this.width / 2 - this.mc.fontRendererObj.getStringWidth("Error, Config not found.") / 2,
               this.height / 2 - 60,
               -1
            );
      }

      super.drawScreen(mouseX, mouseY, partialTicks);
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      
      if (keyCode != 200 && keyCode != 208 && keyCode != 57) {
         this.guiTextField.textboxKeyTyped(typedChar, keyCode);
      }
   }
}
