package intent.zeroday.setting.impl;

import intent.zeroday.module.Module;
import intent.zeroday.setting.Setting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.util.module.KillAuraMapEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public final class MultiBooleanSetting extends Setting {
   public transient Map<String, AnimationTimer> lookupMap;
   public transient List<String> entries;
   public transient AnimationTimer animationTimer;
   public transient boolean active;
   public transient List<String> key;
   private transient Map<String, Boolean> lookupMap2 = new HashMap<>();
   private transient String nameText;
   public transient AnimationTimer animationTimer2;

   public String getNameText() {
      return this.nameText;
   }

   public boolean canAcceptString(String str, boolean enabled) {
      
      boolean enabled2 = this.lookupMap2.containsKey(str);
      if (enabled2) {
            this.lookupMap2.put(str, enabled);
            if (!this.key.contains(str) && enabled) {
               this.key.add(str);
            }

            if (this.key.contains(str) && !enabled) {
               this.key.remove(str);
            }

            return true;
         }

         enabled2 = false;

      return enabled2;
   }

   private void handleString(String str, Boolean booleanVal) {
      AnimationTimer animationTimer3 = new AnimationTimer();
      animationTimer3.setImmediate(booleanVal ? 1 : 0);
      this.lookupMap.put(str, animationTimer3);
   }

   public String getString() {
      return this.key.stream().collect(Collectors.joining(":"));
   }

   public boolean canAcceptString2(String str) {
      if (this.lookupMap2.containsKey(str)) {
         boolean enabled = this.canAcceptString3(str);
         this.handleString2(str, !enabled);
         return !enabled;
      } else {
         return false;
      }
   }

   private static final String resolveString(Entry mapEntry) {
      return (String)mapEntry.getKey();
   }

   private static final boolean canAcceptMapEntry(Entry mapEntry) {
      return (Boolean)mapEntry.getValue();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void updateKillAuraMapEntryArray(KillAuraMapEntry<String, Boolean>... killAuraMapEntryArr) {
      
      this.key.clear();
      this.lookupMap2.clear();
      
      this.entries.clear();
      KillAuraMapEntry[] killAuraMapEntryArr2 = killAuraMapEntryArr;
      int length = killAuraMapEntryArr.length;
      int value = 0;
      

      while (value < length) {
         KillAuraMapEntry killAuraMapEntry = killAuraMapEntryArr2[value];
         this.lookupMap2.put((String)killAuraMapEntry.getKey(), (Boolean)killAuraMapEntry.getValue());
         this.entries.add((String)killAuraMapEntry.getKey());
         value++;
      }

      this.key = new ArrayList<>(
         this.lookupMap2
            .entrySet()
            .stream()
            .filter((java.util.function.Predicate<java.util.Map.Entry>) MultiBooleanSetting::canAcceptMapEntry)
            .map((java.util.function.Function<java.util.Map.Entry, java.lang.String>) MultiBooleanSetting::resolveString)
            .collect(Collectors.toList())
      );
      this.lookupMap2.forEach((java.util.function.BiConsumer<java.lang.String, java.lang.Boolean>) this::handleString);
   }

   public Map<String, Boolean> getLookupMap2() {
      return this.lookupMap2;
   }

   public boolean canAcceptString3(String str) {
      return this.getKey().contains(str);
   }

   @Override
   public String toString() {
      return "[" + this.getString().replace(":", ",") + "]";
   }

   public void handleString2(String str, boolean enabled) {
      if (this.lookupMap2.containsKey(str)) {
         this.lookupMap2.put(str, enabled);
         if (!this.key.contains(str) && enabled) {
            this.key.add(str);
         }

         if (this.key.contains(str) && !enabled) {
            this.key.remove(str);
         }
      }
   }

   public MultiBooleanSetting(String str, Module module2, KillAuraMapEntry<String, Boolean>... killAuraMapEntryArr3) {
      this(str, module2, null, killAuraMapEntryArr3);
   }

   public String[] getStringArray() {
      return this.lookupMap2.keySet().toArray(new String[this.lookupMap2.size()]);
   }

   public List<String> getKey() {
      return this.key;
   }

   public MultiBooleanSetting(String nameText, Module module3, Supplier<Boolean> supplier, KillAuraMapEntry<String, Boolean>... killAuraMapEntryArr4) {
      super(module3, nameText, supplier);
      
      this.animationTimer = new AnimationTimer();
      this.animationTimer2 = new AnimationTimer();
      this.lookupMap = new HashMap<>();
      this.key = new ArrayList<>();
      
      this.entries = new ArrayList<>();
      this.nameText = nameText;
      int value = ((this.active) ? 1 : 0);
      value = this.active ? 1 : 0;

      this.animationTimer2.setImmediate(value);
      this.updateKillAuraMapEntryArray(killAuraMapEntryArr4);
   }
}
