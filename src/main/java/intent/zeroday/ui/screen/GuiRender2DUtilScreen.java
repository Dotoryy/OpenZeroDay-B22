package intent.zeroday.ui.screen;

import intent.zeroday.module.impl.player.RemoteDesktop;
import intent.zeroday.ui.font.CustomFontRenderer;
import intent.zeroday.ui.widget.CustomGuiTextField;
import intent.zeroday.browser.GuiDiscordHelper;
import intent.zeroday.browser.GuiDiscordHelperUtil;
import intent.zeroday.util.render.Render2DUtil;
import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;

public abstract class GuiRender2DUtilScreen extends GuiScreen implements Render2DUtil {
   protected transient List<GuiDiscordHelper> entries3;
   public transient boolean hasViewHeight2;
   public static GuiDiscordHelperUtil guiDiscordHelperUtil = new GuiRender2DUtilScreen$1();
   public static int offsetPx6;
   public static Minecraft minecraft = Minecraft.getMinecraft();
   public transient GuiScreen guiScreen;
   public static int insideWindow;
   public transient boolean expanded2;
   public transient List<CustomGuiTextField> entries4 = new ArrayList<>();

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      
      
      this.handleIndex(insideWindow, offsetPx6, GuiRender2DUtilScreen$StateType.TYPE, -1, typedChar, keyCode);
      boolean enabled = false;

      for (CustomGuiTextField customGuiTextField : this.entries4) {
         if (customGuiTextField.isFocused()) {
            enabled = true;
         }
      }

      this.entries4.forEach(((customGuiTextField2) -> GuiRender2DUtilScreen.handleChar(typedChar, keyCode, customGuiTextField2)));
      if (!enabled) {
         if (isKeyComboCtrlV(keyCode)) {
            try {
               String transferData = (String)Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null).getTransferData(DataFlavor.stringFlavor);
               this.updateString2(transferData);
            } catch (HeadlessException | UnsupportedFlavorException | IOException ex) {
               ex.printStackTrace();
            }
         }
      }
   }

   private static void handleIndex2(int value, CustomGuiTextField customGuiTextField3) {
      customGuiTextField3.handleIndex(insideWindow, offsetPx6, value);
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      
      this.handleIndex(insideWindow, offsetPx6, GuiRender2DUtilScreen$StateType.RELEASE, state, '\u0000', 0);

      for (GuiDiscordHelper guiDiscordHelper : this.entries3) {
         guiDiscordHelper.updateState5();
      }

      this.entries4.forEach((java.util.function.Consumer<intent.zeroday.ui.widget.CustomGuiTextField>) ((intent.zeroday.ui.widget.CustomGuiTextField $zdIn0) -> intent.zeroday.ui.screen.GuiRender2DUtilScreen.handleIndex2(state, $zdIn0)));
   }

   private static void updateCustomGuiTextField(CustomGuiTextField customGuiTextField4) {
      
      customGuiTextField4.renderOverlay();
   }

   public abstract void handleIndex(int value, int value2, GuiRender2DUtilScreen$StateType stateType, int value3, char charCode, int value4);

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
      
      
      
      this.handleIndex(insideWindow, offsetPx6, GuiRender2DUtilScreen$StateType.CLICK, mouseButton, '\u0000', 0);

      for (GuiDiscordHelper guiDiscordHelper2 : this.entries3) {
         if (guiDiscordHelper2.guiDiscordHelperUtil.isActive()) {
            guiDiscordHelper2.updateState3();
         }
      }

      this.entries4.forEach((CustomGuiTextField customGuiTextField8) -> GuiRender2DUtilScreen.handleIndex3(mouseButton, customGuiTextField8));
   }

   public void updateString2(String str) {
   }

   @Override
   public void processFloat2(float amountF) {
      
      
      if (this.expanded2 && this.guiScreen != null) {
         this.guiScreen.processFloat2(amountF);
      }

      this.handleIndex(insideWindow, offsetPx6, GuiRender2DUtilScreen$StateType.TICK, -1, '\u0000', 0);
   }

   private static void handleIndex3(int value, CustomGuiTextField customGuiTextField5) {
      
      customGuiTextField5.mouseClicked(insideWindow, offsetPx6, value);
   }

   public boolean canAcceptString3(String str, CustomFontRenderer font2, float amountF, float amountF2, boolean... booleanValArr) {
      
      
      
      
      return insideWindow >= amountF
         && offsetPx6 >= amountF2
         && insideWindow < amountF + (booleanValArr == null ? font2.resolveIndex4(str) : font2.getStringWidth(str))
         && offsetPx6 < amountF2 + font2.getHeight();
   }

   public void resetState() {
   }

   @Override
   public void processFloat(float amountF) {
      
      if (this.expanded2 && this.guiScreen != null) {
         this.guiScreen.processFloat(amountF);
      }

      this.entries4.forEach(GuiRender2DUtilScreen::updateCustomGuiTextField);
      this.resetState();
   }

   public float transformAngle(float amountF) {
      return amountF + 1.0E-10F;
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      if (!Mouse.isInsideWindow() && !RemoteDesktop.activeState) {
         insideWindow = -1;
         offsetPx6 = -1;
      } else {
         insideWindow = mouseX;
         offsetPx6 = mouseY;
      }

      if (this.expanded2 && this.guiScreen != null) {
         this.guiScreen.drawScreen(this.width + 1, this.height + 1, partialTicks);
         GlStateManager.colorMask(true, true, true, true);
      }

      this.resetState2();
      this.handleIndex(insideWindow, offsetPx6, GuiRender2DUtilScreen$StateType.DRAW, -1, '\u0000', 0);
   }

   private static void handleChar(char charCode, int value, CustomGuiTextField customGuiTextField6) {
      
      customGuiTextField6.textboxKeyTyped(charCode, value);
   }

   public void updateGuiDiscordHelperArray(GuiDiscordHelper... guiDiscordHelperArr) {
      GuiDiscordHelper[] guiDiscordHelperArr2 = guiDiscordHelperArr;
      int length = guiDiscordHelperArr.length;

      for (int idx = 0; idx < length; idx++) {
         GuiDiscordHelper guiDiscordHelper3 = guiDiscordHelperArr2[idx];
         this.entries3.add(guiDiscordHelper3);
      }
   }

   public void updateCustomGuiTextFieldArray(CustomGuiTextField... customGuiTextFieldArr) {
      CustomGuiTextField[] customGuiTextFieldArr2 = customGuiTextFieldArr;
      int length = customGuiTextFieldArr.length;

      for (int idx = 0; idx < length; idx++) {
         CustomGuiTextField customGuiTextField7 = customGuiTextFieldArr2[idx];
         this.entries4.add(customGuiTextField7);
      }
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   public void updateState8() {
      
      
      minecraft.displayGuiScreen(this.guiScreen);
   }

   public void resetState2() {
   }

   @Override
   public void initGui() {
      
      if (this.expanded2 && this.guiScreen != null && !this.hasViewHeight2) {
         this.guiScreen.setWorldAndResolution(minecraft, this.width, this.height);
      }

      this.hasViewHeight2 = false;
   }

   public GuiRender2DUtilScreen() {
      this.entries3 = new ArrayList<>();
      this.hasViewHeight2 = true;
   }
}
