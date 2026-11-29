package intent.zeroday.wdl.handler;
import intent.zeroday.util.EntityHelper;
import intent.zeroday.util.EntityListExt;


import com.google.common.collect.ImmutableMap;
import intent.zeroday.wdl.WDLManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import intent.zeroday.wdl.WDLModInfo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class WDLManagerClazzUtil {
   private static Map<String, WDLModInfo<?>> lookupMap;
   
   
   private static Logger logger;
   

   public static final String transformString(String str) {
      
      
      return !lookupMap.containsKey(str) ? null : lookupMap.get(str).getString();
   }

   public static final List resolveList(Class targetClass) {
      
      
      
      if (targetClass == null) {
         throw new IllegalArgumentException("clazz must not be null!");
      }

      ArrayList list = new ArrayList();

      for (WDLModInfo wdlModInfo : lookupMap.values()) {
         if (wdlModInfo.isActive() && targetClass.isAssignableFrom(wdlModInfo.guiWdlApi.getClass())) {
            WDLModInfo wdlModInfo2 = wdlModInfo;
            list.add(wdlModInfo2);
         }
      }

      return list;
   }

   

   private static final void updateState() {
      StackTraceElement[] stackTraceElementArr = Thread.currentThread().getStackTrace();
      StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
      int length = stackTraceElementArr.length;

      for (int idx = 0; idx < length; idx++) {
         StackTraceElement stackTraceElement = stackTraceElementArr2[idx];
         logger.warn(stackTraceElement.toString());
      }
   }

   

   static {
      logger = LogManager.getLogger();
      lookupMap = new HashMap<>();
      logger.info("Loading default WDL extensions");
      handleString("Hologram", "1.0", new EntityListExt());
      handleString("EntityRealigner", "1.0", new EntityHelper());
   }




   public static final Map<String, WDLModInfo<?>> getMap() {
      return ImmutableMap.copyOf(lookupMap);
   }

   public static final void handleBlockPos(BlockPos pos, TileEntity tileEntity) {
      
      if (!WdlPermissionsUtil.canAcceptIndex4(pos.getX() << 16, pos.getZ() << 16)) {
         logger.warn("API attempted to call saveTileEntity when saving TileEntities is not allowed!  Pos: " + pos + ", te: " + tileEntity + ".  StackTrace: ");
         updateState();
      } else {
         WDLManager.handleBlockPos(pos, tileEntity);
      }
   }

   public static final void handleString(String str, String str2, GuiWdlApi guiWdlApi2) {
      
      
      if (str == null) {
         throw new IllegalArgumentException("id must not be null!  (mod=" + guiWdlApi2 + ", version=" + str2 + ")");
      }

      if (str2 == null) {
         throw new IllegalArgumentException("version must not be null!  (mod=" + guiWdlApi2 + ", id=" + str2 + ")");
      }

      if (guiWdlApi2 == null) {
         throw new IllegalArgumentException("mod must not be null!  (id=" + str + ", version=" + str2 + ")");
      }

      WDLModInfo wdlModInfo3 = new WDLModInfo(str, str2, guiWdlApi2, null);
      if (lookupMap.containsKey(str)) {
         throw new IllegalArgumentException(
            "A mod by the name of '" + str + "' is already registered by " + lookupMap.get(str) + " (tried to register " + wdlModInfo3 + " over it)"
         );
      }

      if (!guiWdlApi2.canAcceptString("1.8.9a-beta2")) {
         String transformString = guiWdlApi2.transformString("1.8.9a-beta2");
         if (transformString != null) {
            throw new IllegalArgumentException(transformString);
         } else {
            throw new IllegalArgumentException(
               "Environment for " + wdlModInfo3 + " is incorrect!  Perhaps it is for a different" + " version of WDL?  You are running " + "1.8.9a-beta2" + "."
            );
         }
      } else {
         lookupMap.put(str, wdlModInfo3);
         if (guiWdlApi2 instanceof IWdlPluginChannelCallback) {
            Map map = ((IWdlPluginChannelCallback)guiWdlApi2).getMap();
            WdlCategoryHelperLog wdlCategoryHelperLog = new WdlCategoryHelperLog(wdlModInfo3);

            for (Entry mapEntry : (java.lang.Iterable<java.util.Map.Entry>) (java.lang.Iterable<?>) (map.entrySet())) {
               WdlEntityTypeAnd.handleString((String)mapEntry.getKey(), (WDLManagerEnumChat)mapEntry.getValue(), wdlCategoryHelperLog);
            }
         }
      }
   }

   public static final List resolveList2(Class targetClass) {
      
      if (targetClass == null) {
         throw new IllegalArgumentException("clazz must not be null!");
      }

      ArrayList list = new ArrayList();

      for (WDLModInfo wdlModInfo4 : lookupMap.values()) {
         if (targetClass.isAssignableFrom(wdlModInfo4.guiWdlApi.getClass())) {
            WDLModInfo wdlModInfo5 = wdlModInfo4;
            list.add(wdlModInfo5);
         }
      }

      return list;
   }
}
