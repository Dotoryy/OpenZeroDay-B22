package intent.zeroday.util;
import intent.zeroday.auth.model.AltAccountDataHelper;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public final class AddGeneratedAltsData {
   @Expose
   @SerializedName("addGenerated")
   private boolean addGenerated;
   @Expose
   @SerializedName("alts")
   private List<AltAccountDataHelper> alts = null;
   @Expose
   @SerializedName("alteningToken")
   private String alteningToken;
   @Expose
   @SerializedName("sort")
   private String sort;

   public boolean isAddGenerated() {
      return this.addGenerated;
   }

   public void setAlts(List<AltAccountDataHelper> list) {
      this.alts = list;
   }

   public String getAlteningToken() {
      return this.alteningToken;
   }

   public void setAddGenerated(boolean addGenerated) {
      this.addGenerated = addGenerated;
   }

   public void setSort(String sort) {
      this.sort = sort;
   }

   public String getSort() {
      return this.sort;
   }

   public List<AltAccountDataHelper> getAlts() {
      return this.alts;
   }

   public void setAlteningToken(String alteningToken) {
      this.alteningToken = alteningToken;
   }
}
