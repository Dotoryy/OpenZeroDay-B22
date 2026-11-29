package intent.zeroday.module.impl.player;

import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.irc.protocol.IRCChatHelper;

public final class IRC extends Module {
   public transient BooleanSetting mergeChannelsSetting;
   public static IRCChatHelper ircChatHelper = new IRCChatHelper();
   public transient BooleanSetting shareServerSetting;
   public transient BooleanSetting shareUsernameSetting;
   public static boolean activeState = false;
   public transient BooleanSetting autoSwitchChannelsSetting;
   public static IRC irC;

   @Override
   public void onDisable() {
      activeState = false;
   }

   public IRC() {
      super("IRC", "Chat with other Intent client users.", 0, -13638656, Category.PLAYER);
      
      
      
      this.shareUsernameSetting = new BooleanSetting("Share Username", false, this);
      this.shareServerSetting = new BooleanSetting("Share Server", true, this);
      this.mergeChannelsSetting = new BooleanSetting("Merge Channels", false, this);
      this.autoSwitchChannelsSetting = new BooleanSetting("Auto-switch Channels", true, this);
      this.updateState13();
      irC = this;
   }

   @Override
   public void onMinecraft2(EventMinecraft eventMinecraft) {
      
      ircChatHelper.updateState3();
   }

   @Override
   public void onEnable() {
      
      activeState = true;
      ircChatHelper.initialize();
   }
}
