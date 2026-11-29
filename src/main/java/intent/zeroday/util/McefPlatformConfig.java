package intent.zeroday.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import intent.zeroday.util.HttpUtilsExt;
import intent.zeroday.util.IAssetTaskCallback;
import intent.zeroday.util.FontRendererExt;
import intent.zeroday.util.ArrayListHelper;
import intent.zeroday.util.MCEFUtil;
import intent.zeroday.util.GuiClientCefBrowser;
import intent.zeroday.util.CouldnHelper;
import intent.zeroday.util.CouldnHelperUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.montoyo.mcef.setup.McefSetupHelper13;
import org.cef.OS;

public final class McefPlatformConfig {
   private transient ArrayListHelper arrayListHelper = new ArrayListHelper();
   private transient String asString;
   private static String property;
   private transient ArrayList<String> entries = new ArrayList<>();

   private static final File[] resolveFileArray(int value) {
      return new File[value];
   }

   private void handleJsonObject(JsonObject jsonObject, String str) {
      for (Entry mapEntry : jsonObject.entrySet()) {
         if (mapEntry.getValue() != null && ((JsonElement)mapEntry.getValue()).isJsonPrimitive()) {
            String key = (String)mapEntry.getKey();
            if (key.length() >= 2 && key.charAt(0) == '@') {
               CouldnHelperUtil couldnHelperUtil = new CouldnHelperUtil(key.substring(1), ((JsonElement)mapEntry.getValue()).getAsString(), str);
               couldnHelperUtil.updateState();
               this.arrayListHelper.add(couldnHelperUtil);
            } else {
               this.arrayListHelper.add(new CouldnHelperUtil(key, ((JsonElement)mapEntry.getValue()).getAsString(), str));
            }
         }
      }
   }

   public File[] getFileArray() {
      return this.arrayListHelper.stream().map(McefPlatformConfig::resolveFile).toArray(McefPlatformConfig::resolveFileArray);
   }

   private static final File resolveFile(CouldnHelperUtil couldnHelperUtil2) {
      return CouldnHelperUtil.resolveFile(couldnHelperUtil2.getNameText());
   }

   public String getString() {
      
      
      if (this.asString == null) {
         return null;
      }

      CouldnHelper couldnHelper = new CouldnHelper("1.11");
      CouldnHelper couldnHelper2 = new CouldnHelper(this.asString);
      return couldnHelper2.canAcceptCouldnHelper(couldnHelper) ? "New MCEF version available. Current: " + couldnHelper + ", latest: " + couldnHelper2 + '.' : null;
   }

   private JsonObject getJsonObject() {
      
      
      
      
      
      File file = new File(HttpUtilsExt.absolutePath, "mcef2.new");
      File file2 = new File(HttpUtilsExt.absolutePath, "mcef2.json");
      boolean enabled = FontRendererExt.canAcceptString("config2.json", file, null);
      if (enabled) {
         FontRendererExt.writeFile(file2);
         if (file.renameTo(file2)) {
            return this.resolveJsonObject(file2);
         }

         MCEFUtil.processString2("Couldn't rename mcef2.new to mcef2.json.");
         return this.resolveJsonObject(file);
      } else {
         MCEFUtil.processString2("Couldn't read remote config. Using local configuration file.");
         return this.resolveJsonObject(file2);
      }
   }

   public McefPlatformConfig() {
      this.asString = null;
   }

