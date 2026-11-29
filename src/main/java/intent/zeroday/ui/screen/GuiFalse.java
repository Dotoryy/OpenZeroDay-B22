package intent.zeroday.ui.screen;
import java.security.Key;
import java.util.List;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Module;
import intent.zeroday.util.GuiFalseZeroDevelop;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;

public final class GuiFalse extends GuiScreen {
   private static File modules;
   private static File status;
   private transient GuiTextField guiTextField;
   private transient GuiTextField guiTextField2;
   
   
   private transient GuiScreen guiScreen;
   private transient String labelText;
   
   public transient FontRenderer fontRenderer = Minecraft.getMinecraft().fontRendererObj;

   @Override
   public void actionPerformed(GuiButton guiButton) {
      
      
      
      
      if (guiButton.enabled) {
         if (guiButton.id == 1) {
            this.mc.displayGuiScreen(this.guiScreen);
            updateState();
         }

         if (guiButton.id == 5473) {
            ArrayList list = new ArrayList();

            for (Module module2 : ZeroDayClient.getModules()) {
               if (module2.isEnabled()) {
                  module2.toggle();
               }

               list.add(String.valueOf(module2.getName()) + ":" + module2.getKeyBind() + ":" + "false");
            }

            GuiFalseZeroDevelop.writeFile(modules, list, true);
         }

         if (guiButton.id == 1738) {
            ArrayList list2 = new ArrayList();

            for (Module module3 : ZeroDayClient.getModules()) {
               list2.add(String.valueOf(module3.getName()) + ":" + "0" + ":" + module3.isEnabled());
            }

            GuiFalseZeroDevelop.writeFile(modules, list2, true);
         }

         if (guiButton.id == 999) {
            ArrayList list3 = new ArrayList();
            GuiFalseZeroDevelop.writeFile(modules, list3, true);
            ArrayList list4 = new ArrayList();
            GuiFalseZeroDevelop.writeFile(status, list4, true);
            System.exit(1);
         }
      }
   }

   public static final void updateState() {
        
        List<String> list = GuiFalseZeroDevelop.resolveList(modules);
        for (String str : list) {
            try {
                String[] stringArray = str.split(":");
                String str2 = stringArray[0];
                String str3 = stringArray[1];
                String str4 = stringArray[2];
                int value = Integer.parseInt(str3);
                for (Module module : ZeroDayClient.getModules()) {
                    if (!str2.equalsIgnoreCase(module.getName())) continue;
                    module.keyBind = value;
                    if (!str4.equalsIgnoreCase("true") || module.isEnabled()) continue;
                    {
                        module.toggle();
                    }
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, 200, "Done"));
      this.buttonList.add(new GuiButton(5473, this.width / 2 - 100, 100, "Disable all Toggled Hacks"));
      this.buttonList.add(new GuiButton(1738, this.width / 2 - 100, 124, "Clear All Binds"));
      this.buttonList.add(new GuiButton(999, this.width / 2 - 100, 148, "Reset Client"));
   }

   

   static {
      modules = GuiFalseZeroDevelop.resolveFile3("Modules");
      status = GuiFalseZeroDevelop.resolveFile3("Status");
   }




   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      super.mouseClicked(mouseX, mouseY, mouseButton);
   }

   public GuiFalse(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      
      if (typedChar == '\r') {
         this.actionPerformed(this.buttonList.get(0));
      }
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   private BufferedReader resolveBufferedReader(String str) throws Exception, FileNotFoundException {
      return new BufferedReader(new InputStreamReader(new URL(str).openStream()));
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
      this.processFontRenderer2(this.mc.fontRendererObj, "Leaving some hacks enabled can cause crashes when", this.width / 2, 50.0F, -1);
      this.processFontRenderer2(this.mc.fontRendererObj, "reopening the game, or reloading a world. In order to", this.width / 2, 60.0F, -1);
      this.processFontRenderer2(this.mc.fontRendererObj, "fix these crashes, you may need to use the following", this.width / 2, 70.0F, -1);
      this.processFontRenderer2(this.mc.fontRendererObj, "buttons.", this.width / 2, 80.0F, -1);
      super.drawScreen(mouseX, mouseY, partialTicks);
   }
}
