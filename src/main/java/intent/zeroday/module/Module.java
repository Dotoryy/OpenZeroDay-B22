package intent.zeroday.module;
import store.intent.zerodevelop.api.Client;
import store.intent.zerodevelop.api.GameSettings;
import store.intent.zerodevelop.api.World;
import store.intent.zerodevelop.api.Player;
import java.util.function.Consumer;
import java.util.ConcurrentModificationException;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.Collection;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.Event;
import intent.zeroday.event.EventBus;
import intent.zeroday.event.EventTarget;
import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.module.impl.develop.ZeroDevelop;
import intent.zeroday.setting.Setting;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.KeybindSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.util.ModuleHelper;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.BiConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S02PacketChat;
import store.intent.zerodevelop.executor.settings.ToggleSetting;

public class Module {
   public transient String displayName;
   private transient int count8;
   public transient AnimationTimer animationTimer2;
   private transient boolean enabled5;
   public transient store.intent.zerodevelop.executor.Module module;
   private transient int count9;
   public transient AnimationTimer animationTimer3;
   public transient long timestampMs2;
   public transient long lastTimeMs2;
   public transient Map<Packet<?>, Integer> lookupMap3;
   public transient List<Module$StateType> entries3;
   public transient String name;
   public transient AnimationTimer animationTimer4;
   public transient int keyBind;
   public transient AnimationTimer animationTimer5;
   public transient String description;
   public transient BooleanSetting hiddenSetting;
   public transient List<ModuleHelper> entries4;
   public transient ArrayList<Setting> settings;
   public transient long lastTimeMs3;
   public transient boolean active11;
   private transient Category category;
   public transient boolean enabled;
   public static int count10 = 0;
   public transient long lastTimeMs4;
   public transient boolean active12;
   public transient KeybindSetting keybindSetting;
   public static Minecraft mc = Minecraft.getMinecraft();

   public void setEnabled5(boolean enabled5) {
      this.enabled5 = enabled5;
   }

   public int getCount8() {
      return this.count8;
   }

   public int getCount9() {
      return this.count9;
   }

   public void updateSetting(Setting setting2) {
      if (!this.settings.contains(setting2)) {
         this.settings.add(setting2);
      }
   }

   public String getName() {
      return this.name;
   }

   public void onEnable() {
      
      
      if (this.module != null) {
         EventBus.register(this);
         this.updateState7();
         this.resetState3();
         this.updateRunnable((java.lang.Runnable) this::updateState12);
      }
   }

   private void updateState5() {
      this.module.update();
   }

   public boolean isActive6() {
      return this.isEnabled();
   }

   public void setKeyBind(int keyBind) {
      this.keyBind = keyBind;
   }

   private void updateState6() {
      this.module.tick();
   }

   public void updateModuleStateTypeArray(Module$StateType... stateTypeArr) {
      this.entries3 = new ArrayList<>(Arrays.asList(stateTypeArr));
   }

