package intent.zeroday.ui.component;
import intent.zeroday.util.ResourceHelper;
import intent.zeroday.util.ThreadDownloadImageHelper;
import intent.zeroday.util.TimerUtil;


import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.screen.GuiCustomWidget;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.imageio.metadata.IIOMetadataNode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.main.Main;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import org.newdawn.slick.opengl.Texture;
import org.newdawn.slick.opengl.TextureLoader;

public final class GuiCustomFinishedHelper {
   public transient int offsetPx;
   public transient boolean hasByteValArray;
   public transient String labelText;
   public transient int offsetPx2;
   public transient byte[] byteValArray;
   public transient int offsetPx3;
   public transient ResourceLocation resourceLocation;
   public transient int offsetPx4;
   public transient Texture texture;
   public transient int[] intValueArray;
   public transient byte[] byteValArray2;
   public transient AnimationTimer animationTimer;
   public static volatile int offsetPx5 = 0;
   public transient int offsetPx6;
   public transient int width;
   public transient int offsetPx7;
   public transient int height;
   public transient int offsetPx8;
   public transient boolean expanded;
   public transient AnimationTimer animationTimer2 = new AnimationTimer();
   public transient int[] intValueArray2;
   public transient int offsetPx9;
   public transient TimerUtil timerUtil;

   public void handleAngle(float amountF, float amountF2, float amountF3, float amountF4) {
      
      
      GuiCustomTextureUtil.handleAngle(amountF, amountF2, amountF3, amountF4, this.getTexture());
   }

   private void syncStorage() {
      if (Main.AMwtKG) {
         System.out.println("Finished loading " + this.labelText);
      }

      GuiCustomWidget.updateString(this.labelText);
   }

   public void updateByteArray(byte[] byteValArr) {
      
      
      this.syncStorage2();
   }

   public static final IIOMetadataNode transformIOMetadataNode(IIOMetadataNode iioMetadataNode, String str) {
      int length = iioMetadataNode.getLength();

      for (int idx = 0; idx < length; idx++) {
         if (iioMetadataNode.item(idx).getNodeName().compareToIgnoreCase(str) == 0) {
            return (IIOMetadataNode)iioMetadataNode.item(idx);
         }
      }

      IIOMetadataNode iioMetadataNode2 = new IIOMetadataNode(str);
      iioMetadataNode.appendChild(iioMetadataNode2);
      return iioMetadataNode2;
   }

   public int getIndex() {
      return this.hasByteValArray ? this.offsetPx8 : this.height;
   }

   public Texture getTexture() {
      
      
      if (this.texture == null && !this.expanded && this.byteValArray2 != null) {
         try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.byteValArray2);
            this.texture = TextureLoader.getTexture("JPG", byteArrayInputStream);
            this.syncStorage2();
            new Throwable().printStackTrace();
         } catch (Exception ex) {
            if (this.byteValArray != null) {
               this.hasByteValArray = false;
               ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(this.byteValArray);

               try {
                  this.texture = TextureLoader.getTexture("JPG", byteArrayInputStream2);
                  this.syncStorage2();
               } catch (IOException ioException) {
                  this.expanded = true;
               }
            }
         }
      }

      return this.texture;
   }

   public GuiCustomFinishedHelper() {
      this.animationTimer = new AnimationTimer();
      this.intValueArray = new int[0];
      this.intValueArray2 = new int[0];
   }

   public int getIndex2() {
      return this.hasByteValArray ? this.offsetPx3 : this.width;
   }

   public void syncStorage2() {
      
      
      
      
      ResourceLocation resourceLocation2 = new ResourceLocation("image/" + offsetPx5++);
      TextureManager textureManager = Minecraft.getMinecraft().getTextureManager();
         ITextureObject iTextureObject = textureManager.getTexture(resourceLocation2);
         ITextureObject iTextureObject2 = iTextureObject;
         if (iTextureObject2 != null) {
            ITextureObject iTextureObject3 = iTextureObject;
            if (iTextureObject3 instanceof ThreadDownloadImageHelper) {
               ThreadDownloadImageHelper threadDownloadImageHelpe = (ThreadDownloadImageHelper)iTextureObject;
               Boolean booleanVal = threadDownloadImageHelpe.bufferedImage2;
               if (booleanVal != null) {
                  boolean bufferedImage2 = threadDownloadImageHelpe.bufferedImage2;
                  if (bufferedImage2) {
                     if (Main.AMwtKG) {
                        System.out.println("Alt Got Resource " + this.labelText);
                     }

                     this.resourceLocation = resourceLocation2;
                     this.width = threadDownloadImageHelpe.bufferedImage.getWidth();
                     this.height = threadDownloadImageHelpe.bufferedImage.getHeight();
                  }

                  return;
               }
            }
         }

         ResourceHelper resourceHelper = new ResourceHelper(this, resourceLocation2);
         ThreadDownloadImageHelper threadDownloadImageHelpe2 = new ThreadDownloadImageHelper(this, this::syncStorage, null, this.labelText, null, resourceHelper);
         threadDownloadImageHelpe2.active = true;
         textureManager.loadTexture(resourceLocation2, threadDownloadImageHelpe2);
   }
}
