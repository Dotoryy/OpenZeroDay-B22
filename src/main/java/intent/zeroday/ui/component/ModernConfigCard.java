package intent.zeroday.ui.component;
import intent.zeroday.util.ConfigManagerDataUtil;


import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import intent.zeroday.command.impl.ConfigCommand;
import intent.zeroday.setting.Setting;
import intent.zeroday.setting.impl.ActionSetting;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.ui.anim.AnimationTimer;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.io.FileUtils;

public final class ModernConfigCard {
   public transient ArrayList<Setting> entries;
   public transient long lastTimeMs;
   public transient long lastTimeMs2;
   public transient boolean expanded;
   public transient BooleanSetting booleanSetting;
   public transient BooleanSetting booleanSetting2;
   public transient File dataFile;
   public transient AnimationTimer animationTimer;
   public transient long lastTimeMs3;
   public transient AnimationTimer animationTimer2;
   public transient BooleanSetting booleanSetting3;
   public transient String timestampMs;
   public transient String labelText;
   public transient String name;
   public transient boolean expanded2;
   public transient String labelText2;
   public transient boolean expanded3;
   public transient long lastTimeMs4;

   public ModernConfigCard(File file2, boolean enabled, boolean enabled2, boolean enabled3) {
      
      
      this.animationTimer = new AnimationTimer();
      this.animationTimer2 = new AnimationTimer();
      this.entries = new ArrayList<>();
      this.writeFile(file2, enabled, enabled2, enabled3);
   }

   private void updateState() {
      
      this.updateState2();
   }

   public void updateState2() {
      
      
      ConfigCommand.writeString3(this.name);
      ZoneId zoneId = ZoneId.systemDefault();
      DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy").withZone(zoneId);
      this.timestampMs = "Modified on " + dateTimeFormatter.format(Instant.ofEpochMilli(System.currentTimeMillis()));
   }

   public void syncStorage() {
      try {
         Files.deleteIfExists(this.dataFile.toPath());
         this.expanded2 = true;
      } catch (IOException ioException) {
         ioException.printStackTrace();
      }
   }

   public void writeFile(File file3, boolean enabled, boolean enabled2, boolean enabled3) {
      
      this.dataFile = file3;

      try {
         this.name = file3.getName().split("\\.")[0];
      } catch (Exception ex) {
         this.name = file3.getName();
      }

      ZoneId zoneId2 = ZoneId.systemDefault();
      
      
      DateTimeFormatter dateTimeFormatter2 = DateTimeFormatter.ofPattern("MMMM d, yyyy").withZone(zoneId2);
      this.timestampMs = "Modified on " + dateTimeFormatter2.format(Instant.ofEpochMilli(file3.lastModified()));
      this.entries.add(this.booleanSetting = new BooleanSetting("Toggles", enabled, null));
      this.entries.add(this.booleanSetting3 = new BooleanSetting("Binds", enabled2, null));
      this.entries.add(this.booleanSetting2 = new BooleanSetting("Settings", enabled3, null));
      this.entries.add(new ActionSetting("Save", this::updateState, null));
   }

   public List<Setting> getEntries() {
      return this.entries;
   }

   public String getName() {
      return this.name;
   }

   public ModernConfigCard(File file4) {
      
      
      
      
      this.animationTimer = new AnimationTimer();
      this.animationTimer2 = new AnimationTimer();
      this.entries = new ArrayList<>();
      ConfigManagerDataUtil configManagerDataUtil = null;

      try {
         configManagerDataUtil = (ConfigManagerDataUtil)new Gson().fromJson(FileUtils.readFileToString(file4), ConfigManagerDataUtil.class);
      } catch (JsonSyntaxException | IOException ex2) {
         ex2.printStackTrace();
         this.expanded = true;
      }

      if (configManagerDataUtil != null) {
         this.writeFile(file4, configManagerDataUtil.toggles, configManagerDataUtil.binds, configManagerDataUtil.settings);
         return;
      }

      this.writeFile(file4, true, true, true);
   }

   public boolean isActive() {
      
      String nameText = ConfigCommand.nameText;
      String nameText2;
      if (nameText == null) {
            return false;
         }

         nameText2 = ConfigCommand.nameText;

      boolean enabled = nameText2.equals(this.name);
      return (enabled);
   }

   public void updateState3() {
      
      
      ConfigCommand.writeString2(this.name, this.booleanSetting.active, this.booleanSetting3.active, this.booleanSetting2.active);
   }
}
