package intent.zeroday.ui.component;
import intent.zeroday.auth.model.GuiModernDataModel;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public final class GuiModernDataHelper {
   @SerializedName("modulePanels")
   @Expose
   public List<GuiModernDataModel> modulePanels = new ArrayList<>();
   @SerializedName("otherPanels")
   @Expose
   public List<GuiModernDataModel> otherPanels = new ArrayList<>();

   public GuiModernDataHelper(List<GuiModernDataModel> list, List<GuiModernDataModel> list2) {
      this.modulePanels = list;
      this.otherPanels = list2;
   }
}
