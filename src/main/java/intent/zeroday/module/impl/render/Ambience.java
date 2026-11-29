package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import javax.net.ssl.HttpsURLConnection;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.world.storage.WorldInfo;

public final class Ambience extends Module {
   public transient NumberSetting speedSetting;
   public transient NumberSetting brightnessSetting;
   public transient NumberSetting timeSetting;
   public static boolean activeState = false;
   public transient String clearText;
   public transient ModeSetting customSetting;
   public transient String clearText2;
   public transient ModeSetting matchSetting;

   @Override
   public void onDisable() {
      activeState = false;
      mc.theWorld.getWorldInfo().setWorldTime(mc.theWorld.getWorldInfo().getWorldTime());
   }

   private void syncStorage() {
      

      while (activeState) {
         try {
            this.syncStorage2();
         } catch (MalformedURLException malformedURLException) {
            malformedURLException.printStackTrace();
         } catch (IOException ioException) {
            ioException.printStackTrace();
         }

         try {
            Thread.sleep(1800000L);
         } catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
         }
      }
   }

   @Override
   public void renderOverlay() {
      if (this.isEnabled()) {
         Calendar calendar = Calendar.getInstance();
         int value = calendar.get(11) * 60 * 60;
         int value2 = calendar.get(12) * 60;
         int value3 = calendar.get(13);
         int value4 = ((int)(0.2777778F * (value + value2 + value3)) - 6000) % 24000;
         mc.theWorld.getWorldInfo().worldTime = this.customSetting.getMode().equals("Sunset")
            ? 14100L
            : (
               this.customSetting.getMode().equals("Dawn")
                  ? 22400L
                  : (
                     this.customSetting.getMode().equals("Match")
                        ? value4
                        : (long)(this.timeSetting.getValue() + System.currentTimeMillis() * this.speedSetting.getValue()) % 24000L
                  )
            );
      }
   }

   @Override
   public void onEnable() {
      activeState = true;
      new Thread(this::syncStorage).start();
   }

   public void syncStorage2() throws MalformedURLException, IOException {
      
      
      HttpsURLConnection httpsURLConnection = (HttpsURLConnection)new URL(
            "https://www.google.com/search?&q=get+weather+for+current+location&oq=get+weather+for+current+location"
         )
         .openConnection();
      httpsURLConnection.addRequestProperty(
         "User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/81.0.4044.138 Safari/537.36"
      );
      if (httpsURLConnection.getResponseCode() == 200) {
         BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
         String str = "";

         String readLine;
         while ((readLine = bufferedReader.readLine()) != null) {
            str = str + readLine;
         }

         if (str.contains("<span class=\"vk_gy vk_sh\" id=\"wob_dc\">")) {
            String toLowerCase = str.split("<span class=\"vk_gy vk_sh\" id=\"wob_dc\">")[1].split("</span>")[0].toLowerCase();
            String clearText = this.clearText;
            if (toLowerCase.contains("rain") && !toLowerCase.contains("thunder") && !toLowerCase.contains("lightning") && !toLowerCase.contains("storm")) {
               this.clearText = "Rainy";
            } else if (toLowerCase.contains("cloud")) {
               this.clearText = "Cloudy";
            } else if (toLowerCase.contains("clear") || toLowerCase.contains("sun")) {
               this.clearText = "Clear";
            } else if (toLowerCase.contains("thunder") && !toLowerCase.contains("rain") && !toLowerCase.contains("shower") && !toLowerCase.contains("storm")) {
               this.clearText = "Thunder";
            } else if (toLowerCase.contains("t-storm") || toLowerCase.contains("thunderstorm") || toLowerCase.contains("thunder storm")) {
               this.clearText = "T-Storm";
            }

            if (!this.clearText.equals(clearText)) {
               GuiZeroCustomUtil.handleString2("Ambience", "Weather updated", GuiZeroModeType.INFO);
            }
         }
      }
   }

   @Override
   public void updateState() {
      
      this.setDisplayName(this.name + " \u00a77" + this.customSetting.getMode());
      if (this.isEnabled()) {
         WorldClient world2 = mc.theWorld;
         WorldInfo worldInfo = world2.getWorldInfo();
         mc.gameSettings.gammaSetting = (float)(this.brightnessSetting.getValue() / (100.0));
         if (this.matchSetting.getMode().equals("Match")) {
            this.clearText2 = this.clearText;
         } else {
            this.clearText2 = this.matchSetting.getMode();
         }

         if (this.clearText2.equals("Clear")) {
            worldInfo.cleanWeatherTime = 0;
            worldInfo.rainTime = 0;
            mc.theWorld.rainingStrength = 0.0F;
            mc.theWorld.prevRainingStrength = 0.0F;
            mc.theWorld.thunderingStrength = 0.0F;
            mc.theWorld.prevThunderingStrength = 0.0F;
            worldInfo.thunderTime = 0;
            worldInfo.raining = false;
            worldInfo.thundering = false;
         } else if (this.clearText2.equals("Rainy")) {
            worldInfo.cleanWeatherTime = 0;
            worldInfo.rainTime = 800;
            mc.theWorld.rainingStrength = 1.0F;
            mc.theWorld.prevRainingStrength = 1.0F;
            mc.theWorld.thunderingStrength = 0.0F;
            mc.theWorld.prevThunderingStrength = 0.0F;
            worldInfo.thunderTime = 0;
            worldInfo.raining = true;
            worldInfo.thundering = false;
         } else if (this.clearText2.equals("Thunder")) {
            worldInfo.cleanWeatherTime = 0;
            worldInfo.rainTime = 1;
            mc.theWorld.rainingStrength = 1.0F;
            mc.theWorld.prevRainingStrength = 1.0F;
            mc.theWorld.thunderingStrength = 1.0F;
            mc.theWorld.prevThunderingStrength = 1.0F;
            if (worldInfo.thunderTime <= 0 || worldInfo.thunderTime > 2) {
               worldInfo.thunderTime = 2;
            }

            worldInfo.raining = true;
            worldInfo.thundering = true;
         } else if (this.clearText2.equals("T-Storm")) {
            worldInfo.cleanWeatherTime = 0;
            worldInfo.rainTime = 800;
            mc.theWorld.rainingStrength = 1.0F;
            mc.theWorld.prevRainingStrength = 1.0F;
            mc.theWorld.thunderingStrength = 1.0F;
            mc.theWorld.prevThunderingStrength = 1.0F;
            if (worldInfo.thunderTime <= 0 || worldInfo.thunderTime > 2) {
               worldInfo.thunderTime = 2;
            }

            worldInfo.raining = true;
            worldInfo.thundering = true;
         } else if (this.clearText2.equals("Cloudy")) {
            mc.theWorld.rainingStrength = 1.0F;
            mc.theWorld.prevRainingStrength = 1.0F;
            mc.theWorld.thunderingStrength = 0.0F;
            mc.theWorld.prevThunderingStrength = 0.0F;
            worldInfo.cleanWeatherTime = 0;
            worldInfo.rainTime = 800;
            worldInfo.thunderTime = 0;
            worldInfo.raining = true;
            worldInfo.thundering = false;
         }
      }
   }

   public Ambience() {
      super("Ambience", "Change world time to look attractive.", 0, -597760, Category.RENDER);
      
      
      
      this.customSetting = new ModeSetting("Mode", this, "Dawn", "Sunset", "Match", "Custom");
      this.matchSetting = new ModeSetting("Weather", this, "Clear", "Rainy", "T-Storm", "Thunder", "Cloudy", "Match");
      this.timeSetting = new NumberSetting("Time", 6000.0, 0.0, 24000.0, 100.0, this);
      this.speedSetting = new NumberSetting("Speed", 1.0, 0.0, 10.0, 1.0, this);
      this.brightnessSetting = new NumberSetting("Brightness", 100.0, 0.0, 100.0, 1.0, this);
      this.clearText2 = "Clear";
      this.clearText = "Clear";
      this.updateState13();
   }
}
