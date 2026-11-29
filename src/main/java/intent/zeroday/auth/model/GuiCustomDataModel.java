package intent.zeroday.auth.model;
import intent.zeroday.ui.component.GuiCustomAnimationHelper;
import intent.zeroday.ui.component.GuiCustomAnimationTimer;
import intent.zeroday.ui.component.GuiCustomDataHandler;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class GuiCustomDataModel extends GuiCustomAnimationHelper {
   @SerializedName("id")
   @Expose
   private String id;
   @SerializedName("name")
   @Expose
   private String name;
   @SerializedName("content")
   @Expose
   private CopyOnWriteArrayList<GuiCustomDataHandler> content = new CopyOnWriteArrayList<>();
   @Expose
   @SerializedName("size")
   private int size;
   private transient CopyOnWriteArrayList<GuiCustomAnimationTimer> copyOnWriteArrayList = new CopyOnWriteArrayList<>();

   public void setSize(int size) {
      this.size = size;
   }

   public void setContent(CopyOnWriteArrayList<GuiCustomDataHandler> copyOnWriteArrayList) {
      this.content = copyOnWriteArrayList;
   }

   public void setName(String name) {
      this.name = name;
   }

   @Override
   public List<GuiCustomAnimationTimer> getCopyOnWriteArrayList() {
      return this.copyOnWriteArrayList;
   }

   @Override
   public String getName() {
      return this.name;
   }

   public void setId(String id) {
      this.id = id;
   }

   public void setCopyOnWriteArrayList(CopyOnWriteArrayList<GuiCustomAnimationTimer> copyOnWriteArrayList2) {
      this.copyOnWriteArrayList = copyOnWriteArrayList2;
   }

   @Override
   public String getString() {
      return "images/feed?page=%s&seed=%s&group=%s&key=%s";
   }

   public CopyOnWriteArrayList<GuiCustomDataHandler> getContent() {
      return this.content;
   }

   @Override
   public String getId() {
      return this.id;
   }

   public String getString2() {
      
      return String.format("%,d", this.size);
   }
}
