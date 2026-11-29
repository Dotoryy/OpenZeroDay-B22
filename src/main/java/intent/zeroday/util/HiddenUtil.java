package intent.zeroday.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.meme.SuperheroFX;
import intent.zeroday.setting.Setting;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ClampedNumberSetting;
import intent.zeroday.setting.impl.KeybindSetting;
import intent.zeroday.setting.impl.MultiBooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import java.util.ArrayList;

public final class HiddenUtil {
   public static final String resolveString(boolean enabled) {
      
      
      JsonArray jsonArray = new JsonArray();

      for (Module module2 : ZeroDayClient.modules) {
         if (module2.getCategory() != Category.RENDER && !(module2 instanceof SuperheroFX) && (module2.isActive6() || module2.isActive7())) {
            JsonObject jsonObject = new JsonObject();
            JsonArray jsonArray2 = new JsonArray();

            for (Setting setting2 : module2.settings) {
               if (!(setting2 instanceof KeybindSetting) && !setting2.nameText3.equals("Hidden") && setting2.isActive3()) {
                  JsonObject jsonObject2 = new JsonObject();
                  if (setting2 instanceof MultiBooleanSetting) {
                     MultiBooleanSetting multiBooleanSetting = (MultiBooleanSetting)setting2;
                     jsonObject2.add(setting2.nameText3, new Gson().toJsonTree(multiBooleanSetting.getKey(), ArrayList.class));
                  } else if (setting2 instanceof ClampedNumberSetting) {
                     ClampedNumberSetting clampedNumberSetting = (ClampedNumberSetting)setting2;
                     JsonObject jsonObject3 = new JsonObject();
                     jsonObject3.addProperty("min", clampedNumberSetting.coordVal3);
                     jsonObject3.addProperty("max", clampedNumberSetting.coordVal);
                     jsonObject2.add(setting2.nameText3, jsonObject3);
                  } else if (setting2 instanceof NumberSetting) {
                     NumberSetting numberSetting = (NumberSetting)setting2;
                     jsonObject2.addProperty(setting2.nameText3, numberSetting.getValue());
                  } else if (setting2 instanceof BooleanSetting) {
                     BooleanSetting booleanSetting = (BooleanSetting)setting2;
                     jsonObject2.addProperty(setting2.nameText3, booleanSetting.isActive());
                  } else {
                     jsonObject2.addProperty(setting2.nameText3, setting2.toString());
                  }

                  jsonArray2.add(jsonObject2);
               }
            }

            JsonObject jsonObject4 = new JsonObject();
            if (module2.timestampMs2 != 0L) {
               jsonObject4.addProperty("lastDisabled", module2.timestampMs2);
            }

            if (module2.lastTimeMs2 != 0L) {
               jsonObject4.addProperty("overtActions", module2.lastTimeMs2);
            }

            if (module2.lastTimeMs3 != 0L) {
               jsonObject4.addProperty("totalRunningMS", module2.lastTimeMs3);
            }

            if (!module2.isActive6()) {
               jsonObject4.addProperty("enabled", module2.isActive6());
            }

            jsonObject4.add("settings", jsonArray2);
            jsonObject.add(module2.getName(), jsonObject4);
            jsonArray.add(jsonObject);
         }
      }

      GsonBuilder gsonBuilder = new GsonBuilder();
      if (enabled) {
         gsonBuilder.setPrettyPrinting();
      }

      return gsonBuilder.create().toJson(jsonArray);
   }
}
