package intent.zeroday.util;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class ConfigManagerDataHelper {
   @SerializedName("value")
   @Expose
   public Object value;
   @SerializedName("name")
   @Expose
   public String name;
}
