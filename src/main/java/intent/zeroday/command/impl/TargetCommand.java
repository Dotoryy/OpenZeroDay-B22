package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.combat.KillAura;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityGiantZombie;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;

public final class TargetCommand extends Command {
   
   public static boolean hasEmpty;
   public transient Map<String, Class<? extends Entity>> lookupMap;
   public static List<Class<? extends Entity>> entries;
   
   public static List<String> entries2;
   

   @Override
   public String getDescription(long timestampMs) {
      return "Target specific entities with KillAura";
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "target";
   }

   static {
      entries2 = new ArrayList<>();
      entries = new ArrayList<>();
   }




   @Override
   public String getName() {
      return "target";
   }

   public TargetCommand() {
      super();
      
      this.lookupMap = new HashMap<>();
      this.lookupMap.put("Cave_Spider", EntityCaveSpider.class);
      this.lookupMap.put("Spider", EntitySpider.class);
      this.lookupMap.put("Pig", EntityPig.class);
      this.lookupMap.put("Sheep", EntitySheep.class);
      this.lookupMap.put("Cow", EntityCow.class);
      this.lookupMap.put("Mooshroom", EntityMooshroom.class);
      this.lookupMap.put("Wolf", EntityWolf.class);
      this.lookupMap.put("Chicken", EntityChicken.class);
      this.lookupMap.put("Ocelot", EntityOcelot.class);
      this.lookupMap.put("Rabbit", EntityRabbit.class);
      this.lookupMap.put("Silverfish", EntitySilverfish.class);
      this.lookupMap.put("Endermite", EntityEndermite.class);
      this.lookupMap.put("Creeper", EntityCreeper.class);
      this.lookupMap.put("Enderman", EntityEnderman.class);
      this.lookupMap.put("Snowman", EntitySnowman.class);
      this.lookupMap.put("Skeleton", EntitySkeleton.class);
      this.lookupMap.put("Witch", EntityWitch.class);
      this.lookupMap.put("Blaze", EntityBlaze.class);
      this.lookupMap.put("Zombie_Pigman", EntityPigZombie.class);
      this.lookupMap.put("Zombie", EntityZombie.class);
      this.lookupMap.put("Slime", EntitySlime.class);
      this.lookupMap.put("Magma Cube", EntityMagmaCube.class);
      this.lookupMap.put("Giant", EntityGiantZombie.class);
      this.lookupMap.put("Ghast", EntityGhast.class);
      this.lookupMap.put("Squid", EntitySquid.class);
      this.lookupMap.put("Villager", EntityVillager.class);
      this.lookupMap.put("Iron_Golem", EntityIronGolem.class);
      this.lookupMap.put("Bat", EntityBat.class);
      this.lookupMap.put("Guardian", EntityGuardian.class);
      this.lookupMap.put("Ender_Dragon", EntityDragon.class);
      this.lookupMap.put("Wither", EntityWither.class);
      this.lookupMap.put("Horse", EntityHorse.class);
      this.lookupMap.put("Player", EntityPlayer.class);
      this.lookupMap.put("Monsters", EntityMob.class);
      this.lookupMap.put("Animals", EntityAnimal.class);
      this.lookupMap.put("Player", EntityPlayer.class);
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      boolean enabled = false;
      if (!textArr[0].isEmpty() && !textArr[0].equalsIgnoreCase("help")) {
         if (textArr[0].equalsIgnoreCase("remove")) {
            enabled = true;
            int value = 0;
            String str3 = "";
            String[] textArr2 = textArr;
            int length = textArr.length;

            for (int idx = 0; idx < length; idx++) {
               String str4 = textArr2[idx];
               if (value > 0) {
                  for (String str5 : this.lookupMap.keySet()) {
                     if (str5.equalsIgnoreCase(str4)) {
                        if (entries.contains(this.lookupMap.get(str5))) {
                           entries.remove(this.lookupMap.get(str5));
                           hasEmpty = true;
                           str3 = str3 + str5.replace("_", " ") + ", ";
                        }
                        break;
                     }
                  }
               }

               value++;
            }

            if (!str3.isEmpty()) {
               ZeroDayClient.updateString2("\u00a7cRemoved \u00a7f" + str3.substring(0, str3.length() - 2) + " from target list");
            }
         }

         if (textArr[0].equalsIgnoreCase("none") || textArr[0].equalsIgnoreCase("empty")) {
            enabled = true;
            entries.clear();
            entries2.clear();
            hasEmpty = true;
            
            
            ZeroDayClient.updateString2("\u00a7cEmptied target list");
         }

         if (textArr[0].equalsIgnoreCase("reset")) {
            enabled = true;
            hasEmpty = false;
            KillAura killAura = ZeroDayClient.computeObjectFromClass(KillAura.class);
            entries.clear();
            entries2.clear();
            if (killAura.neutralsSetting.canAcceptString3("Monsters")) {
               entries.add(EntityMob.class);
            }

            if (killAura.neutralsSetting.canAcceptString3("Players")) {
               entries.add(EntityPlayer.class);
            }

            if (killAura.neutralsSetting.canAcceptString3("Animals")) {
               entries.add(EntityAnimal.class);
            }

            if (killAura.neutralsSetting.canAcceptString3("Neutrals")) {
               entries.add(EntitySquid.class);
               entries.add(EntityVillager.class);
               entries.add(EntitySlime.class);
               entries.add(EntityIronGolem.class);
            }

            ZeroDayClient.updateString2("\u00a7aTarget list now populated with entities targetted by \u00a7aKillAura settings");
         }

         if (textArr[0].equalsIgnoreCase("player")) {
            enabled = true;
            String str6 = "";
            int value2 = 0;
            String[] textArr3 = textArr;
            int length2 = textArr.length;

            for (int idx2 = 0; idx2 < length2; idx2++) {
               String str7 = textArr3[idx2];
               if (value2 > 0 && !entries2.contains(str7)) {
                  entries2.add(str7);
                  hasEmpty = true;
                  str6 = str6 + str7 + ", ";
               }

               value2++;
            }

            if (!str6.isEmpty()) {
               ZeroDayClient.updateString2("\u00a7aAdded \u00a7f" + str6.substring(0, str6.length() - 2) + " to target list");
            }
         }

         if (!enabled) {
            String str8 = "";
            String[] textArr4 = textArr;
            int length3 = textArr.length;

            for (int idx3 = 0; idx3 < length3; idx3++) {
               String str9 = textArr4[idx3];

               for (String str10 : this.lookupMap.keySet()) {
                  if (str10.equalsIgnoreCase(str9)) {
                     if (!entries.contains(this.lookupMap.get(str10))) {
                        entries.add(this.lookupMap.get(str10));
                        hasEmpty = true;
                        str8 = str8 + str10.replace("_", " ") + ", ";
                     }
                     break;
                  }
               }
            }

            if (!str8.isEmpty()) {
               ZeroDayClient.updateString2("\u00a7aAdded \u00a7f" + str8.substring(0, str8.length() - 2) + " to target list");
            }
         }
      } else {
         enabled = true;
         ZeroDayClient.updateString2(
            CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
               + "target \u00a76Entity... \u00a77(e.g. iron_golem player)\u00a7f | Add one or more entities to target list"
         );
         ZeroDayClient.updateString2(
            CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
               + "target \u00a7cplayer \u00a76Usernames... \u00a77(e.g. LmaoWut, Dank19)\u00a7f | Add one or more players to target list by username"
         );
         ZeroDayClient.updateString2(
            CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "target \u00a7cremove \u00a76Entity... \u00a7f| Remove one or more entities from target list"
         );
         ZeroDayClient.updateString2(
            CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "target \u00a7cempty \u00a7f/ \u00a7cnone \u00a7f| Target no entities until appended"
         );
         ZeroDayClient.updateString2(
            CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "target \u00a7creset \u00a7f| Populate target list with entities chosen by KillAura settings"
         );
      }
   }

   public static final boolean canAcceptEntity(Entity entity2) {
      if (!hasEmpty) {
         return true;
      }

      for (Class targetClass : entries) {
         if (targetClass.isInstance(entity2)) {
            return true;
         }
      }

      for (String str : entries2) {
         if (str.equals(entity2.getName())) {
            return true;
         }
      }

      return false;
   }

   

   
}
