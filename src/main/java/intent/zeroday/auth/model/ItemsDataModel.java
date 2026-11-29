package intent.zeroday.auth.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class ItemsDataModel {
   @Expose
   @SerializedName("items")
   private NameDataModel[] items;

   private ItemsDataModel() {
   }

   private boolean isActive() {
      
      
      boolean enabled = false;
      boolean enabled2 = false;
      NameDataModel[] nameDataModelArr = this.items;
      int length = this.items.length;

      for (int idx = 0; idx < length; idx++) {
         NameDataModel nameDataModel = nameDataModelArr[idx];
         if (NameDataModel.resolveString(nameDataModel).equals("product_minecraft")) {
            enabled = true;
         } else if (NameDataModel.resolveString(nameDataModel).equals("game_minecraft")) {
            enabled2 = true;
         }
      }

      return enabled && enabled2;
   }

   public static final boolean canAcceptItemsDataModel(ItemsDataModel itemsDataModel) {
      
      
      return itemsDataModel.isActive();
   }
}
