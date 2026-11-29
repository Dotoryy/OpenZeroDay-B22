package intent.zeroday;

import com.altening.auth.SSLController;
import com.altening.auth.service.ServiceSwitcher;
import intent.zeroday.api.ZeroDevelopClientBridge;
import intent.zeroday.auth.ZeroDayBootstrap;
import intent.zeroday.command.CommandManager;
import intent.zeroday.command.impl.SelfdestructCommand;
import intent.zeroday.config.ConfigManager;
import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventPlayerMove;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.player.ChestSteal;
import intent.zeroday.module.impl.render.ClickGUI;
import intent.zeroday.module.impl.render.Hotbar;
import intent.zeroday.module.impl.zerodays.Daemon;
import intent.zeroday.ui.clickgui.GuiClickGui;
import intent.zeroday.ui.clickgui.GuiSlideClickGui;
import intent.zeroday.ui.clickgui.GuiTabClickGui;
import intent.zeroday.ui.hud.HudRenderer;
import intent.zeroday.ui.screen.GuiApi;
import intent.zeroday.ui.screen.GuiAutoBuildEditor;
import intent.zeroday.ui.screen.GuiConfigManager;
import intent.zeroday.ui.screen.GuiConnectionMask;
import intent.zeroday.ui.screen.GuiCustomWidget;
import intent.zeroday.ui.screen.GuiDiscordIntegrated;
import intent.zeroday.ui.screen.GuiKeybindManager;
import intent.zeroday.ui.screen.GuiMusicPlayer;
import intent.zeroday.ui.screen.GuiZeroDayDashboard;
import intent.zeroday.ui.screen.GuiZeroDevelopManager;
import intent.zeroday.ui.screen.GuiZeroDevelopManager$ModuleEntry;
import intent.zeroday.util.DiscordRPCHelper;
import intent.zeroday.util.InventorySlotHelper;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.ui.component.GuiModernRainbowUtil;
import intent.zeroday.util.module.KillAuraSOUTHWidget;
import intent.zeroday.ui.component.GuiZeroGuiZero;
import intent.zeroday.util.GuiFalseZeroDevelop;
import intent.zeroday.util.ZeroDayKillAura;
import intent.zeroday.util.ChatComponentTextHelper;
import intent.zeroday.util.TelemetryHelperUtil;
import intent.zeroday.browser.GuiDiscordLoginHelper;
import intent.zeroday.ui.component.GuiModernGuiModern;
import intent.zeroday.util.module.TriggerBotMinecraftHelper;
import intent.zeroday.util.module.AutoEatBlockHelper;
import intent.zeroday.ui.component.HudRendererCategoryHelper;
import intent.zeroday.util.module.PickBlockFriendsUtil;
import intent.zeroday.util.MinigameServerState;
import intent.zeroday.util.ZeroDayPanelHelper;
import intent.zeroday.util.ZeroDayHelperUtil;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.swing.JOptionPane;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.main.Main;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.util.ChatComponentText;
import intent.zeroday.ui.screen.GuiModernClickGui;
import store.intent.hwid.HWID;
import store.intent.zerodevelop.event.EventMotion;
import store.intent.zerodevelop.event.EventMove;
import store.intent.zerodevelop.event.EventReceivePacket;
import store.intent.zerodevelop.event.EventSendPacket;
import store.intent.zerodevelop.event.Cancellable.Type;

public final class ZeroDayClient {
   public static ServiceSwitcher serviceSwitcher;
   public static boolean betaBuild;
   public static InventorySlotHelper inventorySlotHelper;
   public static Daemon daemon;
   public static boolean activeState;
   public static boolean activeState2;
   private static File dataFile;
   public static boolean enabledState;
   public static HudRenderer hudRenderer;
   public static ZeroDayKillAura zeroDayKillAura;
   public static boolean hasInputStream;
   public static int clientUid;
   public static long timestampMs;
   public static GuiAutoBuildEditor guiAutoBuildEditor;
   public static GuiModernGuiModern guiModernGuiModern;
   public static MinigameServerState minigameServerState;
   public static String property;
   public static GuiMusicPlayer guiMusicPlayer;
   
   public static File configFile;
   public static String username;
   public static String label;
   public static GuiClickGui guiClickGui;
   public static ZeroDayHelperUtil zeroDayHelperUtil;
   public static File configFile2;
   public static Gui gui;
   public static ZeroDayPanelHelper zeroDayPanelHelper;
   public static GuiKeybindManager guiKeybindManager;
   public static DiscordRPCHelper discordRPCHelper;
   public static ZeroDevelopClientBridge zeroDevelopClientBridge;
   public static List<Module> modules;
   public static long timestampMs2;
   
   public static GuiZeroDayDashboard guiZeroDayDashboard;
   public static ChestSteal chestSteal;
   
   public static File dataFile2;
   public static File configFile3;
   public static GuiConfigManager guiConfigManager;
   public static TriggerBotMinecraftHelper triggerBotMinecraftHelper;
   public static double clientBuildVersion;
   public static ArrayList<String> entries;
   public static File configFile4;
   public static CommandManager commandManager;
   public static HudRendererCategoryHelper hudRendererCategoryHelper;
   public static Hotbar hotbar;
   public static ClickGUI clickGUI;
   public static List<Class<?>> entries2;
   public static SSLController sslController;
   public static intent.zeroday.module.impl.render.Gui gui2;
   public static ConfigManager configManager;
   public static Object valueRef;
   public static KillAuraSOUTHWidget killAuraSOUTHWidget;
   public static ArrayList<String> entries3;
   public static AutoEatBlockHelper autoEatBlockHelper;
   public static GuiTabClickGui guiTabClickGui;
   public static boolean activeState3;
   public static GuiSlideClickGui guiSlideClickGui;
   public static TimerUtil timerUtil;
   public static String nameText;
   public static GuiZeroDevelopManager guiZeroDevelopManager;
   public static Module module;
   public static String nameText2;
   public static GuiModernClickGui guiModernClickGui;
   public static Minecraft minecraft;
   public static long timestampMs3;
   public static Map<Class, Module> lookupMap;