   public void updateState7() {
      if (this.module != null) {
         for (Setting setting3 : this.settings) {
            for (store.intent.zerodevelop.executor.settings.Setting setting4 : this.module.settings) {
               if (setting3.nameText3.equals(setting4.getName())) {
                  if (setting3 instanceof NumberSetting) {
                     NumberSetting numberSetting = (NumberSetting)setting3;
                     ((store.intent.zerodevelop.executor.settings.NumberSetting)setting4).setValue(numberSetting.getValue());
                  }

                  if (setting3 instanceof BooleanSetting) {
                     BooleanSetting booleanSetting = (BooleanSetting)setting3;
                     ((ToggleSetting)setting4).setEnabled(booleanSetting.isEnabled());
                  }

                  if (setting3 instanceof ModeSetting) {
                     ModeSetting modeSetting = (ModeSetting)setting3;
                     ((store.intent.zerodevelop.executor.settings.ModeSetting)setting4).setCurrent(modeSetting.getMode());
                  }
               }
            }
         }
      }
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public void toggle() {
      
      
      
      this.enabled = !this.enabled;
      if (this.enabled) {
         this.onEnable();
         this.updateState8();
         this.enabled5 = true;
         Random random = new Random();
         StringBuilder builder = new StringBuilder();
         builder.append("0x");

         while (builder.length() < 10) {
            builder.append(Integer.toHexString(random.nextInt()));
         }

         builder.setLength(8);
         this.count9 = Integer.decode(builder.toString());
      } else {
         this.timestampMs2 = System.currentTimeMillis();
         this.updateState9();
         this.onDisable();
      }
   }

   public void resetState2() {
      this.lastTimeMs2++;
   }

   public void resetState3() {
      this.module.player = mc.thePlayer;
      this.module.world = mc.theWorld;
      this.module.gameSettings = mc.gameSettings;
      this.module.client = ZeroDayClient.zeroDevelopClientBridge;
   }

   public boolean isActive7() {
      return this.timestampMs2 >= System.currentTimeMillis() - 1200000L;
   }

   public Module(String name, String description, int keyBind, int count8, Category category2) {
      
      
      this.animationTimer2 = new AnimationTimer();
      this.settings = new ArrayList<>();
      this.entries4 = new ArrayList<>();
      this.entries3 = new ArrayList<>();
      this.animationTimer4 = new AnimationTimer();
      this.animationTimer3 = new AnimationTimer();
      this.animationTimer5 = new AnimationTimer();
      this.timestampMs2 = 0L;
      this.lastTimeMs2 = 0L;
      this.lookupMap3 = new HashMap<>();
      this.displayName = this.name = name;
      this.description = description;
      this.keyBind = keyBind;
      this.enabled = false;
      this.count8 = count8;
      this.category = category2;
      this.updateState10();
   }

   public void setCategory(Category category3) {
      this.category = category3;
   }

   public void updateState() {
      
      if (this.module != null && this.enabled) {
         this.updateState7();
         this.resetState3();
         this.updateRunnable((java.lang.Runnable) this::updateState5);
      }
   }

   public Setting getSettingByName(String str) {
      for (Setting setting5 : this.getSettings()) {
         if (setting5.getMode().equalsIgnoreCase(str)) {
            return setting5;
         }
      }

      return null;
   }

   public void handlePacket(Packet<?> packet, int value) {
      if (this.lookupMap3 == null) {
         this.lookupMap3 = new HashMap<>();
      }

      synchronized (this.lookupMap3) {
         this.lookupMap3.put(packet, value);
      }
   }

   public void updateRunnable(Runnable runnable) {
      
      
      

      try {
         runnable.run();
      } catch (Exception | Error err) {
         if (ZeroDevelop.hasDebugModeSetting) {
            GuiZeroCustomUtil.handleString(
               "Exception in " + this.name,
               err.getClass().getSimpleName()
                  + " - "
                  + err.getMessage()
                  + " - at line "
                  + err.getStackTrace()[0].getLineNumber()
                  + " in "
                  + err.getStackTrace()[0].getMethodName(),
               4000L,
               GuiZeroModeType.DEVELOP
            );
            this.toggle();
         }
      }
   }

   public boolean canAcceptString(String str) {
      return true;
   }

   public void setName(String name) {
      this.name = name;
   }

   public Category getCategory() {
      return this.category;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void updateState8() {
      for (ModuleHelper moduleHelper : this.entries4) {
         EventBus.eventBus.handleClass2(moduleHelper.componentRef, moduleHelper.biConsumer, moduleHelper.valueRef);
      }
   }

   public String getDescription() {
      return this.description;
   }

   public void updateState9() {
      for (ModuleHelper moduleHelper2 : this.entries4) {
         EventBus.eventBus.handleClass(moduleHelper2.componentRef, moduleHelper2.biConsumer);
      }
   }

   public void updateState10() {
      
      
      Method[] methodArr;
      int length = (methodArr = this.getClass().getDeclaredMethods()).length;

      for (int idx = 0; idx < length; idx++) {
         Method method = methodArr[idx];
         if ((method.getModifiers() & 8) == 0
            && method.getParameterTypes().length == 1
            && Event.class.isAssignableFrom(method.getParameterTypes()[0])
            && !method.isAnnotationPresent(EventTarget.class)) {
            method.setAccessible(true);
            BiConsumer biConsumer2 = EventBus.eventBus.resolveBiConsumer2(this.getClass(), method);
            this.entries4.add(new ModuleHelper((Class<? extends Event<?>>)method.getParameterTypes()[0], this, biConsumer2));
         }
      }
   }

   public boolean isEnabled5() {
      return this.enabled5;
   }

   private void updateState11() {
      this.module.onDisable();
   }

   public void setEnabled(boolean enabled) {
      
      
      
      boolean enabled2 = this.enabled;
      this.enabled = enabled;
      if (this.enabled != enabled2) {
         if (!enabled) {
            this.timestampMs2 = System.currentTimeMillis();
            this.onDisable();
            this.updateState9();
         } else {
            this.onEnable();
            this.updateState8();
         }
      }
   }

   private void updateState12() {
      this.module.onEnable();
   }

   public void renderOverlay() {
   }

   public void onDisable() {
      
      if (this.module != null) {
         EventBus.unregister(this);
         this.updateState7();
         this.resetState3();
         this.updateRunnable((java.lang.Runnable) this::updateState11);
      }
   }

   public void onMinecraft2(final EventMinecraft eventMinecraft) {
        
        
        
        
        if (this.module != null && this.enabled) {
            if (this.module.getSuffix() != null && !this.module.getSuffix().isEmpty()) {
                this.setDisplayName(String.valueOf(this.getName()) + " §7" + this.module.getSuffix());
            }
            else {
                this.setDisplayName(this.getName());
            }
            this.updateRunnable((java.lang.Runnable) this::updateState6);
        }
        if (this.lookupMap3 != null && !this.lookupMap3.isEmpty()) {
            try {
                final List<Packet> list = new ArrayList<Packet>();
                for (final Map.Entry<Packet, Integer> mapEntry : ((Map<Packet, Integer>)(Map)this.lookupMap3).entrySet()) {
                    final int intValue = mapEntry.getValue();
                    if (intValue > 0) {
                        mapEntry.setValue(intValue - 1);
                    }
                    else {
                        if (Module.mc.thePlayer != null && Module.mc.thePlayer.sendQueue != null) {
                            Module.mc.thePlayer.sendQueue.addToSendQueueSilent(mapEntry.getKey());
                        }
                        list.add(mapEntry.getKey());
                    }
                }
                list.forEach((java.util.function.Consumer<net.minecraft.network.Packet>) this.lookupMap3::remove);
            }
            catch (final ConcurrentModificationException ex3) {
                ex3.printStackTrace();
            }
        }
    }

   public int getKeyBind() {
      return this.keyBind;
   }

   public ArrayList<Setting> getSettings() {
      return this.settings;
   }

   public Module(String name, String description, int keyBind, int count8, Category category4, store.intent.zerodevelop.executor.Module module2) {
      
      
      this.animationTimer2 = new AnimationTimer();
      this.settings = new ArrayList<>();
      this.entries4 = new ArrayList<>();
      this.entries3 = new ArrayList<>();
      this.animationTimer4 = new AnimationTimer();
      this.animationTimer3 = new AnimationTimer();
      this.animationTimer5 = new AnimationTimer();
      this.timestampMs2 = 0L;
      this.lastTimeMs2 = 0L;
      this.lookupMap3 = new HashMap<>();
      this.displayName = this.name = name;
      this.description = description;
      this.keyBind = keyBind;
      this.enabled = false;
      this.count8 = count8;
      this.category = category4;
      this.module = module2;
      this.module.player = mc.thePlayer;
      this.module.world = mc.theWorld;
      this.module.gameSettings = mc.gameSettings;
      this.updateState10();
   }

   public void setDisplayName(String displayName) {
      this.displayName = displayName;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public boolean canAcceptS02PacketChat(S02PacketChat s02PacketChat) {
      return true;
   }

   public void updateState13() {
      
      
      this.keybindSetting = new KeybindSetting(this.keyBind, this);
      this.hiddenSetting = new BooleanSetting("Hidden", false, this);
   }
}
