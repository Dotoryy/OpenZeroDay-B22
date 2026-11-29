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
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.Keyboard;

public final class GuiCancel extends GuiScreen {
   public static String labelText;
   public transient FontRenderer fontRenderer = Minecraft.getMinecraft().fontRendererObj;
   private transient String labelText2;
   private transient GuiScreen guiScreen;
   private transient GuiTextField guiTextField;
   private transient GuiTextField guiTextField2;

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
               GuiShadersExtUtil.canAcceptFile2(GuiFalseZeroDevelop.resolveFile(labelText));
               this.mc.displayGuiScreen(this.guiScreen);
            }
         }
   }

   private BufferedReader resolveBufferedReader(String str) throws Exception, FileNotFoundException {
      return new BufferedReader(new InputStreamReader(new URL(str).openStream()));
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      this.applyLong6();
      new ScaledResolution(this.mc);
      super.drawScreen(mouseX, mouseY, partialTicks);
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      super.mouseClicked(mouseX, mouseY, mouseButton);
   }

   public GuiCancel(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, 200, "Cancel"));
      this.buttonList.add(new GuiButton(2, this.width / 2 - 100, 100, "Confirm Deletion of " + labelText));
   }
}
