package intent.zeroday.irc.protocol;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.ConnectedPropertiesExt;
import intent.zeroday.util.HttpUtilsExtEntry;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.player.IRC;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.main.Main;
import net.minecraft.client.multiplayer.ServerData;

public final class IRCChatHelper {
   public static boolean hasEmpty;
   public static Map<String, String> asString = new HashMap<>();
   public static ConnectedPropertiesExt connectedPropertiesExt;

   private static final void updateConnectedPropertiesExt(ConnectedPropertiesExt connectedPropertiesExt2) {
      
      if (connectedPropertiesExt2.isActive2()) {
         ;
      }
   }

   public boolean canAcceptString(String str) {
      
      
      
      
      if (connectedPropertiesExt == null) {
         return false;
      } else if (GuiChat.checkState2()) {
         connectedPropertiesExt.handleString2("intent_chat", str);
         return true;
      } else if (GuiChat.checkState()) {
         connectedPropertiesExt.handleString2("chat", str);
         return true;
      } else {
         return false;
      }
   }

   public void updateState() {
      
      
      if (connectedPropertiesExt != null) {
         if (IRC.irC != null && IRC.irC.shareUsernameSetting.isActive()) {
            connectedPropertiesExt.updateString(ZeroDayClient.minecraft.getSession().getUsername());
         } else {
            connectedPropertiesExt.updateString("");
         }
      }
   }

   public void initialize() {
      
      
      if (!hasEmpty) {
         String textValue;
         if (Main.intentApiKey != null && !Main.intentApiKey.isEmpty()) {
            textValue = Main.intentApiKey;
         } else {
            if (ZeroDayClient.nameText == null || ZeroDayClient.nameText.isEmpty()) {
               return;
            }

            textValue = ZeroDayClient.nameText;
         }

         hasEmpty = true;
         ConnectedPropertiesExt connectedPropertiesExt3 = ConnectedPropertiesExt.resolveConnectedPropertiesExt5(new HttpUtilsExtEntry(textValue, "h1CcCggq"))
            .resolveConnectedPropertiesExt("142.44.157.222", 8564)
            .getConnectedPropertiesExt()
            .resolveConnectedPropertiesExt4((java.util.function.Consumer<Exception>) IRCChatHelper::updateException2)
            .resolveConnectedPropertiesExt3((java.util.function.Consumer<java.lang.Exception>) IRCChatHelper::updateException)
            .resolveConnectedPropertiesExt2((java.util.function.Consumer<intent.zeroday.util.ConnectedPropertiesExt>) IRCChatHelper::updateConnectedPropertiesExt2)
            .resolveConnectedPropertiesExt6((java.util.function.BiConsumer<String, String>) IRCChatHelper::handleString);
         new Thread(() -> IRCChatHelper.updateConnectedPropertiesExt(connectedPropertiesExt3)).start();
      }
   }

   private static final void updateConnectedPropertiesExt2(ConnectedPropertiesExt connectedPropertiesExt4) {
      
      
      GuiZeroCustomUtil.handleString2("IRC Connected", "You are successfully connected to IRC", GuiZeroModeType.CHECK);
      connectedPropertiesExt = connectedPropertiesExt4;
      connectedPropertiesExt4.updateString(ZeroDayClient.minecraft.getSession().getUsername());
   }

   public static final void updateState2() {
      connectedPropertiesExt.updateState2();
      connectedPropertiesExt = null;
      asString = new HashMap<>();
   }

   private static final void handleString(String str, String str2) {
      
      
      if (str.equals("chat") && ZeroDayClient.minecraft.thePlayer != null && ZeroDayClient.minecraft.theWorld != null) {
         if (IRC.irC != null
            && IRC.irC.isActive6()
            && IRC.irC.autoSwitchChannelsSetting.isActive()
            && !IRC.irC.mergeChannelsSetting.isActive()) {
            GuiChat.setChatText("ZeroDay");
         }

         ZeroDayClient.handleString(str2, false);
      }

      if (str.equals("all_users_map")
         && ZeroDayClient.minecraft.thePlayer != null
         && ZeroDayClient.minecraft.theWorld != null
         && IRC.irC != null
         && IRC.irC.isActive6()) {
         JsonParser jsonParser = new JsonParser();
         JsonElement jsonElement = jsonParser.parse(str2);
         if (jsonElement.isJsonObject()) {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            HashMap map = new HashMap();

            for (Entry mapEntry : jsonObject.entrySet()) {
               String key = (String)mapEntry.getKey();
               String asString2 = ((JsonElement)mapEntry.getValue()).getAsString();
               map.put(key, asString2);
            }

            asString = map;
         }
      }

      if (str.equals("intent_chat") && ZeroDayClient.minecraft.thePlayer != null && ZeroDayClient.minecraft.theWorld != null) {
         if (IRC.irC != null
            && IRC.irC.isActive6()
            && IRC.irC.autoSwitchChannelsSetting.isActive()
            && !IRC.irC.mergeChannelsSetting.isActive()) {
            GuiChat.setChatText("Intent");
         }

         ZeroDayClient.handleString(str2, true);
      }
   }

   public void updateState3() {
      
      
      
      this.updateState();
      this.updateState4();
   }

   private static final void updateException(Exception exception) {
      
      GuiZeroCustomUtil.handleString2("IRC Connection Lost", exception.getMessage(), GuiZeroModeType.IMPORTANT);
   }

   public void updateState4() {
      
      
      if (connectedPropertiesExt != null) {
         ServerData serverData = ZeroDayClient.minecraft.getCurrentServerData();
         if (serverData != null && IRC.irC != null && IRC.irC.shareServerSetting.isActive()) {
            connectedPropertiesExt.updateString2(serverData.serverIP);
         } else {
            connectedPropertiesExt.updateString2("");
         }
      }
   }

   private static final void updateException2(Exception exception2) {
      
      GuiZeroCustomUtil.handleString2("IRC Connection Failed", exception2.getMessage(), GuiZeroModeType.IMPORTANT);
   }
}
