package intent.zeroday.ui.screen;

import intent.zeroday.alt.AltAccountManager;
import intent.zeroday.auth.model.GuiDownloadsDataModel;
import intent.zeroday.util.GuiDownloadsAuthAccount;
import intent.zeroday.auth.model.GuiApiAltsUtil;

// $VF: synthetic class
public final class GuiDownloads$GuiDownloads$ThreadImplImpl extends GuiDownloads$ThreadImpl {
   public transient String labelText3;
   transient GuiDownloads guiDownloads;

   public GuiDownloads$GuiDownloads$ThreadImplImpl(GuiDownloads guiDownloads2, String labelText3) {
      super(guiDownloads2);
      
      
      this.guiDownloads = guiDownloads2;
      this.labelText3 = labelText3;
   }

   @Override
   public void run() {
      
      GuiDownloadsAuthAccount guiDownloadsAuthAccount = new GuiDownloadsAuthAccount(this.labelText3);
      
      guiDownloadsAuthAccount.syncStorage();
      if (guiDownloadsAuthAccount.guiDownloadsDataUtil == null) {
         this.retreivingOrderText = "\u00a7cError! Order not found";
      } else {
         int value = 0;

         for (GuiDownloadsDataModel guiDownloadsDataModel : guiDownloadsAuthAccount.guiDownloadsDataUtil.getProduct().getItems()) {
            if (guiDownloadsDataModel.isStillValid()) {
               String[] textArr = guiDownloadsDataModel.getData().split(":");

               try {
                  AltAccountManager altAccountManager;
                  label47: {
                     try {
                        if (textArr.length == 3) {
                           altAccountManager = new AltAccountManager(textArr[0], textArr[1], textArr[2], false);
                           break label47;
                        }
                     } catch (Exception ex) {
                        throw ex;
                     }

                     altAccountManager = new AltAccountManager(textArr[0], textArr[1], false);
                  }

                  GuiApiAltsUtil.updateAltAccountManager(altAccountManager);
                  value++;
               } catch (Exception ex2) {
               }
            }
         }

         GuiApiAltsUtil.updateState();
         this.retreivingOrderText = "\u00a7aSucess! Imported " + value + " alt" + (value == 1 ? "" : "s");
      }

      try {
         Thread.sleep(1000L);
      } catch (InterruptedException interruptedException) {
         interruptedException.printStackTrace();
      }

      this.expanded = true;
   }
}
