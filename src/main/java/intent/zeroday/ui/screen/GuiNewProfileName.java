package intent.zeroday.ui.screen;

import intent.zeroday.command.impl.ConfigCommand;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.Keyboard;

public final class GuiNewProfileName extends GuiScreen {
   public static String labelText;
   public static ArrayList<String> entries = new ArrayList<>();
   public transient boolean expanded = false;
   private transient String labelText2;
   private transient GuiScreen guiScreen;
   private transient GuiTextField guiTextField;
   public transient GuiTextField guiTextField2;
   public static ArrayList<String> entries2 = new ArrayList<>();
   public transient FontRenderer fontRenderer = Minecraft.getMinecraft().fontRendererObj;
   private transient GuiTextField guiTextField3;

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      this.applyLong6();
      
      new ScaledResolution(this.mc);
      this.guiTextField2.drawTextBox();
      GuiNewProfileName guiNewProfileName = this;
      if (this.guiTextField2.getText().isEmpty() && !this.guiTextField2.isFocused()) {
            this.processFontRenderer(
               this.mc.fontRendererObj,
               "New Profile Name",
               this.width / 2 - this.mc.fontRendererObj.getStringWidth("New Profile Name") / 2,
               this.height / 2 - this.mc.fontRendererObj.FONT_HEIGHT / 2,
               -7829368
            );
         }

         guiNewProfileName = this;

      guiNewProfileName.drawScreen(mouseX, mouseY, partialTicks);
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   private BufferedReader resolveBufferedReader(String str) throws Exception, FileNotFoundException {
      return new BufferedReader(new InputStreamReader(new URL(str).openStream()));
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      
      if (keyCode != 200 && keyCode != 208 && keyCode != 57) {
         this.guiTextField2.textboxKeyTyped(typedChar, keyCode);
      }
   }

   public GuiNewProfileName(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.expanded = false;
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(1, this.width / 2 - 75, this.height / 2 + 20, 150, 20, "Back"));
      this.buttonList.add(new GuiButton(2, this.width / 2 - 75, this.height / 2 - 40, 150, 20, "Save"));
      int value = this.width / 2 - 75;
      this.guiTextField2 = new GuiTextField(3, Minecraft.getMinecraft().fontRendererObj, value, this.height / 2 - 10, 150, 20);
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
               ConfigCommand.writeString3(this.guiTextField2.getText());
               this.mc.displayGuiScreen(this.guiScreen);
            }
         }
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      super.mouseClicked(mouseX, mouseY, mouseButton);
      this.guiTextField2.mouseClicked(mouseX, mouseY, mouseButton);
   }
}
