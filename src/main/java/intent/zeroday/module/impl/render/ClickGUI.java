package intent.zeroday.module.impl.render;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import net.minecraft.client.Minecraft;
import intent.zeroday.ui.screen.GuiModernClickGui;

public final class ClickGUI extends Module {
   public transient NumberSetting panelHeightSetting;
   public transient NumberSetting panelWidthSetting;
   public transient NumberSetting blurStrengthSetting;
   public static boolean activeState = false;
   public transient BooleanSetting tooltipsSetting;
   public static boolean activeState2 = false;
   public transient BooleanSetting backgroundBlurSetting;
   public transient ModeSetting noneSetting;
   public transient BooleanSetting darkenBackgroundSetting;
   public transient BooleanSetting backgroundHueSetting;
   public transient BooleanSetting swingyDragSetting;

   public static final void updateState2() {
      
      
      mc.displayGuiScreen(ZeroDayClient.guiClickGui);
   }

   private Boolean getBoolean() {
      return this.backgroundBlurSetting.isActive();
   }

   public ClickGUI() {
      super("ClickGUI", "Manage hacks in style on the ClickGUI.", 54, -597760, Category.RENDER);
      
      
      
      this.panelWidthSetting = new NumberSetting("Panel Width", 120.0, 120.0, 200.0, 10.0, this);
      this.panelHeightSetting = new NumberSetting("Panel Height", 270.0, 150.0, 400.0, 10.0, this);
      this.swingyDragSetting = new BooleanSetting("Swingy Drag", true, this);
      this.tooltipsSetting = new BooleanSetting("Tooltips", true, this);
      this.darkenBackgroundSetting = new BooleanSetting("Darken Background", true, this);
      this.backgroundHueSetting = new BooleanSetting("Background Hue", true, this);
      this.backgroundBlurSetting = new BooleanSetting("Background Blur", true, this);
      this.blurStrengthSetting = new NumberSetting("Blur Strength", 15.0, 1.0, 30.0, 1.0, this, this::getBoolean);
      this.noneSetting = new ModeSetting("Drop Shadow", "Soft", this, "Normal", "Soft", "None");
      this.updateState13();
   }

   @Override
   public void onEnable() {
      
      
      
      
      Minecraft mcClient = mc;
      if (mc.theWorld == null) {
            return;
         }

         mcClient = mc;

      mcClient.displayGuiScreen(ZeroDayClient.guiModernClickGui = new GuiModernClickGui(mc.currentScreen));
      this.setEnabled(false);
   }
}
