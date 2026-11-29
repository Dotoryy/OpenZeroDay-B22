package intent.zeroday.auth.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class XuiDataModel {
   @SerializedName("xui")
   @Expose
   private UhsDataModel[] xui;

   private XuiDataModel() {
   }

   public static final UhsDataModel[] resolveUhsDataModelArray(XuiDataModel xuiDataModel) {
      return xuiDataModel.xui;
   }
}
