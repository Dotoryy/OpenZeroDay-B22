package intent.zeroday.module.impl.player;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import net.minecraft.client.gui.GuiChat;

public final class Baritone extends Module {
   public transient BooleanSetting allowPlaceSetting;
   public transient BooleanSetting allowParkourPlaceSetting;
   public transient NumberSetting followRadiusSetting;
   public transient BooleanSetting allowDownwardSetting;
   public transient BooleanSetting sprintAscendsSetting;
   public transient BooleanSetting legitMineSetting;
   public transient BooleanSetting sprintInWaterSetting;
   public transient BooleanSetting avoidanceSetting;
   public transient BooleanSetting allowBreakSetting;
   public transient BooleanSetting allowParkourSetting;
   public transient BooleanSetting assumeStepSetting;
   public transient NumberSetting axisHeightSetting;
   public transient BooleanSetting assumeJesusSetting;
   public transient BooleanSetting antiCheatCompatibleSetting;
   public transient BooleanSetting allowSprintSetting;
   public transient BooleanSetting assumeScaffoldSetting;
   public transient BooleanSetting assumeNoFallSetting;
   public transient BooleanSetting diagonalDescendSetting;
   public transient BooleanSetting freeLookSetting;
   public transient BooleanSetting allowInventorySetting;
   public transient BooleanSetting assumeSafeWalkSetting;
   public static boolean hasThePlayer = false;
   public transient BooleanSetting enterPortalSetting;

   @Override
   public void updateState() {
      
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowBreak.value = this.allowBreakSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowSprint.value = this.allowSprintSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowPlace.value = this.allowPlaceSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowInventory.value = this.allowInventorySetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().assumeWalkOnWater.value = this.assumeJesusSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().assumeStep.value = this.assumeStepSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().assumeSafeWalk.value = this.assumeSafeWalkSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowDiagonalDescend.value = this.diagonalDescendSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowDownward.value = this.allowDownwardSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowParkour.value = this.allowParkourSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowParkourPlace.value = this.allowParkourPlaceSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().sprintAscends.value = this.sprintAscendsSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().avoidance.value = this.avoidanceSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().enterPortal.value = this.enterPortalSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().freeLook.value = this.freeLookSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().antiCheatCompatibility.value = this.antiCheatCompatibleSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().sprintInWater.value = this.sprintInWaterSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().legitMine.value = this.legitMineSetting.active;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().followRadius.value = (int)this.followRadiusSetting.coordVal4;
      BaritoneBaritoneSettingsUtil.getBaritoneSettings().axisHeight.value = (int)this.axisHeightSetting.coordVal4;
      if (this.assumeNoFallSetting.isActive()) {
         BaritoneBaritoneSettingsUtil.getBaritoneSettings().maxFallHeightNoWater.value = 100;
      } else if (BaritoneBaritoneSettingsUtil.getBaritoneSettings().maxFallHeightNoWater.value == 100) {
         BaritoneBaritoneSettingsUtil.getBaritoneSettings().maxFallHeightNoWater.value = 3;
      }
   }

   @Override
   public void onEnable() {
      hasThePlayer = true;
   }


   public void updateState2() {
      this.allowBreakSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowBreak.value;
      this.allowSprintSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowSprint.value;
      this.allowPlaceSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowPlace.value;
      this.allowInventorySetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowInventory.value;
      this.assumeJesusSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().assumeWalkOnWater.value;
      this.assumeStepSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().assumeStep.value;
      this.assumeSafeWalkSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().assumeSafeWalk.value;
      this.diagonalDescendSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowDiagonalDescend.value;
      this.allowDownwardSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowDownward.value;
      this.allowParkourSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowParkour.value;
      this.allowParkourPlaceSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowParkourPlace.value;
      this.sprintAscendsSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().sprintAscends.value;
      this.avoidanceSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().avoidance.value;
      this.enterPortalSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().enterPortal.value;
      this.freeLookSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().freeLook.value;
      this.antiCheatCompatibleSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().antiCheatCompatibility.value;
      this.sprintInWaterSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().sprintInWater.value;
      this.legitMineSetting.active = BaritoneBaritoneSettingsUtil.getBaritoneSettings().legitMine.value;
      this.followRadiusSetting.coordVal4 = BaritoneBaritoneSettingsUtil.getBaritoneSettings().followRadius.value.intValue();
      this.axisHeightSetting.coordVal4 = BaritoneBaritoneSettingsUtil.getBaritoneSettings().axisHeight.value.intValue();
   }

