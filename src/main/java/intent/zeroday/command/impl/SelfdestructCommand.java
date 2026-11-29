package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.Module;
import intent.zeroday.irc.protocol.IRCChatHelper;
import intent.zeroday.ui.component.GuiCustomUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiChat;
import org.lwjgl.opengl.Display;

public final class SelfdestructCommand extends Command {
   public static boolean hasShowGUISetting = false;
   public static boolean hasKeyBind = false;

   @Override
   public String getName() {
      return "selfdestruct";
   }

   @Override
   public String getDescription(long timestampMs) {
      return "";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      
      
      
      if (!hasKeyBind) {
         Minecraft.getMinecraft().thePlayer.closeScreen();
         
         ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class).showGUISetting.toggle();
         
         hasShowGUISetting = true;
         Display.setTitle("Minecraft 1.8.9");
         
         Minecraft.getMinecraft().setWindowIcon();
         
         ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).hudBlurSetting.setEnabled(false);
         
         CommandManager.helpCommandBlurHelper.imgurUploadBooleanSetting.setEnabled(false);
         
         GuiCustomUtil.updateState();
         GuiChat.setChatText("Chat");
         GuiChat.intentField = null;
         IRCChatHelper.updateState2();
         ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class).pushSetting.canAcceptString("1.8");
         ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class).fluxSetting.canAcceptString("1.8");
         CommandManager.helpCommandBlurHelper.zerodayModeSetting3.canAcceptString("1.8");
         CommandManager.helpCommandBlurHelper.zerodayModeSetting2.canAcceptString("1.8");
         ZeroDayClient.hotbar.zeroDaySetting.canAcceptString("Default");
         CommandManager.helpCommandBlurHelper.espModeSetting.canAcceptString("Vanilla");
         CommandManager.helpCommandBlurHelper.prefixStringSetting.updateString("R");

         for (Module module2 : ZeroDayClient.getModules()) {
            if (module2.isEnabled()) {
               module2.toggle();
            }

            if (module2.getKeyBind() == module2.keyBind) {
               module2.setKeyBind(0);
            }
         }

         hasKeyBind = true;
      }
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "selfdestruct";
   }
}
