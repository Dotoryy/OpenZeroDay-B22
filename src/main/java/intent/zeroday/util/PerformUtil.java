package intent.zeroday.util;
import intent.zeroday.wdl.handler.WDLManagerWorldDownloader;


import com.mojang.authlib.GameProfile;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class PerformUtil {
   private static Map<EntityPlayer, Integer> lookupMap;
   private static int count;
   
   private static Map<UUID, ResourceLocation> lookupMap2;
   
   private static int count2;
   
   private static Logger logger;
   private static Set<EntityPlayer> visitedSet;
   private static int logger2;

   

   private static final void handleNetworkPlayerInfo(NetworkPlayerInfo networkPlayerInfo, ResourceLocation resourceLocation) throws Exception {
      boolean enabled = false;
      Field field = null;
      Field[] fieldArr;
      int length = (fieldArr = networkPlayerInfo.getClass().getDeclaredFields()).length;

      for (int idx = 0; idx < length; idx++) {
         Field field2 = fieldArr[idx];
         if (field2.getType().equals(ResourceLocation.class)) {
            if (enabled) {
               field = field2;
            } else {
               enabled = true;
            }
         }
      }

      if (field != null) {
         field.setAccessible(true);
         field.set(networkPlayerInfo, resourceLocation);
      }
   }

   private static final void updateAbstractClientPlayer(AbstractClientPlayer player2) {
      
      
      

      try {
         NetworkPlayerInfo networkPlayerInfo2 = (NetworkPlayerInfo)WDLManagerWorldDownloader.transformObject2(player2, AbstractClientPlayer.class, NetworkPlayerInfo.class);
         if (networkPlayerInfo2 == null) {
            updateEntityPlayer((EntityPlayer)player2);
            return;
         }

         GameProfile gameProfile = networkPlayerInfo2.getGameProfile();

         try {
            if (lookupMap2.containsKey(gameProfile.getId())) {
               handleNetworkPlayerInfo(networkPlayerInfo2, lookupMap2.get(gameProfile.getId()));
            }
         } catch (Exception ex) {
            throw ex;
         }

         visitedSet.add(player2);
      } catch (Exception ex2) {
         logger.warn("[WDL] Failed to perform cape set up for " + player2, ex2);
         updateEntityPlayer((EntityPlayer)player2);
      }
   }

   private static final void updateEntityPlayer(EntityPlayer player3) {
      
      
      if (lookupMap.containsKey(player3)) {
         int value = lookupMap.get(player3) + 1;
         lookupMap.put(player3, value);
         if (value > 40) {
            visitedSet.add(player3);
            lookupMap.remove(player3);
            logger.warn("[WDL] Failed to set up cape for " + player3 + " too many times (" + value + "); skipping them");
         }
      } else {
         lookupMap.put(player3, 1);
      }
   }

   public static final void updateList(List list) {
      
      
      if (logger2 <= 40) {
         try {
            visitedSet.retainAll(list);

            for (EntityPlayer player4 : (java.lang.Iterable<net.minecraft.entity.player.EntityPlayer>) (java.lang.Iterable<?>) (list)) {
               try {
                  if (visitedSet.contains(player4)) {
                     continue;
                  }
               } catch (Exception ex3) {
                  throw ex3;
               }

               try {
                  if (player4 instanceof AbstractClientPlayer) {
                     updateAbstractClientPlayer((AbstractClientPlayer)player4);
                  }
               } catch (Exception ex4) {
                  throw ex4;
               }
            }
         } catch (Exception ex5) {
            logger.warn("[WDL] Failed to tick cape setup", ex5);
            logger2++;
            if (logger2 > 40) {
               logger.warn("[WDL] Disabling cape system (too many failures)");
            }
         }
      }
   }

   static {
      logger = LogManager.getLogger();
      lookupMap2 = new HashMap<>();
      visitedSet = new HashSet<>();
      lookupMap = new HashMap<>();
      logger2 = 0;
      lookupMap2.put(
                        UUID.fromString("6c8976e3-99a9-4d8b-a98e-d4c0c09b305b"), new ResourceLocation("wdl", "textures/cape_dev.png")
                     );
      lookupMap2.put(
                        UUID.fromString("f6c068f1-0738-4b41-bdb2-69d81d2b0f1c"), new ResourceLocation("wdl", "textures/cape_dev.png")
                     );
   }



}
