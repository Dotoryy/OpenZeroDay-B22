package intent.zeroday.ui.screen;


// $VF: synthetic class
public class GuiDownloads$ThreadImpl extends Thread {
   transient GuiDownloads guiDownloads2;
   public transient String retreivingOrderText;
   public transient boolean expanded;
   

   public String getRetreivingOrderText() {
      return this.retreivingOrderText;
   }

   public GuiDownloads$ThreadImpl(GuiDownloads guiDownloads) {
      super();
      
      this.guiDownloads2 = guiDownloads;
      this.retreivingOrderText = "Retreiving Order...";
   }

   

   
}
