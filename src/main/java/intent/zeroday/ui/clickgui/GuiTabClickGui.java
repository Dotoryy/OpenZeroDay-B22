package intent.zeroday.ui.clickgui;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.ui.component.GuiTabCategoryHelper;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.player.EntityPlayer;

public final class GuiTabClickGui extends GuiScreen {
   private static List<GuiTabCategoryHelper> entries = new CopyOnWriteArrayList<>();
   public static boolean hasEntityRenderer;
   public static boolean activeState = false;

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   public GuiTabClickGui() {
      super();
      
      
      
      this.width = 100;
      this.height = 18;
      boolean enabled = activeState;
      if (!activeState) {
            entries.add(new GuiTabClickGui$1(this, "Combat", Category.COMBAT, 15, 40, this.width, this.height, false));
         }

         enabled = activeState;

      if (!enabled) {
            entries.add(new GuiTabClickGui$2(this, "Render", Category.RENDER, 15, 20, this.width, this.height, false));
         }

         enabled = activeState;

      if (!enabled) {
            entries.add(new GuiTabClickGui$3(this, "Movement", Category.MOVEMENT, 15, 60, this.width, this.height, false));
         }

         enabled = activeState;

      if (!enabled) {
            entries.add(new GuiTabClickGui$4(this, "Player", Category.PLAYER, 15, 80, this.width, this.height, false));
         }

         enabled = activeState;

      if (!enabled) {
            entries.add(new GuiTabClickGui$5(this, "Ghost", Category.GHOST, 150, 20, this.width, this.height, false));
         }

         enabled = activeState;

      if (!enabled) {
            entries.add(new GuiTabClickGui$6(this, "ZeroDays", Category.ZERODAYS, 150, 50, this.width, this.height, false));
         }

         enabled = activeState;

      if ((!enabled)) {
         entries.add(new GuiTabClickGui$7(this, "Memes", Category.MEME, 150, 80, this.width, this.height, false));
      }
   }

   @Override
   public void onGuiClosed() {
      this.mc.entityRenderer.theShaderGroup = null;
      hasEntityRenderer = false;
   }

   @Override
   public void initGui() {
      
      hasEntityRenderer = true;
      if (((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).hudBlurSetting.isEnabled()
         && OpenGlHelper.shadersSupported
         && this.mc.getRenderViewEntity() instanceof EntityPlayer) {
         if (this.mc.entityRenderer.theShaderGroup != null) {
            this.mc.entityRenderer.theShaderGroup.deleteShaderGroup();
         }

         this.mc.entityRenderer.loadShader(EntityRenderer.shaderResourceLocations[18]);
      }
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
      

      for (GuiTabCategoryHelper guiTabCategoryHelper : entries) {
         guiTabCategoryHelper.handleIndex3(mouseX, mouseY, mouseButton);
      }
   }

   public static final List<GuiTabCategoryHelper> getEntries() {
      return entries;
   }

   private int resolveIndex(double amountD) {
      double absVal = Math.abs(amountD);
      int value;
      double amountD2 = absVal - (value = (int)absVal);
      if (amountD2 < 0.5) {
         return amountD < 0.0 ? -value : value;
      } else {
         return amountD < 0.0 ? -value + 1 : value + 1;
      }
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      for (GuiTabCategoryHelper guiTabCategoryHelper2 : entries) {
         guiTabCategoryHelper2.handleIndex(mouseX, mouseY, state);
      }
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      

      for (GuiTabCategoryHelper guiTabCategoryHelper3 : entries) {
         guiTabCategoryHelper3.renderIndex(mouseX, mouseY, partialTicks);
      }

      activeState = true;
   }
}