   public static final int getIndex() {
      
      return ((intent.zeroday.module.impl.render.Gui)resolveModule("Gui")).chillSetting.getMode().equals("Rainbow")
         ? GuiModernRainbowUtil.resolveColor5(50000000L, 1.0F).getRGB()
         : (
            ((intent.zeroday.module.impl.render.Gui)resolveModule("Gui")).chillSetting.getMode().equals("Chill")
               ? GuiModernRainbowUtil.resolveColor2(40000000L, 1.0F).getRGB()
               : computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class).resolveIndex(1.0F)
         );
   }

   public static final void updateString(String str) {
      
      String chatText = GuiChat.chatText;
      GuiChat.setChatText("Chat");
      minecraft.thePlayer.sendChatMessage(str);
      GuiChat.setChatText(chatText);
   }

   public static final boolean canAcceptString(String str) {
      
      
      if (str.startsWith(CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()) && !SelfdestructCommand.hasKeyBind) {
         commandManager.updateString(str.substring(1));
         return false;
      }

      for (Module module2 : getModules()) {
         if (module2.isEnabled()) {
            return module2.canAcceptString(str);
         }
      }

      return true;
   }

   public static final void updateState() {
      
      
      GuiMainMenu.initializingBrowserField = true;

      for (Module module3 : getModules()) {
         module3.updateState();
      }
   }

   public static final HudRenderer getHudRenderer() {
      return hudRenderer;
   }

   public static final void onPlayerMove(EventPlayerMove eventPlayerMove) {
      
      if (minecraft.thePlayer != null) {
         EventMove eventMove = new EventMove(eventPlayerMove.x, eventPlayerMove.y, eventPlayerMove.z);

         for (GuiZeroDevelopManager$ModuleEntry moduleEntry : guiZeroDevelopManager.entries) {
            if (moduleEntry.module != null && moduleEntry.module.module != null && moduleEntry.module.enabled) {
               moduleEntry.module.updateRunnable(() -> ZeroDayClient.handleGuiZeroDevelopManagerModuleEntry(moduleEntry, eventMove));
            }
         }

         eventPlayerMove.x = eventMove.x;
         eventPlayerMove.y = eventMove.y;
         eventPlayerMove.z = eventMove.z;
         eventPlayerMove.setCancelled(eventMove.cancelled);
      }
   }

   private static final void handleGuiZeroDevelopManagerModuleEntry(GuiZeroDevelopManager$ModuleEntry moduleEntry2, EventMove eventMove2) {
      moduleEntry2.module.module.onMove(eventMove2);
   }

   public Entity resolveEntity(double amountD, float amountF, boolean enabled, int value, int value2, int value3, int value4, int value5) {
      
      
      
      Entity entity2 = null;
      double amountD2 = amountD;

      for (Object target : minecraft.theWorld.loadedEntityList) {
         boolean condition = value4 == 1
               && target instanceof EntityMob
               && !((Entity)target).isInvisible()
               && !(target instanceof EntityAnimal)
               && !(target instanceof EntityPlayer)
            || value5 == 1
               && target instanceof EntityAnimal
               && !((Entity)target).isInvisible()
               && !(target instanceof EntityMob)
               && !(target instanceof EntityPlayer)
            || value3 == 1
               && target instanceof EntityPlayer
               && !((Entity)target).isInvisible()
               && !(target instanceof EntityAnimal)
               && !(target instanceof EntityMob)
               && !GuiZeroGuiZero.canAcceptString(((Entity)target).getName())
            || value2 == 1 && ((Entity)target).isInvisible() && !GuiZeroGuiZero.canAcceptString(((Entity)target).getName());
         if (condition) {
            Entity entity3 = (Entity)target;
            if (this.canAcceptEntity(entity3, amountD, amountF, enabled, value, value2, value3, value4, value5)) {
               double distance = minecraft.thePlayer.getDistanceToEntity(entity3);
               if (!(distance > amountD2)) {
                  amountD2 = distance;
                  entity2 = entity3;
               }
            }
         }
      }

      return entity2;
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> RuntimeException $zdSneaky(Throwable t) throws E { throw (E)t; }

   public static final void initialize() {
      try {
      String str = "https://intent.store/product/3/latestVersion";
      URL urL = new URL(str);
      ArrayList list = new ArrayList();
      URLConnection urlConnection = urL.openConnection();
      if (urlConnection != null && !(urlConnection instanceof HttpsURLConnection)) {
         throw new ClassCastException("");
      }

      InputStream inputStream = urlConnection.getInputStream();
      InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
      BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
      Class<BufferedReader> targetClass = BufferedReader.class;
      Object target = null;

      while (true) {
         String readLine = bufferedReader.readLine();
         Class<Iterator> targetClass2 = (java.lang.Class<java.util.Iterator>) (java.lang.Object) (BufferedReader.class);
         String str2 = readLine;
         boolean condition = str2 == null;
         boolean enabled;
         if (str2 != null) {
            enabled = condition;
            
         } else {
            enabled = condition;
            
         }

         String str3 = str2;
         boolean enabled2 = (boolean)enabled;
         if (str2 != null) {
            enabled = enabled2;
            
         } else {
            enabled = enabled2;
            
         }

         target = str2;
         if (enabled) {
            Iterator iter = list.iterator();
            Iterator iter2 = iter;
            Class<ArrayList> targetClass3 = ArrayList.class;
            str = (String)target;
            target = iter2;
            Iterator iter3 = iter2;
            
            str2 = null;
            String str4 = null;
            Object target2 = inputStreamReader;
            Object target3 = inputStreamReader;

            while (true) {
               int value = ((((java.util.Iterator) target).hasNext()) ? 1 : 0);
               
               targetClass2 = Iterator.class;
               int value2 = value & 0xFF;
               Iterator iter4 = iter3;
               value &= 255;
               
               String str5 = str4;
               Object target4 = target2;
               Object target5 = target3;
               
               Iterator iter5 = iter4;
               
               String str6 = str5;
               
               
               if (value2 == 0) {
                  return;
               }

               str5 = (String)iter5.next();
               targetClass2 = Iterator.class;
               
               str3 = str5;
               Iterator iter6 = iter5;
               
               String str7 = str6;
               Object target6 = target4;
               Object target7 = target5;
               Iterator iter7 = (java.util.Iterator) (Object) (target);
               target5 = str3;
               Iterator iter8 = iter6;
               target2 = str;
               String str8 = str7;
               Object target8 = target6;
               Object target9 = target7;
               
               str2 = (String)str3;
               Iterator iter9 = iter6;
               
               target3 = str7;
               str7 = (String)target6;
               target6 = target7;
               if (str3 != null) {
                  enabled = str2 instanceof String;
                  iter7 = (java.util.Iterator) (Object) (target);
                  target5 = str2;
                  iter8 = iter9;
                  target2 = str;
                  str8 = (String)target3;
                  target8 = str7;
                  target9 = target6;
                  boolean matchesType = str2 instanceof String;
                  if (!enabled) {
                     throw new ClassCastException("");
                  }
               }

               target = iter7;
               readLine = (String)target5;
               Iterator iter10 = iter8;
               str3 = (String)target2;
               String str9 = str8;
               target4 = target8;
               target5 = target9;
               Iterator iter11 = (java.util.Iterator) (Object) (target);
               String str10 = "b";
               str5 = readLine;
               Iterator iter12 = iter10;
               str2 = "b";
               
               str4 = str9;
               target2 = target4;
               target3 = target5;
               int value3 = ((str5.contains(str10)) ? 1 : 0);
               iter7 = iter11;
               value2 = value3 & 0xFF;
               
               Iterator iter13 = iter12;
               value3 &= 255;
               target5 = String.class;
               
               String str11 = str4;
               str7 = (String)target2;
               target6 = target3;
               target = iter7;
               iter3 = iter13;
               str = str3;
               str4 = str11;
               target2 = str7;
               target3 = target6;
               
               
               Iterator iter14 = iter13;
               
               if (value2 != 0) {
                  Iterator iter15 = iter7;
                  String str12 = "b";
                  readLine = str5;
                  Iterator iter16 = iter14;
                  target4 = "b";
                  
                  Iterator iter17 = iter15;
                  target5 = "";
                  String str13 = str12;
                  
                  Iterator iter18 = iter16;
                  String str14 = "";
                  
                  target4 = readLine.replace(str13, (String)target5);
                  Iterator iter19 = iter17;
                  String str15 = (String)target4;
                  Iterator iter20 = iter18;
                  Class<String> targetClass4 = String.class;
                  String str16 = str14;
                  target4 = target5;
                  
                  double amountD = clientBuildVersion;
                  double amountD2 = amountD;
                  Iterator iter21 = iter19;
                  Class<ZeroDayClient> targetClass5 = ZeroDayClient.class;
                  target5 = str15;
                  Iterator iter22 = iter20;
                  String str17 = str15;
                  str5 = str16;
                  String str18 = (String)target4;
                  
                  double amountD3 = Double.parseDouble((java.lang.String) (Object) (target5));
                  
                  double amountD4 = amountD3;
                  Iterator iter23 = iter21;
                  target4 = Double.class;
                  Iterator iter24 = iter22;
                  String str19 = str17;
                  
                  String str20 = str18;
                  
                  double amountD5;
                  enabled = (((amountD5 = amountD4 - amountD2) == 0.0 ? 0 : (amountD5 < 0.0 ? -1 : 1)) != 0);
                  Iterator iter25 = iter23;
                  target2 = iter24;
                  target3 = str19;
                  str11 = str5;
                  str7 = str20;
                  target6 = str3;
                  Iterator iter26 = iter23;
                  Iterator iter27 = iter24;
                  String str21 = str19;
                  
                  String str22 = str20;
                  str2 = str3;
                  if (!enabled) {
                     hasInputStream = (boolean)true;
                     target = iter25;
                     iter3 = (Iterator)target2;
                     str = (String)target6;
                     str4 = (String)target3;
                     target2 = str11;
                     target3 = str7;
                  } else {
                     hasInputStream = (boolean)false;
                     target = iter26;
                     iter3 = iter27;
                     str = str2;
                     str4 = str21;
                     target2 = str5;
                     target3 = str22;
                  }
               }
            }
         }

         boolean enabled3 = list.add(str3);
         Class<ArrayList> targetClass6 = ArrayList.class;
         str = str3;
         label = str;
      }
      } catch (Throwable $zdT) { throw $zdSneaky($zdT); }
   }

   public static final void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      
      
      
      if (minecraft.thePlayer != null) {
         EventSendPacket eventSendPacket = new EventSendPacket(
            minecraft.thePlayer.computePacketFromPacket3(eventNetworkPacket.getPacket()),
            eventNetworkPacket.eventState == EventState.PRE ? Type.PRE : Type.POST
         );
         if (eventSendPacket.packet != null) {
            for (GuiZeroDevelopManager$ModuleEntry moduleEntry3 : guiZeroDevelopManager.entries) {
               if (moduleEntry3.module != null && moduleEntry3.module.module != null && moduleEntry3.module.enabled) {
                  moduleEntry3.module.updateRunnable(() -> ZeroDayClient.handleGuiZeroDevelopManagerModuleEntry3(moduleEntry3, eventSendPacket));
               }
            }

            Packet packet2 = minecraft.thePlayer.computePacketFromPacket(eventSendPacket.packet);
            eventNetworkPacket.setPacket(packet2 == null ? eventNetworkPacket.getPacket() : packet2);
            eventNetworkPacket.setCancelled(eventSendPacket.cancelled);
         }
      }
   }

   private static final void updateState2() {
      
      
      
      configManager.syncStorage();
      if (guiModernClickGui != null) {
         guiModernClickGui.syncStorage();
      }

      PickBlockFriendsUtil.updateState();
   }

   public static final <T> T computeObjectFromClass(Class<T> targetClass) {
      if (lookupMap.containsKey(targetClass)) {
         return (T)lookupMap.get(targetClass);
      }

      for (Module module4 : modules) {
         if (module4.getClass() == targetClass) {
            lookupMap.put(targetClass, module4);
            return (T)module4;
         }
      }

      return null;
   }

   public static final void initialize2() {
      for (String str : GuiFalseZeroDevelop.resolveList(configFile3)) {
         entries3.add(str);
      }
   }

   

   public static final ArrayList<Module> resolveArrayList(Category category) {
      ArrayList list = new ArrayList();

      for (Module module5 : getModules()) {
         if (module5.getCategory().equals(category)) {
            list.add(module5);
         }
      }

      return list;
   }

   

   private static final void handleGuiZeroDevelopManagerModuleEntry2(GuiZeroDevelopManager$ModuleEntry moduleEntry4, EventMotion eventMotion) {
      moduleEntry4.module.module.onMotion(eventMotion);
   }

   public static final void updateString2(String str) {
      
      
      if (minecraft.thePlayer != null) {
         minecraft.thePlayer.addChatMessage(new ChatComponentText("[ZeroDay] \u00a7r" + str));
      }
   }

   public static final void updateState3() {
      
      
      if (!SelfdestructCommand.hasKeyBind) {
         if (!minecraft.isSingleplayer() && timerUtil.hasTimeElapsed(1200000L, true)) {
            new TelemetryHelperUtil(minecraft.thePlayer != null).updateState2();
         }

         if (timestampMs3 == 0L) {
            timestampMs3 = System.currentTimeMillis();
            timestampMs = System.currentTimeMillis();
         } else {
            timestampMs2 = timestampMs2 + (System.currentTimeMillis() - timestampMs3);
            timestampMs3 = System.currentTimeMillis();
         }

         for (Module module6 : modules) {
            if (module6.isActive6()) {
               if (module6.lastTimeMs4 == 0L) {
                  module6.lastTimeMs4 = System.currentTimeMillis();
               } else {
                  module6.lastTimeMs3 = module6.lastTimeMs3 + (System.currentTimeMillis() - module6.lastTimeMs4);
                  module6.lastTimeMs4 = System.currentTimeMillis();
               }
            }
         }
      }
   }

   public static final void updateState4() {
      
      

      for (Module module7 : getModules()) {
         module7.renderOverlay();
      }
   }

   public static final void updateIndex(int value) {
      
      
      new ArrayList();

      for (Module module8 : getModules()) {
         if (module8.getKeyBind() == value && value != 0) {
            module8.toggle();
         }
      }
   }

   private static final void handleGuiZeroDevelopManagerModuleEntry3(GuiZeroDevelopManager$ModuleEntry moduleEntry5, EventSendPacket eventSendPacket2) {
      moduleEntry5.module.module.onSend(eventSendPacket2);
   }

   public static final ArrayList<Module> resolveArrayList2(Category category2) {
      ArrayList list = new ArrayList();

      for (Module module9 : getModules()) {
         if (module9.getCategory().equals(category2)) {
            list.add(module9);
         }
      }

      list.sort((java.util.Comparator<intent.zeroday.module.Module>) ZeroDayClient::resolveIndex2);
      return list;
   }

   private static final void handleGuiZeroDevelopManagerModuleEntry4(GuiZeroDevelopManager$ModuleEntry moduleEntry6, EventReceivePacket eventReceivePacket) {
      moduleEntry6.module.module.onReceive(eventReceivePacket);
   }

   public static final void onPacket(EventPacket eventPacket) {
      
      
      if (minecraft.thePlayer != null) {
         EventReceivePacket eventReceivePacket2 = new EventReceivePacket(minecraft.thePlayer.computePacketFromPacket2(eventPacket.getPacket()), Type.PRE);
         if (eventReceivePacket2.packet != null) {
            for (GuiZeroDevelopManager$ModuleEntry moduleEntry7 : guiZeroDevelopManager.entries) {
               if (moduleEntry7.module != null && moduleEntry7.module.module != null && moduleEntry7.module.enabled) {
                  moduleEntry7.module.updateRunnable(() -> ZeroDayClient.handleGuiZeroDevelopManagerModuleEntry4(moduleEntry7, eventReceivePacket2));
               }
            }

            Packet packet3 = minecraft.thePlayer.computePacketFromPacket4(eventReceivePacket2.packet);
            eventPacket.setPacket(packet3 == null ? eventPacket.getPacket() : packet3);
            eventPacket.setCancelled(eventReceivePacket2.cancelled);
         }
      }
   }

   public static final void handleString(String str, boolean enabled) {
      
      
      Minecraft.getMinecraft().ingameGUI.getChatGUI().applyIChatComponent(new ChatComponentTextHelper(str, enabled));
   }

   public boolean canAcceptEntity(Entity entity4, double amountD, float amountF, boolean enabled, int value, int value2, int value3, int value4, int value5) {
      
      
      boolean matchesType = entity4 instanceof EntityLivingBase;
      boolean condition = entity4 != minecraft.thePlayer;
      boolean condition2 = entity4 != null;
      boolean condition3 = minecraft.thePlayer.getDistanceToEntity(entity4) <= amountD;
      boolean enabled2 = !entity4.isDead;
      boolean enabled3 = minecraft.thePlayer.canEntityBeSeen(entity4);
      boolean condition4 = entity4.ticksExisted >= value;
      boolean condition5 = entity4.getName() != minecraft.thePlayer.getName();
      return enabled ? matchesType && condition5 && enabled2 && enabled3 && condition4 && condition && condition2 && condition3 : matchesType && condition5 && enabled2 && condition4 && condition && condition2 && condition3;
   }

   private static final String transformString(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
      
      String str2 = "SHA-1";
      MessageDigest messageDigest = MessageDigest.getInstance(str2);
      byte[] byteValArr = new byte[40];
      
      
      String str3 = "iso-8859-1";
      byte[] byteValArr2 = str.getBytes(str3);
      int count = str.length();
      messageDigest.update(byteValArr2, 0, count);
      byte[] byteValArr3 = messageDigest.digest();
      String str4 = resolveString(byteValArr3);
      return str4;
   }

   public static final void onMotion(intent.zeroday.event.impl.EventMotion eventMotion2) {
      
      if (minecraft.thePlayer != null) {
         EventMotion eventMotion3 = new EventMotion(
            eventMotion2.posX, eventMotion2.posY, eventMotion2.posZ, eventMotion2.getYaw(), eventMotion2.getPitch(), eventMotion2.isOnGround()
         );
         eventMotion3.type = eventMotion2.getState() == EventState.PRE ? Type.PRE : Type.POST;

         for (GuiZeroDevelopManager$ModuleEntry moduleEntry8 : guiZeroDevelopManager.entries) {
            if (moduleEntry8.module != null && moduleEntry8.module.module != null && moduleEntry8.module.enabled) {
               moduleEntry8.module.updateRunnable(() -> ZeroDayClient.handleGuiZeroDevelopManagerModuleEntry2(moduleEntry8, eventMotion3));
            }
         }

         eventMotion2.posX = eventMotion3.x;
         eventMotion2.posY = eventMotion3.y;
         eventMotion2.posZ = eventMotion3.z;
         eventMotion2.setYaw(eventMotion3.yaw);
         eventMotion2.setPitch(eventMotion3.pitch);
         eventMotion2.setOnGround(eventMotion3.onGround);
         eventMotion2.setCancelled(eventMotion3.cancelled);
      }
   }

   public static final boolean canAcceptS02PacketChat(S02PacketChat s02PacketChat) {
      for (Module module10 : getModules()) {
         if (module10.isEnabled()) {
            return module10.canAcceptS02PacketChat(s02PacketChat);
         }
      }

      return true;
   }

   public static final void updateString3(String str) {
      
      
      minecraft.thePlayer.addChatMessage(new ChatComponentText(str));
   }

   private static final String resolveString(byte[] byteValArr4) {
      byte byteData;
      int length = byteValArr4.length;
      int value = 0;
      String str = "";
      
      int value2 = 0;
      int value3 = 0;
      int value4 = 0;
      int value5 = 0;
      int value6 = 0;
      
      int value7 = 50984;
      if (length > 0) {
         int value8 = 0;
         String str2 = "";
         
         int value9 = 0;
         int value10 = 0;
         int value11 = 0;
         int value12 = 0;
         int value13 = 0;
         
         int value14 = 50984;

         int value15;
         do {
            
            value2 = value12;
            
            int value16 = (byte)byteValArr4[value8];
            
            value9 = value16 >>> 4 & 15;
            value10 = 0;
            
            int value17 = value16;
            int value18 = value2;

            String str3;
            do {
               label21: {
                  str = str2;
                  value14 = value9;
                  value = value10;
                  value6 = (byte)value17;
                  value7 = value18;
                  
                  value4 = value9;
                  
                  
                  value17 = (byte)value17;
                  
                  if (value9 >= 0) {
                     value16 = (byte)9;
                     str = str2;
                     value14 = value4;
                     value = value10;
                     value6 = value17;
                     value7 = value18;
                     
                     value13 = value4;
                     
                     
                     byte byteData2 = (byte) (value17);
                     value17 = value18;
                     if (value4 <= 9) {
                        StringBuilder builder = null;
                        
                        value16 = value13;
                        
                        StringBuilder builder2 = builder;
                        
                        
                        byte byteData3 = byteData2;
                        value = value17;
                        str3 = String.valueOf(str2);
                        str2 = str3;
                        Class<StringBuilder> targetClass = (java.lang.Class<java.lang.StringBuilder>) (java.lang.Object) (String.class);
                        
                        
                        
                        StringBuilder builder3 = builder2;
                        StringBuilder builder4 = builder2;
                        
                        
                        Class<StringBuilder> targetClass2 = (java.lang.Class<java.lang.StringBuilder>) (java.lang.Object) (String.class);
                        int value19 = byteData3;
                        
                        builder3 = new StringBuilder(str2);
                        targetClass2 = StringBuilder.class;
                        
                        
                        
                        StringBuilder builder5 = builder3;
                        
                        
                        Class<StringBuilder> targetClass3 = StringBuilder.class;
                        value3 = (byte)value19;
                        value4 = value;
                        builder2 = builder5.append((char)(value16 + 48));
                        Class<StringBuilder> targetClass4 = StringBuilder.class;
                        value11 = value16 + 48;
                        
                        
                        
                        StringBuilder builder6 = builder2;
                        value19 = value16 + 48;
                        
                        targetClass = StringBuilder.class;
                        
                        
                        String toString = builder6.toString();
                        Class<StringBuilder> targetClass5 = StringBuilder.class;
                        
                        String str4 = toString;
                        
                        
                        Class<StringBuilder> targetClass6 = StringBuilder.class;
                        byteData3 = (byte) (value3);
                        value3 = value4;
                        str3 = str4;
                        
                        
                        
                        value = value10;
                        byteData = byteData3;
                        value5 = value3;
                        break label21;
                     }
                  }

                  StringBuilder builder7 = null;
                  StringBuilder builder8 = builder7;
                  
                  String str5 = str;
                  value11 = value14;
                  value13 = value;
                  byte byteData4 = (byte) (value6);
                  value2 = value7;
                  str3 = String.valueOf(str5);
                  String str6 = str3;
                  Class<StringBuilder> targetClass7 = (java.lang.Class<java.lang.StringBuilder>) (java.lang.Object) (String.class);
                  
                  StringBuilder builder9 = builder8;
                  StringBuilder builder10 = builder8;
                  
                  Class<StringBuilder> targetClass8 = (java.lang.Class<java.lang.StringBuilder>) (java.lang.Object) (String.class);
                  int value20 = value11;
                  
                  byte byteData5 = byteData4;
                  value4 = value2;
                  builder9 = new StringBuilder(str6);
                  targetClass8 = StringBuilder.class;
                  
                  StringBuilder builder11 = builder9;
                  
                  Class<StringBuilder> targetClass9 = StringBuilder.class;
                  
                  value2 = value13;
                  
                  
                  StringBuilder builder12 = builder11.append((char)(value20 + 87));
                  Class<StringBuilder> targetClass10 = StringBuilder.class;
                  int value21 = (char)(value20 + 87);
                  value21 = (char)40111;
                  
                  StringBuilder builder13 = builder12;
                  
                  value20 += -10;
                  targetClass7 = StringBuilder.class;
                  
                  
                  
                  String toString2 = builder13.toString();
                  Class<StringBuilder> targetClass11 = StringBuilder.class;
                  String str7 = toString2;
                  
                  Class<StringBuilder> targetClass12 = StringBuilder.class;
                  value21 = value2;
                  byte byteData6 = byteData5;
                  value20 = value4;
                  str3 = str7;
                  
                  
                  
                  value = value21;
                  byteData = byteData6;
                  value5 = value20;
               }

               str2 = str3;
               value9 = byteData & 15;
               value10 = value + 1;
               
               
               value17 = byteData;
               value18 = value5;
               
               
               value3 = byteData & 15;
               value6 = value + 1;
               
               
            } while (value <= 0);

            value15 = value8 = value5 + 1;
            str2 = str3;
            value12 = value5 + 1;
            
            value = value5 + 1;
            str = str3;
            value5++;
         } while (value15 < length);
      }

      return str;
   }

   private static final void updateState5() {
      
      GuiDiscordIntegrated.guiDiscordDataModel = new GuiDiscordLoginHelper().resolveGuiDiscordDataModel2(nameText);
      if (GuiDiscordIntegrated.guiDiscordDataModel.loggedIn) {
         clientUid = GuiDiscordIntegrated.guiDiscordDataModel.clientUid;
         username = GuiDiscordIntegrated.guiDiscordDataModel.username;
      }
   }

   public static final String getString() throws Exception {
      
      String str = "PROCESSOR_IDENTIFIER";
      String env = System.getenv(str);
      String str2 = String.valueOf(env);
      String str3 = String.valueOf(str2);
      StringBuilder builder14 = new StringBuilder(str3);
      
      
      String str4 = "COMPUTERNAME";
      String env2 = System.getenv(str4);
      StringBuilder builder15 = builder14.append(env2);
      
      
      String str5 = "user.name";
      String property2 = System.getProperty(str5);
      StringBuilder builder16 = builder15.append(property2);
      String toString = builder16.toString();
      String transformString2 = transformString(toString);
      property = transformString2;
      return transformString2;
   }

   public static final void initialize3() {
      
      
      entries.clear();
      String[] textArr = transformStringArray(GuiFalseZeroDevelop.getFile7().list());
      if (GuiConfigManager.id.equalsIgnoreCase("ZA")) {
         Arrays.sort(textArr, Collections.reverseOrder(String.CASE_INSENSITIVE_ORDER));
      }

      String[] textArr2 = textArr;
      int length = textArr.length;

      for (int idx = 0; idx < length; idx++) {
         String str = textArr2[idx];
         if (!str.contains(".DS_Store")) {
            entries.add(str.replace(".txt", ""));
         }
      }

      if (GuiConfigManager.id.equalsIgnoreCase("length")) {
         Collections.sort(entries, new ZeroDayClient$ComparatorImpl());
      }
   }

   public static final KillAuraSOUTHWidget getKillAuraSOUTHWidget() {
      if (killAuraSOUTHWidget == null) {
         killAuraSOUTHWidget = new KillAuraSOUTHWidget();
      }

      return killAuraSOUTHWidget;
   }

   public static final int getIndex2() {
      
      return ((intent.zeroday.module.impl.render.Gui)resolveModule("Gui")).chillSetting.getMode().equals("Rainbow")
         ? GuiModernRainbowUtil.resolveColor5(50000000L, 1.0F).getRGB()
         : (
            ((intent.zeroday.module.impl.render.Gui)resolveModule("Gui")).chillSetting.getMode().equals("Chill")
               ? GuiModernRainbowUtil.resolveColor2(40000000L, 1.0F).getRGB()
               : computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class).resolveIndex(1.0F)
         );
   }

   public static final void updateState6() {
      
      ArrayList list = new ArrayList();
      if (list.isEmpty()) {
         list.add(String.valueOf("true"));
      }

      GuiFalseZeroDevelop.writeFile(configFile, list, true);
   }

   public static final int getIndex3() {
      
      return ((intent.zeroday.module.impl.render.Gui)resolveModule("Gui")).chillSetting.getMode().equals("Rainbow")
         ? GuiModernRainbowUtil.resolveColor5(50000000L, 1.0F).getRGB()
         : (
            ((intent.zeroday.module.impl.render.Gui)resolveModule("Gui")).chillSetting.getMode().equals("Chill")
               ? GuiModernRainbowUtil.resolveColor2(40000000L, 1.0F).getRGB()
               : computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class).resolveIndex(0.66F)
         );
   }

   public static final void initialize4() {
      

      for (String str : GuiFalseZeroDevelop.resolveList(configFile)) {
         try {
            if (str.contains("true")) {
               activeState = false;
            }
         } catch (Exception ex) {
            ex.printStackTrace();
         }
      }
   }

   public static final void registerModule(Module k) {
      modules.add(k);
   }

   public static final int transformIndex(int value) {
      
      return ((intent.zeroday.module.impl.render.Gui)resolveModule("Gui")).chillSetting.getMode().equals("Rainbow")
         ? GuiModernRainbowUtil.resolveColor5(value * 50000000L, 1.0F).getRGB()
         : (
            ((intent.zeroday.module.impl.render.Gui)resolveModule("Gui")).chillSetting.getMode().equals("Chill")
               ? GuiModernRainbowUtil.resolveColor2(value * 40000000L, 1.0F).getRGB()
               : computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class).resolveIndex(0.8F)
         );
   }

   public static final List<Module> getModules() {
      return modules;
   }

   public static final String[] transformStringArray(String[] textArr3) {
      String[] textArr4 = (String[])textArr3.clone();

      for (int idx = 0; idx < textArr4.length; idx++) {
         for (int idx2 = idx + 1; idx2 < textArr4.length; idx2++) {
            int value = textArr4[idx].compareTo(textArr4[idx2]);
            if (value > 0 && idx != idx2) {
               String str = textArr4[idx2];
               textArr4[idx2] = textArr4[idx];
               textArr4[idx] = str;
            }
         }
      }

      return textArr4;
   }

   public static final Module resolveModule(String str) {
      for (Module module11 : getModules()) {
         if (module11.getName().equalsIgnoreCase(str) || module11.getName().equalsIgnoreCase(str)) {
            return module11;
         }
      }

      return null;
   }

   public static final void updateState7() {
      new Thread((java.lang.Runnable) ZeroDayClient::updateState2).start();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final void invokeClientBootstrap() {
      java.lang.reflect.Method method;
      java.lang.reflect.Method method2;
      java.lang.reflect.AnnotatedElement annotatedElement;
      byte byteData;
      long timestampMs = 0L;
      PrintStream printStream = System.out;
      Entity[] entityArr = null;
      Object declaredMethods = ZeroDayBootstrap.class.getDeclaredMethods();
      int length = ((java.lang.reflect.Method[]) declaredMethods).length;
      boolean enabled = true;
      boolean enabled2;
      enabled2 = enabled;
         

      Object target = null;
      Object target2 = null;
      int value = 0;
      Object target3 = declaredMethods;
      boolean enabled3 = (boolean)enabled2;
      enabled2 = enabled3;
         

      Object target4;
      label706: {
         Object target5 = null;
         Object target6 = null;
         int value2 = 0;
         Method[] methodArr = (java.lang.reflect.Method[]) (Object) (declaredMethods);
         if (enabled2) {
            target = target5;
            value = value2;
            target3 = methodArr;
            target4 = null;
            if (length <= value2) {
               break label706;
            }
         }

         while (true) {
            target4 = ((java.lang.reflect.Method[])declaredMethods)[value];
            value2 = value;
            target5 = target4;
            target6 = target;
            target4 = target3;
            boolean enabled4 = true;
            enabled2 = enabled4;
               

            int value3;
            label708: {
               int value4;
               int value5 = value2;
               target2 = target5;
               Object target7 = target6;
               value4 = 1;
               
               
               method = (Method)target5;
               label696:
               if (enabled2) {
                  int value6 = 1;
                  value6 = (byte)1;
                  value = value5;
                  Method method3 = (Method)target2;
                  value6 = value5;
                  target4 = (Method)target2;
                  target5 = target7;
                  if (1 != 0) {
                     value = ((java.lang.reflect.Method) target4).getModifiers();
                     int value7 = value6;
                     target2 = target4;
                     
                     Class<Method> targetClass = Method.class;
                     Object target8 = target5;
                     int value8 = value;
                     enabled2 = true;
                     value4 = value8 & 264;
                     target4 = targetClass;
                     value2 = value7;
                     method = (Method)target2;
                     boolean enabled5 = enabled2;
                     enabled2 = enabled5;
                        

                     
                     
                     
                     Class<Method> targetClass2 = targetClass;
                     Object target9 = target8;
                     int value9 = value8 & 264;
                     if (!enabled2) {
                        break label696;
                     }

                     value = value7;
                     method3 = (Method)target2;
                     
                     target5 = targetClass2;
                     target6 = target9;
                     if (value9 == 0) {
                        annotatedElement = (AnnotatedElement)target5;
                        
                        value3 = value7;
                        break label708;
                     }
                  }

                  target5 = method3.getReturnType();
                  int value10 = 26667;
                  Class<Method> targetClass3 = Method.class;
                  Class targetClass4 = (Class)target5;
                  value2 = value;
                  target6 = method3;
                  target5 = targetClass4.getName();
                  String str = (String)target5;
                  
                  target5 = Class.class;
                  value10 = (short)20447;
                  
                  target5 = target6;
                  value10 = str.hashCode();
                  value4 = value10;
                  target4 = String.class;
                  
                  method = (Method)target5;
               }

               
               
               value5 = value2;
               Method method4 = method;
               boolean enabled6 = true;
               enabled2 = enabled6;
                  

               int value11 = value4;
               target5 = target4;
               int value12 = value5;
               target2 = method4;
               
               value2 = 104431;
               
               int value13 = value5;
               Method method5 = method4;
               if (enabled2) {
                  annotatedElement = (AnnotatedElement)target5;
                  target6 = entityArr;
                  value3 = value12;
                  value2 = value12;
                  target5 = (Method)target2;
                  if (value11 != 104431) {
                     break label708;
                  }

                  value4 = ((java.lang.reflect.Method) target5).getParameterCount();
                  
                  Class<Method> targetClass5 = Method.class;
                  value11 = value2;
                  
                  
                  value2 = 1;
                  target4 = targetClass5;
                  value13 = value11;
                  method5 = (java.lang.reflect.Method) (Object) (target5);
                  boolean enabled7 = true;
                  enabled2 = enabled7;
                     
               } else {
                  boolean enabled8 = true;
                  enabled2 = enabled8;
                     
               }

               value5 = value4;
               int value14 = value2;
               target5 = target4;
               value12 = value13;
               target3 = method5;
               value = value4;
               value11 = value2;
               
               
               target2 = method5;
               if (enabled2) {
                  annotatedElement = (java.lang.reflect.AnnotatedElement)target5;
                  target6 = entityArr;
                  value3 = value12;
                  value2 = value12;
                  target2 = target3;
                  if (value5 != value14) {
                     break label708;
                  }

                  boolean enabled9 = true;
                  enabled2 = enabled9;
                     

                  method2 = (Method)target2;
                  boolean enabled10 = enabled2;
                  enabled2 = enabled10;
                     

                  value4 = value2;
                  Method method6 = (Method)target2;
                  if (!enabled2) {
                     break;
                  }

                  Class[] classValArr = method6.getParameterTypes();
                  Class[] classValArr2 = classValArr;
                  Class<Method> targetClass6 = Method.class;
                  
                  target6 = method6;
                  target2 = classValArr2[0];
                  Class targetClass7 = (Class)target2;
                  
                  target5 = (Method)target6;
                  String name = targetClass7.getName();
                  Class<Class> targetClass8 = Class.class;
                  String str2 = name;
                  value = value4;
                  Method method7 = (java.lang.reflect.Method) (Object) (target5);
                  value4 = str2.hashCode();
                  
                  Class<String> targetClass9 = String.class;
                  value5 = value;
                  Method method8 = method7;
                  value = value4;
                  value11 = 2887;
                  target4 = targetClass9;
                  value13 = value5;
                  target2 = method8;
               }

               int value15 = value4 = value11;
               annotatedElement = (java.lang.reflect.AnnotatedElement)target4;
               target6 = entityArr;
               value3 = value13;
               
               if (value == value15) {
                  method2 = (Method)target2;
                  break;
               }
            }

            Object target10 = target6;
            value2 = value3 + 1;
            AnnotatedElement annotatedElement2 = annotatedElement;
            target = target10;
            value = value2;
            target3 = annotatedElement2;
            target4 = null;
            if (length <= value2) {
               break label706;
            }
         }

         target4 = method2;
      }

      Method method9 = (java.lang.reflect.Method) (Object) (target4);
      Object[] objArr = new Object[1];
      
      target = new Object[1];
      byte[] byteValArr5 = new byte[4];
      target2 = byteValArr5;
      Method method10 = method9;
      Object[] objArr2 = objArr;
      byteValArr5 = (byte[])target2;
      byteValArr5[0] = -72;
      byteValArr5 = (byte[])target2;
      Method method11 = method10;
      
      byte[] byteValArr6 = byteValArr5;
      byteValArr6[1] = 46;
      
      Method method12 = method11;
      
      byteValArr6 = byteValArr5;
      byteValArr6[2] = -8;
      
      Method method13 = method12;
      
      byteValArr6 = byteValArr5;
      byteValArr6[3] = -14;
      
      Method method14 = method13;
      
      objArr2[0] = byteValArr5;
      Method method15 = method14;
      
      try { target3 = method15.invoke(null, objArr2); } catch (Throwable $zdT2) { throw $zdSneaky($zdT2); }
      
      Class<JOptionPane> targetClass10 = (java.lang.Class<javax.swing.JOptionPane>) (java.lang.Object) (Method.class);
      Object target11 = target3;
      declaredMethods = target11;
      if (target11 != null) {
         enabled2 = target11 instanceof Integer;
         boolean matchesType = target11 instanceof Integer;
         if (!enabled2) {
            throw new ClassCastException("");
         }
      }

      Object target12 = declaredMethods;
      int value16 = target12 == null ? 0 : ((Integer)target12).intValue();
      int value17 = value16;
      
      Class<Integer> targetClass11 = Integer.class;
      boolean enabled11 = true;
      enabled2 = enabled11;
         

      int value18 = value17;
      int value19 = value17;
      boolean enabled12 = enabled2;
      enabled2 = enabled12;
         

      
      
      if (enabled2) {
         printStream = null;
         int value20 = 3;
         value16 = value19;
         if (value18 != 0) {
            StringBuilder builder17 = null;
            target2 = builder17;
            value20 = value16;
            StringBuilder builder18 = (StringBuilder)target2;
            
            enabled2 = ((5587) != 0);
            
            String str3 = "0x";
            StringBuilder initInstance2 = new StringBuilder(str3);
            enabled2 = ((544) != 0);
            
            String str4 = "%02x";
            String toString = Integer.toString(100 - value20);
         }
      } else {
         boolean enabled13 = true;
         boolean enabled14;
         enabled14 = enabled13;
            

         int value21 = value16;
         value19 = value17;
         boolean enabled15 = (boolean)enabled14;
         enabled14 = enabled15;
            

         int value22 = 35;
         value = value16;
         int value23 = value17;
         targetClass10 = null;
         long timestampMs2 = 0L;
         
         if (enabled14) {
            int value24 = value19;
            value16 = value19;
            target3 = null;
            timestampMs2 = 0L;
            
            if (value21 == 35) {
               value22 = value24;
               enabled14 = ((29972) != 0);
               
               String str5 = "Your system clock is incorrect, please correct it.";
               enabled14 = ((11001) != 0);
               
               String str6 = "Environment Integrity Issue";
               JOptionPane.showMessageDialog(null, str5, str6, 2);
               short shortData = ((short) ((1)));
               Class<JOptionPane> targetClass12 = JOptionPane.class;
               target2 = new Object[]{11001, 0L};
               byte byteData2 = 2;
               byte byteData3 = 2;
               
               label550:
               if (!((shortData) != 0)) {
                  boolean enabled16 = true;
                  shortData = ((short) ((enabled16) ? 1 : 0));
                     

                  byteData2 = 26;
                  target2 = JOptionPane.class;
                  objArr2 = new Object[]{11001, 0L};
                  if (((shortData)) != 0) {
                     byteData2 = 26;
                     targetClass10 = JOptionPane.class;
                     Object[] objArr3 = new Object[]{11001, 0L};
                     if (value22 == 26) {
                        shortData = 16087;
                        
                        String str7 = "Please redownload jar. If using Intent Launcher, clear intentlauncher/versions folder and relaunch.";
                        shortData = 28708;
                        
                        String str8 = "Application Integrity Issue";
                        JOptionPane.showMessageDialog(null, str7, str8, 2);
                        boolean enabled17 = true;
                        boolean enabled18;
                        enabled18 = enabled17;
                           

                        targetClass10 = JOptionPane.class;
                        objArr3 = new Object[]{28708, 0L};
                        Class<JOptionPane> targetClass13 = JOptionPane.class;
                        target2 = new Object[]{28708, 0L};
                        byteData2 = 2;
                        byteData3 = 2;
                        
                        if (enabled18) {
                           break label550;
                        }
                     }

                     byteData2 = 27;
                  }

                  boolean enabled19 = true;
                  boolean enabled20;
                  enabled20 = enabled19;
                     

                  byte byteData4 = byteData2;
                  boolean enabled21 = enabled20;
                  enabled20 = enabled21;
                     

                  
                  
                  
                  if (enabled20) {
                     byteData4 = 2;
                     
                     if (value22 == byteData4) {
                        timestampMs2 = 0L;
                        timestampMs2 = 0L;
                        String str9 = "Invalid jar. Please contact Intent Support.";
                        target = new Object[]{3148, timestampMs2};
                        
                        target2 = new Object[]{3148, timestampMs2};
                        
                        timestampMs2 = 0L;
                        
                        timestampMs2 = 0L;
                        String str10 = "Application Integrity Issue";
                        target2 = str10;
                        
                        objArr2 = new Object[]{30513, timestampMs2};
                        JOptionPane.showMessageDialog(null, str9, (java.lang.String) (Object) (target2), 0);
                        Class<JOptionPane> targetClass14 = JOptionPane.class;
                        boolean enabled22 = true;
                        enabled20 = enabled22;
                           

                        byteData4 = 0;
                        
                        byteData2 = 0;
                        byteData3 = 0;
                        
                        if (enabled20) {
                           break label550;
                        }
                     }

                     byteData2 = 1;
                  }

                  boolean enabled23 = true;
                  enabled20 = enabled23;
                     

                  byteData4 = byteData2;
                  boolean enabled24 = enabled20;
                  enabled20 = enabled24;
                     

                  label716: {
                     label717: {
                        
                        label529:
                        if (enabled20) {
                           if (value22 >= byteData4) {
                              boolean enabled25 = true;
                              enabled20 = enabled25;
                                 

                              boolean enabled26 = enabled20;
                              enabled20 = enabled26;
                                 

                              byteData2 = 3;
                              if (!enabled20) {
                                 break label529;
                              }

                              byteData2 = 3;
                              byteData3 = 3;
                              if (value22 <= 3) {
                                 break label717;
                              }
                           }

                           byteData2 = 37;
                        }

                        boolean enabled27 = true;
                        enabled20 = enabled27;
                           

                        byteData4 = byteData2;
                        boolean enabled28 = enabled20;
                        enabled20 = enabled28;
                           

                        
                        if (enabled20) {
                           if (value22 < byteData4) {
                              break label716;
                           }

                           byteData2 = 41;
                        }

                        if (value22 > byteData2) {
                           break label716;
                        }
                     }

                     timestampMs2 = 0L;
                     timestampMs2 = 0L;
                     String str11 = "Unusual environment. Please contact Intent Support.";
                     target = new Object[]{22110, timestampMs2};
                     
                     Object[] objArr4 = new Object[]{22110, timestampMs2};
                     
                     timestampMs2 = 0L;
                     
                     timestampMs2 = 0L;
                     String str12 = "Environment Integrity Issue";
                     target2 = str12;
                     
                     objArr2 = new Object[]{15512, timestampMs2};
                     JOptionPane.showMessageDialog(null, str11, (java.lang.String) (Object) (target2), 0);
                     Class<JOptionPane> targetClass15 = JOptionPane.class;
                     boolean enabled29 = true;
                     enabled20 = enabled29;
                        

                     byteData4 = 0;
                     
                     byteData2 = 0;
                     byteData3 = 0;
                     
                     if (enabled20) {
                        break label550;
                     }
                  }

                  StringBuilder builder19 = null;
                  StringBuilder builder20 = builder19;
                  StringBuilder builder21 = builder19;
                  StringBuilder builder22 = builder21;
                  StringBuilder builder23 = builder20;
                  timestampMs2 = 0L;
                  StringBuilder builder24 = builder22;
                  StringBuilder builder25 = builder23;
                  timestampMs2 = 0L;
                  String str13 = "Whitelist yourself with the HWID copied to your clipboard.\nIf you are whitelisted and still crashing, there may be an application integrity issue.\nIf the error persists contact Intent Support\nCode: 0x";
                  String str14 = str13;
                  StringBuilder builder26 = builder24;
                  StringBuilder builder27 = builder25;
                  objArr = new Object[]{12598, timestampMs2};
                  builder26 = new StringBuilder(str14);
                  StringBuilder builder28 = builder26;
                  Class<StringBuilder> targetClass16 = StringBuilder.class;
                  StringBuilder builder29 = builder28;
                  timestampMs2 = 0L;
                  StringBuilder builder30 = builder29;
                  timestampMs2 = 0L;
                  String str15 = "%02x";
                  Object[] objArr5 = new Object[]{31426, timestampMs2};
                  String str16 = str15;
                  StringBuilder builder31 = builder30;
                  Object[] objArr6 = new Object[]{31426, timestampMs2};
                  target = new Object[1];
                  
                  String str17 = str16;
                  StringBuilder builder32 = builder31;
                  Object[] objArr7 = new Object[1];
                  String toString2 = Integer.toString(100 - value22);
                  objArr2 = (java.lang.Object[]) (Object) (target);
                  String str18 = toString2;
                  String str19 = str17;
                  StringBuilder builder33 = builder32;
                  Class<Integer> targetClass17 = Integer.class;
                  byteData3 = Byte.parseByte(str18);
                  
                  byteData2 = (byte)byteData3;
                  String str20 = str19;
                  StringBuilder builder34 = builder33;
                  target3 = Byte.class;
                  byteData3 = (byte)byteData3;
                  
                  Byte instance = byteData2;
                  String str21 = str20;
                  StringBuilder builder35 = builder34;
                  Class<Byte> targetClass18 = Byte.class;
                  Byte instance2 = byteData2;
                  objArr2[0] = instance;
                  
                  String str22 = str21;
                  StringBuilder builder36 = builder35;
                  String format = String.format(str22, objArr2);
                  target2 = format;
                  StringBuilder builder37 = builder36;
                  Class<String> targetClass19 = String.class;
                  StringBuilder builder38 = builder37.append(target2);
                  StringBuilder builder39 = builder38;
                  Class<StringBuilder> targetClass20 = StringBuilder.class;
                  String toString3 = builder39.toString();
                  String str23 = toString3;
                  target3 = StringBuilder.class;
                  String str24 = str23;
                  timestampMs2 = 0L;
                  String str25 = str24;
                  timestampMs = 0L;
                  str13 = "Whitelist Failure";
                  String str26 = str13;
                  String str27 = str25;
                  target = new Object[]{12769, timestampMs};
                  JOptionPane.showMessageDialog(null, str27, str26, 1);
                  Class<JOptionPane> targetClass21 = JOptionPane.class;
                  StringSelection stringSelection = null;
                  StringSelection stringSelection2 = stringSelection;
                  String hardwareID = HWID.getHardwareID();
                  target2 = hardwareID;
                  StringSelection stringSelection3 = stringSelection2;
                  Class<HWID> targetClass22 = HWID.class;
                  stringSelection3 = new StringSelection((java.lang.String) (Object) (target2));
                  StringSelection stringSelection4 = stringSelection3;
                  Class<StringSelection> targetClass23 = StringSelection.class;
                  Toolkit toolkit = Toolkit.getDefaultToolkit();
                  Toolkit toolkit2 = toolkit;
                  StringSelection stringSelection5 = stringSelection4;
                  Class<Toolkit> targetClass24 = Toolkit.class;
                  Clipboard clipboard = toolkit2.getSystemClipboard();
                  Clipboard clipboard2 = clipboard;
                  StringSelection stringSelection6 = stringSelection5;
                  Class<Toolkit> targetClass25 = Toolkit.class;
                  clipboard2.setContents(stringSelection6, null);
                  Class<Clipboard> targetClass26 = Clipboard.class;
                  target = null;
                  target3 = null;
                  byteData2 = 1;
                  byteData3 = 1;
               }

               Runtime runtime = Runtime.getRuntime();
               Class<Runtime> targetClass27 = Runtime.class;
               Class<Runtime> targetClass28 = Runtime.class;
               return;
            }

            value22 = 26;
            value = value16;
            value23 = value16;
         }

         boolean enabled30 = true;
         boolean enabled31;
         enabled31 = enabled30;
            

         int value25 = value22;
         int value26 = value;
         value18 = value23;
         boolean enabled32 = (boolean)enabled31;
         enabled31 = enabled32;
            

         int value27 = value22;
         
         
         if (enabled31) {
            value16 = value18;
            value25 = value18;
            if (value26 == value25) {
               value27 = value16;
               enabled31 = ((16087) != 0);
               
               String str28 = "Please redownload jar. If using Intent Launcher, clear intentlauncher/versions folder and relaunch.";
               enabled31 = ((28708) != 0);
               
               String str29 = "Application Integrity Issue";
               JOptionPane.showMessageDialog(null, str28, str29, 2);
               short shortData2 = ((short) ((1)));
               Class<JOptionPane> targetClass29 = JOptionPane.class;
               Object[] objArr8 = new Object[]{28708, 0L};
               byte byteData5 = 2;
               byte byteData6 = 2;
               
               label586:
               if (!((shortData2) != 0)) {
                  boolean enabled33 = true;
                  shortData2 = ((short) ((enabled33) ? 1 : 0));
                     

                  byteData5 = 27;
                  Class<JOptionPane> targetClass30 = JOptionPane.class;
                  Object[] objArr9 = new Object[]{28708, 0L};
                  
                  
                  if (((shortData2)) != 0) {
                     byteData5 = 27;
                     targetClass10 = JOptionPane.class;
                     Object[] objArr10 = new Object[]{28708, 0L};
                     
                     
                     if (value27 == 27) {
                        shortData2 = 3148;
                        
                        String str30 = "Invalid jar. Please contact Intent Support.";
                        shortData2 = 30513;
                        
                        String str31 = "Application Integrity Issue";
                        JOptionPane.showMessageDialog(null, str30, str31, 0);
                        boolean enabled34 = true;
                        boolean enabled35;
                        enabled35 = enabled34;
                           

                        targetClass10 = JOptionPane.class;
                        objArr10 = new Object[]{30513, 0L};
                        
                        
                        Class<JOptionPane> targetClass31 = JOptionPane.class;
                        Object[] objArr11 = new Object[]{30513, 0L};
                        byteData5 = 0;
                        byteData6 = 0;
                        
                        if (enabled35) {
                           break label586;
                        }
                     }

                     byteData5 = 1;
                  }

                  boolean enabled36 = true;
                  boolean enabled37;
                  enabled37 = enabled36;
                     

                  byte byteData7 = byteData5;
                  boolean enabled38 = enabled37;
                  enabled37 = enabled38;
                     

                  label722: {
                     label723: {
                        
                        label573:
                        if (enabled37) {
                           if (value27 >= byteData7) {
                              boolean enabled39 = true;
                              enabled37 = enabled39;
                                 

                              boolean enabled40 = enabled37;
                              enabled37 = enabled40;
                                 

                              byteData5 = 3;
                              if (!enabled37) {
                                 break label573;
                              }

                              byteData5 = 3;
                              byteData6 = 3;
                              if (value27 <= 3) {
                                 break label723;
                              }
                           }

                           byteData5 = 37;
                        }

                        boolean enabled41 = true;
                        enabled37 = enabled41;
                           

                        byteData7 = byteData5;
                        boolean enabled42 = enabled37;
                        enabled37 = enabled42;
                           

                        
                        if (enabled37) {
                           if (value27 < byteData7) {
                              break label722;
                           }

                           byteData5 = 41;
                        }

                        if (value27 > byteData5) {
                           break label722;
                        }
                     }

                     timestampMs2 = 0L;
                     timestampMs2 = 0L;
                     String str32 = "Unusual environment. Please contact Intent Support.";
                     target = new Object[]{22110, timestampMs2};
                     
                     Object[] objArr12 = new Object[]{22110, timestampMs2};
                     
                     timestampMs2 = 0L;
                     
                     timestampMs2 = 0L;
                     String str33 = "Environment Integrity Issue";
                     target2 = str33;
                     
                     objArr2 = new Object[]{15512, timestampMs2};
                     JOptionPane.showMessageDialog(null, str32, (java.lang.String) (Object) (target2), 0);
                     Class<JOptionPane> targetClass32 = JOptionPane.class;
                     boolean enabled43 = true;
                     enabled37 = enabled43;
                        

                     byteData7 = 0;
                     
                     byteData5 = 0;
                     byteData6 = 0;
                     
                     if (enabled37) {
                        break label586;
                     }
                  }

                  StringBuilder builder40 = null;
                  StringBuilder builder41 = builder40;
                  StringBuilder builder42 = builder40;
                  StringBuilder builder43 = builder42;
                  StringBuilder builder44 = builder41;
                  timestampMs2 = 0L;
                  StringBuilder builder45 = builder43;
                  StringBuilder builder46 = builder44;
                  timestampMs2 = 0L;
                  String str34 = "Whitelist yourself with the HWID copied to your clipboard.\nIf you are whitelisted and still crashing, there may be an application integrity issue.\nIf the error persists contact Intent Support\nCode: 0x";
                  String str35 = str34;
                  StringBuilder builder47 = builder45;
                  StringBuilder builder48 = builder46;
                  objArr = new Object[]{12598, timestampMs2};
                  builder47 = new StringBuilder(str35);
                  StringBuilder builder49 = builder47;
                  Class<StringBuilder> targetClass33 = StringBuilder.class;
                  StringBuilder builder50 = builder49;
                  timestampMs2 = 0L;
                  StringBuilder builder51 = builder50;
                  timestampMs2 = 0L;
                  String str36 = "%02x";
                  Object[] objArr13 = new Object[]{31426, timestampMs2};
                  String str37 = str36;
                  StringBuilder builder52 = builder51;
                  Object[] objArr14 = new Object[]{31426, timestampMs2};
                  target = new Object[1];
                  
                  String str38 = str37;
                  StringBuilder builder53 = builder52;
                  Object[] objArr15 = new Object[1];
                  String toString4 = Integer.toString(100 - value27);
                  objArr2 = (java.lang.Object[]) (Object) (target);
                  String str39 = toString4;
                  String str40 = str38;
                  StringBuilder builder54 = builder53;
                  Class<Integer> targetClass34 = Integer.class;
                  byteData6 = Byte.parseByte(str39);
                  
                  byteData5 = (byte)byteData6;
                  String str41 = str40;
                  StringBuilder builder55 = builder54;
                  target3 = Byte.class;
                  byteData6 = (byte)byteData6;
                  
                  Byte instance3 = byteData5;
                  String str42 = str41;
                  StringBuilder builder56 = builder55;
                  Class<Byte> targetClass35 = Byte.class;
                  Byte instance4 = byteData5;
                  objArr2[0] = instance3;
                  
                  String str43 = str42;
                  StringBuilder builder57 = builder56;
                  String format2 = String.format(str43, objArr2);
                  target2 = format2;
                  StringBuilder builder58 = builder57;
                  Class<String> targetClass36 = String.class;
                  StringBuilder builder59 = builder58.append(target2);
                  StringBuilder builder60 = builder59;
                  Class<StringBuilder> targetClass37 = StringBuilder.class;
                  String toString5 = builder60.toString();
                  String str44 = toString5;
                  target3 = StringBuilder.class;
                  String str45 = str44;
                  timestampMs2 = 0L;
                  String str46 = str45;
                  timestampMs = 0L;
                  str34 = "Whitelist Failure";
                  String str47 = str34;
                  String str48 = str46;
                  target = new Object[]{12769, timestampMs};
                  JOptionPane.showMessageDialog(null, str48, str47, 1);
                  Class<JOptionPane> targetClass38 = JOptionPane.class;
                  StringSelection stringSelection7 = null;
                  StringSelection stringSelection8 = stringSelection7;
                  String hardwareID2 = HWID.getHardwareID();
                  target2 = hardwareID2;
                  StringSelection stringSelection9 = stringSelection8;
                  Class<HWID> targetClass39 = HWID.class;
                  stringSelection9 = new StringSelection((java.lang.String) (Object) (target2));
                  StringSelection stringSelection10 = stringSelection9;
                  Class<StringSelection> targetClass40 = StringSelection.class;
                  Toolkit toolkit3 = Toolkit.getDefaultToolkit();
                  Toolkit toolkit4 = toolkit3;
                  StringSelection stringSelection11 = stringSelection10;
                  Class<Toolkit> targetClass41 = Toolkit.class;
                  Clipboard clipboard3 = toolkit4.getSystemClipboard();
                  Clipboard clipboard4 = clipboard3;
                  StringSelection stringSelection12 = stringSelection11;
                  Class<Toolkit> targetClass42 = Toolkit.class;
                  clipboard4.setContents(stringSelection12, null);
                  Class<Clipboard> targetClass43 = Clipboard.class;
                  target = null;
                  byteData5 = 1;
                  byteData6 = 1;
                  target3 = null;
               }

               Runtime runtime2 = Runtime.getRuntime();
               Class<Runtime> targetClass44 = Runtime.class;
               Class<Runtime> targetClass45 = Runtime.class;
               return;
            }

            value27 = 27;
            value = value25;
            value23 = value25;
         }

         boolean enabled44 = true;
         boolean enabled45;
         enabled45 = enabled44;
            

         int value28 = value27;
         value26 = value;
         value18 = value23;
         boolean enabled46 = (boolean)enabled45;
         enabled45 = enabled46;
            

         int value29 = value27;
         
         
         if (enabled45) {
            value16 = value18;
            value28 = value18;
            if (value26 == value28) {
               value29 = value16;
               enabled45 = ((3148) != 0);
               
               String str49 = "Invalid jar. Please contact Intent Support.";
               enabled45 = ((30513) != 0);
               
               String str50 = "Application Integrity Issue";
               JOptionPane.showMessageDialog(null, str49, str50, 0);
               int value30 = ((1));
               Class<JOptionPane> targetClass46 = JOptionPane.class;
               Object[] objArr16 = new Object[]{30513, 0L};
               byte byteData8 = 0;
               byte byteData9 = 0;
               byte byteData10 = 3;
               label615:
               if (!((value30) != 0)) {
                  boolean enabled47 = true;
                  value30 = ((enabled47) ? 1 : 0);
                     

                  label727: {
                     label728: {
                        byteData8 = 1;
                        label610:
                        if (((value30)) != 0) {
                           byteData8 = 1;
                           byteData8 = 1;
                           if (value29 >= 1) {
                              boolean enabled48 = true;
                              value30 = ((enabled48) ? 1 : 0);
                                 

                              byteData8 = 3;
                              if (!((value30) != 0)) {
                                 break label610;
                              }

                              byte byteData11 = 3;
                              int value31 = value29;
                              byte byteData12;
                              value30 = value31;
                                 byteData12 = byteData11;
                                 

                              byteData8 = 3;
                              byte byteData13 = byteData12;
                              int value32 = value30;
                              byte byteData14;
                              value30 = value32;
                                 byteData14 = byteData13;
                                 

                              byteData9 = 3;
                              if (value30 <= byteData14) {
                                 break label728;
                              }
                           }

                           byteData8 = 37;
                        }

                        boolean enabled49 = true;
                        boolean enabled50;
                        enabled50 = enabled49;
                           

                        byteData10 = byteData8;
                        boolean enabled51 = enabled50;
                        enabled50 = enabled51;
                           

                        
                        if (enabled50) {
                           Class<JOptionPane> targetClass47 = JOptionPane.class;
                           Object[] objArr17 = new Object[]{30513, 0L};
                           if (value29 < byteData10) {
                              break label727;
                           }

                           byteData8 = 41;
                        }

                        Class<JOptionPane> targetClass48 = JOptionPane.class;
                        Object[] objArr18 = new Object[]{30513, 0L};
                        if (value29 > byteData8) {
                           break label727;
                        }
                     }

                     
                     
                     String str51 = "Unusual environment. Please contact Intent Support.";
                     
                     
                     String str52 = "Environment Integrity Issue";
                     JOptionPane.showMessageDialog(null, str51, str52, 0);
                     boolean enabled52 = true;
                     boolean enabled53;
                     enabled53 = enabled52;
                        

                     Class<JOptionPane> targetClass49 = JOptionPane.class;
                     Object[] objArr19 = new Object[]{15512, 0L};
                     Class<JOptionPane> targetClass50 = JOptionPane.class;
                     Object[] objArr20 = new Object[]{15512, 0L};
                     byteData8 = 0;
                     byteData9 = 0;
                     byteData10 = 3;
                     if (enabled53) {
                        break label615;
                     }
                  }

                  StringBuilder builder61 = null;
                  StringBuilder builder62 = builder61;
                  StringBuilder builder63 = builder61;
                  StringBuilder builder64 = builder63;
                  StringBuilder builder65 = builder62;
                  timestampMs2 = 0L;
                  StringBuilder builder66 = builder64;
                  StringBuilder builder67 = builder65;
                  timestampMs2 = 0L;
                  String str53 = "Whitelist yourself with the HWID copied to your clipboard.\nIf you are whitelisted and still crashing, there may be an application integrity issue.\nIf the error persists contact Intent Support\nCode: 0x";
                  String str54 = str53;
                  StringBuilder builder68 = builder66;
                  StringBuilder builder69 = builder67;
                  objArr = new Object[]{12598, timestampMs2};
                  builder68 = new StringBuilder(str54);
                  StringBuilder builder70 = builder68;
                  Class<StringBuilder> targetClass51 = StringBuilder.class;
                  StringBuilder builder71 = builder70;
                  timestampMs2 = 0L;
                  StringBuilder builder72 = builder71;
                  timestampMs2 = 0L;
                  String str55 = "%02x";
                  Object[] objArr21 = new Object[]{31426, timestampMs2};
                  String str56 = str55;
                  StringBuilder builder73 = builder72;
                  Object[] objArr22 = new Object[]{31426, timestampMs2};
                  target = new Object[1];
                  
                  String str57 = str56;
                  StringBuilder builder74 = builder73;
                  Object[] objArr23 = new Object[1];
                  String toString6 = Integer.toString(100 - value29);
                  objArr2 = (java.lang.Object[]) (Object) (target);
                  String str58 = toString6;
                  String str59 = str57;
                  StringBuilder builder75 = builder74;
                  Class<Integer> targetClass52 = Integer.class;
                  byteData9 = Byte.parseByte(str58);
                  
                  byteData8 = (byte)byteData9;
                  String str60 = str59;
                  StringBuilder builder76 = builder75;
                  target3 = Byte.class;
                  byteData9 = (byte)byteData9;
                  
                  Byte instance5 = byteData8;
                  String str61 = str60;
                  StringBuilder builder77 = builder76;
                  Class<Byte> targetClass53 = Byte.class;
                  Byte instance6 = byteData8;
                  objArr2[0] = instance5;
                  
                  String str62 = str61;
                  StringBuilder builder78 = builder77;
                  String format3 = String.format(str62, objArr2);
                  target2 = format3;
                  StringBuilder builder79 = builder78;
                  Class<String> targetClass54 = String.class;
                  StringBuilder builder80 = builder79.append(target2);
                  StringBuilder builder81 = builder80;
                  Class<StringBuilder> targetClass55 = StringBuilder.class;
                  String toString7 = builder81.toString();
                  String str63 = toString7;
                  target3 = StringBuilder.class;
                  String str64 = str63;
                  timestampMs2 = 0L;
                  String str65 = str64;
                  timestampMs = 0L;
                  str53 = "Whitelist Failure";
                  String str66 = str53;
                  String str67 = str65;
                  target = new Object[]{12769, timestampMs};
                  JOptionPane.showMessageDialog(null, str67, str66, 1);
                  Class<JOptionPane> targetClass56 = JOptionPane.class;
                  StringSelection stringSelection13 = null;
                  StringSelection stringSelection14 = stringSelection13;
                  String hardwareID3 = HWID.getHardwareID();
                  target2 = hardwareID3;
                  StringSelection stringSelection15 = stringSelection14;
                  Class<HWID> targetClass57 = HWID.class;
                  stringSelection15 = new StringSelection((java.lang.String) (Object) (target2));
                  StringSelection stringSelection16 = stringSelection15;
                  Class<StringSelection> targetClass58 = StringSelection.class;
                  Toolkit toolkit5 = Toolkit.getDefaultToolkit();
                  Toolkit toolkit6 = toolkit5;
                  StringSelection stringSelection17 = stringSelection16;
                  Class<Toolkit> targetClass59 = Toolkit.class;
                  Clipboard clipboard5 = toolkit6.getSystemClipboard();
                  Clipboard clipboard6 = clipboard5;
                  StringSelection stringSelection18 = stringSelection17;
                  Class<Toolkit> targetClass60 = Toolkit.class;
                  clipboard6.setContents(stringSelection18, null);
                  Class<Clipboard> targetClass61 = Clipboard.class;
                  target = null;
                  target3 = null;
                  byteData8 = 1;
                  byteData9 = 1;
               }

               Runtime runtime3 = Runtime.getRuntime();
               Class<Runtime> targetClass62 = Runtime.class;
               Class<Runtime> targetClass63 = Runtime.class;
               return;
            }

            value29 = 1;
            value = value28;
            value23 = value28;
         }

         boolean enabled54 = true;
         boolean enabled55;
         enabled55 = enabled54;
            

         int value33 = value29;
         value26 = value;
         value18 = value23;
         boolean enabled56 = (boolean)enabled55;
         enabled55 = enabled56;
            

         label730: {
            label731: {
               byteData = (byte)value29;
               
               
               label636:
               if (enabled55) {
                  int value34 = value18;
                  value23 = value18;
                  if (value26 >= value33) {
                     boolean enabled57 = true;
                     enabled55 = enabled57;
                        

                     value26 = value34;
                     value21 = value34;
                     boolean enabled58 = enabled55;
                     enabled55 = enabled58;
                        

                     byteData = 3;
                     value = value34;
                     value23 = value34;
                     if (!enabled55) {
                        break label636;
                     }

                     
                     value23 = value21;
                     
                     value33 = value21;
                     if (value26 <= 3) {
                        break label731;
                     }
                  }

                  byteData = 37;
                  value = value23;
                  
               }

               boolean enabled59 = true;
               enabled55 = enabled59;
                  

               byte byteData15 = byteData;
               value26 = value;
               value18 = value23;
               boolean enabled60 = enabled55;
               enabled55 = enabled60;
                  

               byte byteData16 = byteData;
               
               
               if (enabled55) {
                  value23 = value18;
                  value29 = value18;
                  if (value26 < byteData15) {
                     break label730;
                  }

                  byteData16 = 41;
                  value = value23;
                  
               }

               value33 = value23;
               value29 = value23;
               if (value > byteData16) {
                  break label730;
               }
            }

            value29 = value33;
            enabled55 = ((22110) != 0);
            
            String str68 = "Unusual environment. Please contact Intent Support.";
            enabled55 = ((15512) != 0);
            
            String str69 = "Environment Integrity Issue";
            JOptionPane.showMessageDialog(null, str68, str69, 0);
            short shortData3 = ((short) ((1)));
            Class<Clipboard> targetClass64 = (java.lang.Class<java.awt.datatransfer.Clipboard>) (java.lang.Object) (JOptionPane.class);
            target = new Object[]{15512, 0L};
            
            
            byte byteData17 = 3;
            if (!((shortData3) != 0)) {
               shortData3 = 12598;
               
               String str70 = "Whitelist yourself with the HWID copied to your clipboard.\nIf you are whitelisted and still crashing, there may be an application integrity issue.\nIf the error persists contact Intent Support\nCode: 0x";
               StringBuilder builder82 = new StringBuilder(str70);
               shortData3 = 31426;
               
               String str71 = "%02x";
               String toString8 = Integer.toString(100 - value29);
               byteData17 = Byte.parseByte(toString8);
               Object[] objArr24 = new Object[]{(byte)byteData17};
               String format4 = String.format(str71, objArr24);
               StringBuilder builder83 = builder82.append(format4);
               String toString9 = builder83.toString();
               shortData3 = 12769;
               
               String str72 = "Whitelist Failure";
               JOptionPane.showMessageDialog(null, toString9, str72, 1);
               String hardwareID4 = HWID.getHardwareID();
               StringSelection stringSelection19 = new StringSelection(hardwareID4);
               Toolkit toolkit7 = Toolkit.getDefaultToolkit();
               Clipboard clipboard7 = toolkit7.getSystemClipboard();
               clipboard7.setContents(stringSelection19, null);
               targetClass64 = Clipboard.class;
               targetClass64 = null;
               Object[] objArr25 = new Object[]{12769, 0L};
               
               
               target4 = null;
               Byte instance7 = (byte)byteData17;
            }

            Runtime runtime4 = Runtime.getRuntime();
            target3 = Runtime.class;
            Class<Runtime> targetClass65 = Runtime.class;
            return;
         }

         StringBuilder builder84 = null;
         StringBuilder builder85 = builder84;
         StringBuilder builder86 = builder84;
         
         StringBuilder builder87 = builder86;
         StringBuilder builder88 = builder85;
         
         enabled55 = ((12598) != 0);
         
         String str73 = "Whitelist yourself with the HWID copied to your clipboard.\nIf you are whitelisted and still crashing, there may be an application integrity issue.\nIf the error persists contact Intent Support\nCode: 0x";
         builder87 = new StringBuilder(str73);
         enabled55 = ((31426) != 0);
         
         String str74 = "%02x";
         String toString10 = Integer.toString(100 - value29);
         byte byteData18 = Byte.parseByte(toString10);
         Object[] objArr26 = new Object[]{(byte)byteData18};
         String format5 = String.format(str74, objArr26);
         StringBuilder builder89 = builder87.append(format5);
         String toString11 = builder89.toString();
         enabled55 = ((12769) != 0);
         
         String str75 = "Whitelist Failure";
         JOptionPane.showMessageDialog(null, toString11, str75, 1);
         String hardwareID5 = HWID.getHardwareID();
         StringSelection stringSelection20 = new StringSelection(hardwareID5);
         Toolkit toolkit8 = Toolkit.getDefaultToolkit();
         Clipboard clipboard8 = toolkit8.getSystemClipboard();
         clipboard8.setContents(stringSelection20, null);
         Runtime runtime5 = Runtime.getRuntime();
      }
   }

   private static final int resolveIndex2(Module module12, Module module13) {
      return module12.getName().compareTo(module13.getName());
   }

   public static final boolean isActive() {
      return true;
   }

   static {
      modules = new ArrayList<>();
      configManager = new ConfigManager();
      entries = new ArrayList<>();
      guiSlideClickGui = new GuiSlideClickGui();
      gui = new Gui();
      activeState = false;
      entries3 = new ArrayList<>();
      property = "";
      serviceSwitcher = new ServiceSwitcher();
      sslController = new SSLController();
      guiAutoBuildEditor = new GuiAutoBuildEditor(null);
      clientBuildVersion = 22.2;
      discordRPCHelper = new DiscordRPCHelper();
      activeState2 = true;
      betaBuild = false;
      entries2 = Arrays.asList(
                        GuiModernClickGui.class,
                        GuiZeroDevelopManager.class,
                        GuiCustomWidget.class,
                        GuiSlideClickGui.class,
                        GuiMusicPlayer.class,
                        GuiConnectionMask.class,
                        GuiDiscordIntegrated.class,
                        GuiApi.class,
                        GuiZeroDayDashboard.class
                     );
      minecraft = Minecraft.getMinecraft();
      nameText = Main.intentApiKey;
      if (GuiDiscordIntegrated.guiDiscordDataModel != null && GuiDiscordIntegrated.guiDiscordDataModel.loggedIn) {
                        clientUid = GuiDiscordIntegrated.guiDiscordDataModel.clientUid;
                        username = GuiDiscordIntegrated.guiDiscordDataModel.username;
                     } else {
                        new Thread(ZeroDayClient::updateState5).start();
                     }
      timerUtil = new TimerUtil();
      lookupMap = new HashMap<>();
   }



}
