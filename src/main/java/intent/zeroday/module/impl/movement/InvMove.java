package intent.zeroday.module.impl.movement;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.player.RemoteDesktop;
import intent.zeroday.ui.screen.GuiCustomWidget;
import intent.zeroday.ui.screen.GuiModernClickGui;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

public final class InvMove extends Module {
   transient Integer[] integerArray;
   public static boolean activeState;
   transient Integer[] integerArray2;
   public transient BooleanSetting rotateSetting;

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void updateState() {
        block27: {
            if (!this.isEnabled()) {
                return;
            }
            if (this.rotateSetting.isEnabled() && !this.getDisplayName().equalsIgnoreCase("InvMove \u00a77Rotate")) {
                this.setDisplayName("InvMove \u00a77Rotate");
            } else if (!this.rotateSetting.isEnabled() && !this.getDisplayName().equalsIgnoreCase("InvMove")) {
                this.setDisplayName("InvMove");
            }
            try {
                KeyBinding[] keyBindingArray = new KeyBinding[]{InvMove.mc.gameSettings.keyBindRight, InvMove.mc.gameSettings.keyBindLeft, InvMove.mc.gameSettings.keyBindBack, InvMove.mc.gameSettings.keyBindForward, InvMove.mc.gameSettings.keyBindJump, InvMove.mc.gameSettings.keyBindSprint};
                if (!(InvMove.mc.currentScreen == null || InvMove.mc.currentScreen instanceof GuiChat || ZeroDayClient.guiModernClickGui != null && ZeroDayClient.guiModernClickGui.isActive())) {
                    KeyBinding[] keyBindingArray2 = keyBindingArray;
                    int length = keyBindingArray.length;
                    int value = 0;
                    while (value < length) {
                        KeyBinding keyBinding = keyBindingArray2[value];
                        keyBinding.pressed = Keyboard.isKeyDown(keyBinding.getKeyCode());
                        this.resetState2();
                        ++value;
                    }
                } else if (!(InvMove.mc.currentScreen instanceof GuiChat) && (InvMove.mc.currentScreen == null || ZeroDayClient.guiModernClickGui != null && ZeroDayClient.guiModernClickGui.isActive())) {
                    KeyBinding[] keyBindingArray3 = keyBindingArray;
                    int length2 = keyBindingArray.length;
                    int value2 = 0;
                    while (value2 < length2) {
                        KeyBinding keyBinding = keyBindingArray3[value2];
                        if (!Keyboard.isKeyDown(keyBinding.getKeyCode()) && !RemoteDesktop.activeState) {
                            KeyBinding.setKeyBindState((int)keyBinding.getKeyCode(), (boolean)false);
                        }
                        ++value2;
                    }
                }
                if (!this.rotateSetting.isEnabled() || InvMove.mc.currentScreen == null || InvMove.mc.currentScreen instanceof GuiChat || InvMove.mc.currentScreen instanceof GuiCustomWidget && GuiCustomWidget.guiCustomAnimationTimer2 != null || GuiModernClickGui.hasMode) break block27;
                boolean keyDown = Keyboard.isKeyDown(this.integerArray2[0]);
                if (keyDown) {
                    InvMove.mc.thePlayer.horseJumpPower -= 10.0f;
                    this.resetState2();
                }
                if (Keyboard.isKeyDown(this.integerArray2[1])) {
                    InvMove.mc.thePlayer.horseJumpPower += 10.0f;
                    this.resetState2();
                }
                if (Keyboard.isKeyDown(this.integerArray2[2])) {
                    InvMove.mc.thePlayer.rotationYaw += 10.0f;
                    this.resetState2();
                }
                boolean keyDown2 = Keyboard.isKeyDown(this.integerArray2[3]);
                if (!keyDown2) break block27;
                InvMove.mc.thePlayer.rotationYaw -= 10.0f;
                InvMove invMove = this;
                invMove.resetState2();
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public InvMove() {
      super("InvMove", "Walk around with your inventory open.", 0, -16731141, Category.MOVEMENT);
      
      
      
      this.rotateSetting = new BooleanSetting("Rotate", true, this);
      this.updateModuleStateTypeArray(Module$StateType.WATCHDOG, Module$StateType.GWEN, Module$StateType.NCP, Module$StateType.CUBECRAFT);
      this.integerArray = new Integer[]{
         mc.gameSettings.keyBindForward.getKeyCode(),
         mc.gameSettings.keyBindBack.getKeyCode(),
         mc.gameSettings.keyBindRight.getKeyCode(),
         mc.gameSettings.keyBindLeft.getKeyCode(),
         mc.gameSettings.keyBindJump.getKeyCode()
      };
      this.integerArray2 = new Integer[]{200, 208, 205, 203};
      this.updateState13();
   }
}
