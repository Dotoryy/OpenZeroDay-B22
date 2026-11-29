package intent.zeroday.util;
import intent.zeroday.auth.model.ConfigManagerDataModel;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public final class ConfigManagerDataUtil {
   @Expose
   @SerializedName("binds")
   public boolean binds;
   @SerializedName("modules")
   @Expose
   public List<ConfigManagerDataModel> modules;
   @SerializedName("settings")
   @Expose
   public boolean settings;
   @SerializedName("toggles")
   @Expose
   public boolean toggles = true;

   public ConfigManagerDataUtil() {
      this.binds = true;
      this.settings = true;
      this.modules = new ArrayList<>();
   }
}
