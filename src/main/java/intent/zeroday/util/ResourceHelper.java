package intent.zeroday.util;
import intent.zeroday.ui.component.GuiCustomFinishedHelper;


import java.awt.image.BufferedImage;
import net.minecraft.client.main.Main;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.util.ResourceLocation;

public final class ResourceHelper implements IImageBuffer {
   private transient ResourceLocation resourceLocation;
   public transient GuiCustomFinishedHelper guiCustomFinishedHelper;

   public ResourceHelper(GuiCustomFinishedHelper guiCustomFinishedHelper2, ResourceLocation resourceLocation2) {
      this.guiCustomFinishedHelper = guiCustomFinishedHelper2;
      this.resourceLocation = resourceLocation2;
      
   }

   @Override
   public void skinAvailable() {
      if (Main.AMwtKG) {
         System.out.println("Got Resource " + this.guiCustomFinishedHelper.labelText);
      }

      this.guiCustomFinishedHelper.resourceLocation = this.resourceLocation;
   }

   @Override
   public BufferedImage parseUserSkin(BufferedImage bufferedImage) {
      if (Main.AMwtKG) {
         System.out.println("Parsed " + this.guiCustomFinishedHelper.labelText);
      }

      this.guiCustomFinishedHelper.width = bufferedImage.getWidth();
      this.guiCustomFinishedHelper.height = bufferedImage.getHeight();
      return bufferedImage;
   }
}