   public void updateState() {
      
      
      
      
      
      
      
      
      JsonObject jsonObject2 = this.getJsonObject();
      if (jsonObject2 == null) {
         MCEFUtil.handleString("Could NOT read either remote and local configuration files. Entering virtual mode.");
         HttpUtilsExt.hasSeparatorChar = true;
      } else {
         String str;
         if (OS.isWindows()) {
            str = "win";
         } else if (OS.isMacintosh()) {
            str = "mac";
         } else {
            if (!OS.isLinux()) {
               MCEFUtil.handleString("Your OS isn't supported by MCEF. Entering virtual mode.");
               HttpUtilsExt.hasSeparatorChar = true;
               return;
            }

            str = "linux";
         }

         String property2 = System.getProperty("sun.arch.data.model");
         if (!property2.equals("32") && !property2.equals("64")) {
            MCEFUtil.handleString("Your CPU arch isn't supported by MCEF. Entering virtual mode.");
            HttpUtilsExt.hasSeparatorChar = true;
         } else {
            property = str + property2;
            
            
            MCEFUtil.processString3("Detected platform: %s", property);
            JsonElement jsonElement = jsonObject2.get("1.11");
            if (jsonElement != null && jsonElement.isJsonObject()) {
               JsonObject jsonObject3 = jsonElement.getAsJsonObject();
               JsonElement jsonElement2 = jsonObject3.get("platforms");
               if (jsonElement2 != null && jsonElement2.isJsonObject()) {
                  JsonObject jsonObject4 = jsonElement2.getAsJsonObject();
                  JsonElement jsonElement3 = jsonObject4.get(property);
                  if (jsonElement3 != null && jsonElement3.isJsonObject()) {
                     this.arrayListHelper.clear();
                     this.handleJsonObject(jsonElement3.getAsJsonObject(), property);
                     jsonElement3 = jsonObject4.get("shared");
                     if (jsonElement3 != null && jsonElement3.isJsonObject()) {
                        this.handleJsonObject(jsonElement3.getAsJsonObject(), "shared");
                     }

                     JsonElement jsonElement4 = jsonObject3.get("extract");
                     if (jsonElement4 != null && jsonElement4.isJsonArray()) {
                        for (JsonElement jsonElement5 : jsonElement4.getAsJsonArray()) {
                           if (jsonElement5 != null && jsonElement5.isJsonPrimitive()) {
                              this.entries.add(jsonElement5.getAsString());
                           }
                        }
                     }

                     JsonElement jsonElement6 = jsonObject2.get("latestVersions");
                     if (jsonElement6 != null && jsonElement6.isJsonObject()) {
                        JsonElement jsonElement7 = jsonElement6.getAsJsonObject().get(Minecraft.getMinecraft().getVersion());
                        if (jsonElement7 != null && jsonElement7.isJsonPrimitive()) {
                           this.asString = jsonElement7.getAsString();
                        }
                     }
                  } else {
                     MCEFUtil.handleString("Your platform isn't supported by MCEF yet. Entering virtual mode.");
                     HttpUtilsExt.hasSeparatorChar = true;
                  }
               } else {
                  MCEFUtil.handleString("Config file is missing \"platforms\" object. Entering virtual mode.");
                  HttpUtilsExt.hasSeparatorChar = true;
               }
            } else {
               MCEFUtil.handleString("Config file does NOT contain the latest MCEF version (wtf??). Entering virtual mode.");
               HttpUtilsExt.hasSeparatorChar = true;
            }
         }
      }
   }

   private JsonObject resolveJsonObject(File file3) {
      
      

      try {
         return new JsonParser().parse(new FileReader(file3)).getAsJsonObject();
      } catch (JsonIOException jsonIOException) {
         
         
         MCEFUtil.handleString("IOException while reading remote config.");
         jsonIOException.printStackTrace();
         return null;
      } catch (FileNotFoundException fileNotFoundException) {
         
         
         MCEFUtil.handleString("Couldn't find remote config.");
         fileNotFoundException.printStackTrace();
         return null;
      } catch (Exception ex) {
         
         
         MCEFUtil.handleString("Syntax error in remote config.");
         ex.printStackTrace();
         return null;
      }
   }

   public boolean canAcceptFile(File file4, boolean enabled) {
      
      
      
      
      
      
      if (this.arrayListHelper.isEmpty()) {
         return true;
      }

      McefSetupHelper13 mcefSetupHelper13 = new McefSetupHelper13(file4);
      if (!mcefSetupHelper13.gMZV3AYRhqbS()) {
         MCEFUtil.processString2("Could not load file listing; trying to overwrite...");
      }

      if (!enabled) {
         for (CouldnHelperUtil couldnHelperUtil3 : this.arrayListHelper) {
            mcefSetupHelper13.gMZV3AYRhqbS(couldnHelperUtil3.getNameText());
         }
      }

      boolean enabled2 = true;

      for (String str : this.entries) {
         File file5 = CouldnHelperUtil.resolveFile(str);
         if (file5.exists() && !mcefSetupHelper13.gMZV3AYRhqbSBWJxcl1LZ(file5.getAbsolutePath())) {
            enabled2 = false;
         }
      }

      return mcefSetupHelper13.gMZV3AYRhqbSBWJxcl1LZ() && enabled2;
   }

   public boolean canAcceptAssetTaskCallback(IAssetTaskCallback assetTaskCallback) {
      
      
      
      
      
      
      
      if (GuiClientCefBrowser.activeState3) {
         MCEFUtil.processString2("NOT downloading resources as specified in the configuration file");
         return true;
      }

      MCEFUtil.processString3("Checking for missing resources...");
      this.arrayListHelper.updateState();
      if (this.arrayListHelper.size() > 0) {
         MCEFUtil.processString3("Found %d missing resources. Downloading...", this.arrayListHelper.size());
         Minecraft.getMinecraft();
         Minecraft.processTextureManager(Minecraft.getMinecraft().renderEngine, 3);

         for (CouldnHelperUtil couldnHelperUtil4 : this.arrayListHelper) {
            if (!couldnHelperUtil4.canAcceptAssetTaskCallback(assetTaskCallback)) {
               return false;
            }
         }

         for (String str : this.entries) {
            CouldnHelperUtil couldnHelperUtil5 = this.arrayListHelper.resolveCouldnHelperUtil(str);
            if (couldnHelperUtil5 != null && !couldnHelperUtil5.canAcceptAssetTaskCallback2(assetTaskCallback)) {
               MCEFUtil.processString2("Couldn't extract %s. MCEF may not work because of this.", str);
            }
         }

         MCEFUtil.processString3("Done; all resources were downloaded.");
      } else {
         MCEFUtil.processString3("None are missing. Good.");
      }

      return true;
   }
}
