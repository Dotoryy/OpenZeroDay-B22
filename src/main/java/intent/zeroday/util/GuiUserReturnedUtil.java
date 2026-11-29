package intent.zeroday.util;
import intent.zeroday.wdl.handler.GuiWdlApiHandler;
import intent.zeroday.wdl.handler.GuiWdlApiHelper;
import intent.zeroday.wdl.handler.WDLManagerClazzUtil;
import intent.zeroday.wdl.handler.WdlPermissionsUtil;


import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import intent.zeroday.wdl.WDLManager;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityHanging;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.item.EntityEnderEye;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.EntityAmbientCreature;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import intent.zeroday.wdl.WDLModInfo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class GuiUserReturnedUtil {
   private static Logger logger;
   public static Map<String, Class<?>> wdlFailedMap;
   public static Map<Class<?>, String> lookupMap;

   public static final String resolveString(Entity entity2) {
      
      
      
      
      String entityString = EntityList.getEntityString(entity2);

      for (WDLModInfo wdlModInfo : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(GuiWdlApiHandler.class))) {
         if (((GuiWdlApiHandler)wdlModInfo.guiWdlApi).getMultimap().containsKey(entityString)) {
            String str = ((GuiWdlApiHandler)wdlModInfo.guiWdlApi).resolveString(entity2);
            if (str != null) {
               return str;
            }
         }
      }

      return entityString;
   }

   public static final int resolveIndex(String str) {
      
      
      
      
      if (str == null) {
         return -1;
      }

      for (WDLModInfo wdlModInfo2 : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(GuiWdlApiHelper.class))) {
         List list = ((GuiWdlApiHelper)wdlModInfo2.guiWdlApi).getList();
         if (list == null) {
            logger.warn(wdlModInfo2.toString() + " returned null for getModEntities()!");
         } else if (list.contains(str)) {
            return ((GuiWdlApiHelper)wdlModInfo2.guiWdlApi).resolveIndex(str);
         }
      }

      for (WDLModInfo wdlModInfo3 : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(GuiWdlApiHandler.class))) {
         Multimap multimap = ((GuiWdlApiHandler)wdlModInfo3.guiWdlApi).getMultimap();
         if (multimap == null) {
            logger.warn(wdlModInfo3.toString() + " returned null for getSpecialEntities()!");
         } else {
            for (Entry mapEntry : (java.lang.Iterable<java.util.Map.Entry>) (java.lang.Iterable<?>) (multimap.entries())) {
               if (((String)mapEntry.getValue()).equals(str)) {
                  int value = ((GuiWdlApiHandler)wdlModInfo3.guiWdlApi).resolveIndex((String)mapEntry.getValue());
                  if (value < 0) {
                     value = resolveIndex6((String)mapEntry.getKey());
                  }

                  return value;
               }
            }
         }
      }

      return resolveIndex4(wdlFailedMap.get(str));
   }

   public static final int resolveIndex2(Class<?> targetClass) {
      if (EntityMob.class.isAssignableFrom(targetClass) || EntitySlime.class.isAssignableFrom(targetClass)) {
         return 48;
      } else if (EntityCreature.class.isAssignableFrom(targetClass) || EntityAmbientCreature.class.isAssignableFrom(targetClass)) {
         return 48;
      } else {
         return !EntityItemFrame.class.isAssignableFrom(targetClass)
               && !EntityPainting.class.isAssignableFrom(targetClass)
               && !EntityItem.class.isAssignableFrom(targetClass)
               && !EntityXPOrb.class.isAssignableFrom(targetClass)
            ? 64
            : 32;
      }
   }

   public static final String transformString(String str) {
      
      
      
      
      if (str == null) {
         return null;
      }

      for (WDLModInfo wdlModInfo4 : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(GuiWdlApiHelper.class))) {
         List list2 = ((GuiWdlApiHelper)wdlModInfo4.guiWdlApi).getList();
         if (list2 == null) {
            logger.warn(wdlModInfo4.toString() + " returned null for getModEntities()!");
         } else if (list2.contains(str)) {
            return ((GuiWdlApiHelper)wdlModInfo4.guiWdlApi).transformString2(str);
         }
      }

      for (WDLModInfo wdlModInfo5 : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(GuiWdlApiHandler.class))) {
         Multimap multimap2 = ((GuiWdlApiHandler)wdlModInfo5.guiWdlApi).getMultimap();
         if (multimap2 == null) {
            logger.warn(wdlModInfo5.toString() + " returned null for getSpecialEntities()!");
         } else if (multimap2.containsValue(str)) {
            return ((GuiWdlApiHandler)wdlModInfo5.guiWdlApi).transformString2(str);
         }
      }

      if (wdlFailedMap.containsKey(str)) {
         Class targetClass = wdlFailedMap.get(str);
         if (IMob.class.isAssignableFrom(targetClass)) {
            return "Hostile";
         } else {
            return IAnimals.class.isAssignableFrom(targetClass) ? "Passive" : "Other";
         }
      } else {
         return null;
      }
   }

   public static final Set getSet() {
      
      
      
      HashSet set = new HashSet();

      for (Entry mapEntry : wdlFailedMap.entrySet()) {
         if (!Modifier.isAbstract(((Class)mapEntry.getValue()).getModifiers())) {
            set.add((String)mapEntry.getKey());
         }
      }

      for (WDLModInfo wdlModInfo6 : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(GuiWdlApiHandler.class))) {
         set.addAll(((GuiWdlApiHandler)wdlModInfo6.guiWdlApi).getMultimap().values());
      }

      return set;
   }

   public static final int resolveIndex3(String str) {
      
      
      
      return resolveIndex9(getString(), str);
   }

   public static final String getString() {
      
      return WDLManager.properties.getProperty("Entity.TrackDistanceMode", "server");
   }

   public static final int resolveIndex4(Class<?> targetClass) {
      if (targetClass == null) {
         return -1;
      } else if (EntityFishHook.class.isAssignableFrom(targetClass)
         || EntityArrow.class.isAssignableFrom(targetClass)
         || EntitySmallFireball.class.isAssignableFrom(targetClass)
         || EntityFireball.class.isAssignableFrom(targetClass)
         || EntitySnowball.class.isAssignableFrom(targetClass)
         || EntityEnderPearl.class.isAssignableFrom(targetClass)
         || EntityEnderEye.class.isAssignableFrom(targetClass)
         || EntityEgg.class.isAssignableFrom(targetClass)
         || EntityPotion.class.isAssignableFrom(targetClass)
         || EntityExpBottle.class.isAssignableFrom(targetClass)
         || EntityFireworkRocket.class.isAssignableFrom(targetClass)
         || EntityItem.class.isAssignableFrom(targetClass)
         || EntitySquid.class.isAssignableFrom(targetClass)) {
         return 64;
      } else if (EntityMinecart.class.isAssignableFrom(targetClass)
         || EntityBoat.class.isAssignableFrom(targetClass)
         || EntityWither.class.isAssignableFrom(targetClass)
         || EntityBat.class.isAssignableFrom(targetClass)
         || IAnimals.class.isAssignableFrom(targetClass)) {
         return 80;
      } else if (EntityDragon.class.isAssignableFrom(targetClass)
         || EntityTNTPrimed.class.isAssignableFrom(targetClass)
         || EntityFallingBlock.class.isAssignableFrom(targetClass)
         || EntityHanging.class.isAssignableFrom(targetClass)
         || EntityArmorStand.class.isAssignableFrom(targetClass)
         || EntityXPOrb.class.isAssignableFrom(targetClass)) {
         return 160;
      } else {
         return EntityEnderCrystal.class.isAssignableFrom(targetClass) ? 256 : -1;
      }
   }

   public static final boolean canAcceptString(String str) {
      
      
      boolean enabled = WDLManager.properties.getProperty("EntityGroup." + transformString(str) + ".Enabled", "true").equals("true");
      boolean enabled2 = WDLManager.properties.getProperty("Entity." + str + ".Enabled", "true").equals("true");
      return enabled && enabled2;
   }

   public static final int resolveIndex5(String str) {
      return resolveIndex5(lookupMap.get(str));
   }

   public static final int resolveIndex6(String str) {
      
      
      
      if (WDLManager.isActive2()) {
         Class targetClass = wdlFailedMap.get(str);
         return targetClass != null ? resolveIndex2(targetClass) : resolveIndex(str);
      } else {
         return resolveIndex(str);
      }
   }

   static {
      
      logger = LogManager.getLogger();

      try {
         Map<String, Class<?>> map = null;
         Map<Class<?>, String> map2 = null;

         for (java.lang.reflect.Field field : EntityList.class.getDeclaredFields()) {
            if (field.getType().equals(Map.class)) {
               field.setAccessible(true);
               Map<?, ?> map3 = (Map<?, ?>)field.get(null);
               Entry<?, ?> mapEntry = (Entry<?, ?>)map3.entrySet().toArray()[0];
               if (mapEntry.getKey() instanceof String && mapEntry.getValue() instanceof Class) {
                  map = (Map<String, Class<?>>)map3;
               }
               if (mapEntry.getKey() instanceof Class && mapEntry.getValue() instanceof String) {
                  map2 = (Map<Class<?>, String>)map3;
               }
            }
         }

         if (map == null) {
            throw new Exception("WDL: Failed to find stringToClassMapping!");
         }
         if (map2 == null) {
            throw new Exception("WDL: Failed to find classToStringMapping!");
         }

         wdlFailedMap = map;
         lookupMap = map2;
      } catch (Exception ex) {
         net.minecraft.client.Minecraft.getMinecraft()
            .crashed(new net.minecraft.crash.CrashReport("World Downloader Mod: failed to set up entity ranges!", ex));
         throw new Error("World Downloader Mod: failed to set up entity ranges!", ex);
      }
   }

   public static final int resolveIndex7(String str, Entity entity3) {
      
      
      
      
      if ("default".equals(str)) {
         return resolveIndex8(entity3);
      }

      if ("server".equals(str)) {
         int value = WdlPermissionsUtil.resolveIndex(resolveString(entity3));
         if (value < 0) {
            int value2 = resolveIndex8(entity3);
            return value2 < 0 ? WdlPermissionsUtil.resolveIndex(EntityList.getEntityString(entity3)) : value2;
         } else {
            return value;
         }
      } else if ("user".equals(str)) {
         String property = WDLManager.properties.getProperty("Entity." + resolveString(entity3) + ".TrackDistance", "-1");
         int value3 = Integer.valueOf(property);
         return value3 == -1 ? resolveIndex7("server", entity3) : value3;
      } else {
         throw new IllegalArgumentException("Mode is not a valid mode: " + str);
      }
   }

   public static final int resolveIndex8(Entity entity4) {
      
      
      
      
      return WDLManager.isActive2() ? resolveIndex2(entity4.getClass()) : resolveIndex(resolveString(entity4));
   }

   public static final int resolveIndex9(String str, String str2) {
      
      
      
      
      
      
      if ("default".equals(str)) {
         int value = resolveIndex6(str2);
         if (value < 0) {
            for (WDLModInfo wdlModInfo7 : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(GuiWdlApiHandler.class))) {
               Multimap multimap3 = ((GuiWdlApiHandler)wdlModInfo7.guiWdlApi).getMultimap();

               for (Entry mapEntry : (java.lang.Iterable<java.util.Map.Entry>) (java.lang.Iterable<?>) (multimap3.entries())) {
                  if (str2.equals(mapEntry.getValue())) {
                     return resolveIndex9(str, (String)mapEntry.getKey());
                  }
               }
            }
         }

         return value;
      } else if (!"server".equals(str)) {
         if ("user".equals(str)) {
            String property = WDLManager.properties.getProperty("Entity." + str2 + ".TrackDistance", "-1");
            int value2 = Integer.valueOf(property);
            return value2 == -1 ? resolveIndex9("server", str2) : value2;
         } else {
            throw new IllegalArgumentException("Mode is not a valid mode: " + str);
         }
      } else {
         int value3 = WdlPermissionsUtil.resolveIndex(str2);
         if (value3 < 0) {
            int value4 = resolveIndex6(str2);
            if (value4 >= 0) {
               return value4;
            }

            for (WDLModInfo wdlModInfo8 : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(GuiWdlApiHandler.class))) {
               Multimap multimap4 = ((GuiWdlApiHandler)wdlModInfo8.guiWdlApi).getMultimap();

               for (Entry mapEntry2 : (java.lang.Iterable<java.util.Map.Entry>) (java.lang.Iterable<?>) (multimap4.entries())) {
                  if (str2.equals(mapEntry2.getValue())) {
                     return resolveIndex9(str, (String)mapEntry2.getKey());
                  }
               }
            }
         }

         return value3;
      }
   }

   public static final int resolveIndex10(Entity entity5) {
      
      
      
      return resolveIndex7(getString(), entity5);
   }

   public static final boolean canAcceptEntity(Entity entity6) {
      
      
      
      return canAcceptString(resolveString(entity6));
   }

   public static final Multimap getMultimap() {
      
      
      
      HashMultimap hashMultimap = HashMultimap.create();

      for (String str : (java.lang.Iterable<java.lang.String>) (java.lang.Iterable<?>) (getSet())) {
         hashMultimap.put(transformString(str), str);
      }

      return hashMultimap;
   }
}
