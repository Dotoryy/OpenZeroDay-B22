package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

public final class Hotbar extends Module {
   public transient NumberSetting armorYSetting;
   public transient BooleanSetting pingSetting;
   public transient BooleanSetting coordsSetting;
   public transient BooleanSetting armorSetting;
   public transient BooleanSetting fPSSetting;
   public transient ModeSetting zeroDaySetting;
   public transient BooleanSetting iRCSetting;
   public transient BooleanSetting chunkSetting;
   public transient BooleanSetting uIDSetting;
   public transient NumberSetting armorXSetting;
   public static boolean activeState = false;
   public transient BooleanSetting usernameSetting;
   public transient BooleanSetting bPSSetting;
   public transient BooleanSetting timeSetting;
   public transient BooleanSetting tPSSetting;
   transient ScaledResolution scaledResolution;

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void onEnable() {
      
      activeState = true;
      this.toggle();
   }

   public Hotbar() {
      super("Hotbar", "Control modded hotbar features.", 0, -597760, Category.RENDER);
      
      
      
      this.armorSetting = new BooleanSetting("Armor", true, this);
      this.fPSSetting = new BooleanSetting("FPS", true, this);
      this.coordsSetting = new BooleanSetting("Coords", true, this);
      this.chunkSetting = new BooleanSetting("Chunk", false, this);
      this.bPSSetting = new BooleanSetting("BPS", true, this);
      this.tPSSetting = new BooleanSetting("TPS", false, this);
      this.pingSetting = new BooleanSetting("Ping", true, this);
      this.timeSetting = new BooleanSetting("Time", true, this);
      this.uIDSetting = new BooleanSetting("UID", true, this);
      this.usernameSetting = new BooleanSetting("Username", false, this);
      this.iRCSetting = new BooleanSetting("IRC", true, this);
      this.scaledResolution = new ScaledResolution(Minecraft.getMinecraft());
      this.armorXSetting = new NumberSetting(
         "Armor X", 0.0, -this.scaledResolution.getScaledWidth(), this.scaledResolution.getScaledWidth(), 1.0, this
      );
      this.armorYSetting = new NumberSetting(
         "Armor Y", 0.0, -this.scaledResolution.getScaledHeight(), this.scaledResolution.getScaledHeight(), 1.0, this
      );
      this.zeroDaySetting = new ModeSetting("Hotbar", "ZeroDay", this, "Default", "German", "ZeroDay");
      this.updateState13();
   }
}