   public Baritone() {
      super("Baritone", "Enables chat interface with Baritone path-finding API", 0, -13638656, Category.PLAYER);
      
      
      
      this.allowBreakSetting = new BooleanSetting("Allow Break", BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowBreak.value, this);
      this.allowSprintSetting = new BooleanSetting("Allow Sprint", BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowSprint.value, this);
      this.allowPlaceSetting = new BooleanSetting("Allow Place", BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowPlace.value, this);
      this.allowInventorySetting = new BooleanSetting("Allow Inventory", BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowInventory.value, this);
      this.assumeJesusSetting = new BooleanSetting("Assume Jesus", BaritoneBaritoneSettingsUtil.getBaritoneSettings().assumeWalkOnWater.value, this);
      this.assumeNoFallSetting = new BooleanSetting("Assume NoFall", false, this);
      this.assumeScaffoldSetting = new BooleanSetting("Assume Scaffold", false, this);
      this.assumeStepSetting = new BooleanSetting("Assume Step", BaritoneBaritoneSettingsUtil.getBaritoneSettings().assumeStep.value, this);
      this.assumeSafeWalkSetting = new BooleanSetting("Assume Safe Walk", BaritoneBaritoneSettingsUtil.getBaritoneSettings().assumeSafeWalk.value, this);
      this.diagonalDescendSetting = new BooleanSetting("Diagonal Descend", BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowDiagonalDescend.value, this);
      this.allowDownwardSetting = new BooleanSetting("Allow Downward", BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowDownward.value, this);
      this.allowParkourSetting = new BooleanSetting("Allow Parkour", BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowParkour.value, this);
      this.allowParkourPlaceSetting = new BooleanSetting("Allow Parkour Place", BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowParkourPlace.value, this);
      this.sprintAscendsSetting = new BooleanSetting("Sprint Ascends", BaritoneBaritoneSettingsUtil.getBaritoneSettings().allowParkour.value, this);
      this.avoidanceSetting = new BooleanSetting("Avoidance", BaritoneBaritoneSettingsUtil.getBaritoneSettings().avoidance.value, this);
      this.enterPortalSetting = new BooleanSetting("Enter Portal", BaritoneBaritoneSettingsUtil.getBaritoneSettings().enterPortal.value, this);
      this.freeLookSetting = new BooleanSetting("Free Look", BaritoneBaritoneSettingsUtil.getBaritoneSettings().freeLook.value, this);
      this.antiCheatCompatibleSetting = new BooleanSetting(
         "AntiCheat Compatible", BaritoneBaritoneSettingsUtil.getBaritoneSettings().antiCheatCompatibility.value, this
      );
      this.sprintInWaterSetting = new BooleanSetting("Sprint In Water", BaritoneBaritoneSettingsUtil.getBaritoneSettings().sprintInWater.value, this);
      this.legitMineSetting = new BooleanSetting("Legit Mine", BaritoneBaritoneSettingsUtil.getBaritoneSettings().freeLook.value, this);
      this.followRadiusSetting = new NumberSetting(
         "Follow Radius", BaritoneBaritoneSettingsUtil.getBaritoneSettings().followRadius.value.intValue(), 0.0, 20.0, 1.0, this
      );
      this.axisHeightSetting = new NumberSetting(
         "Axis Height", BaritoneBaritoneSettingsUtil.getBaritoneSettings().axisHeight.value.intValue(), 1.0, 255.0, 1.0, this
      );
      this.updateState13();
   }

   @Override
   public void onDisable() {
      
      String chatText = GuiChat.chatText;
      
      GuiChat.setChatText("Chat");
      mc.thePlayer.sendChatMessage("stop");
      GuiChat.setChatText(chatText);
      hasThePlayer = false;
   }
}
