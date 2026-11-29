package intent.zeroday.auth.model;
import intent.zeroday.util.ConfigManagerDataHelper;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public final class ConfigManagerDataModel {
   @Expose
   @SerializedName("settings")
   public List<ConfigManagerDataHelper> settings = new ArrayList<>();
   @Expose
   @SerializedName("toggled")
   public boolean toggled;
   @Expose
   @SerializedName("hidden")
   public boolean hidden;
   @SerializedName("name")
   @Expose
   public String name;
   @SerializedName("keyBind")
   @Expose
   public int keyBind;
}
