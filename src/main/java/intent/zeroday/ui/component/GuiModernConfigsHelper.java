package intent.zeroday.ui.component;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.ui.anim.AnimationTimer;
import java.awt.image.BufferedImage;
import java.util.Map;
import javax.imageio.ImageIO;

public final class GuiModernConfigsHelper {
   public transient float renderPos;
   public transient String clickguicategorysText;
   public transient boolean expanded;
   public transient float height;
   public transient AnimationTimer animationTimer;
   public transient GuiSlideAnimationTimer guiSlideAnimationTimer;
   public transient AnimationTimer animationTimer2;
   public transient AnimationTimer animationTimer3;
   public transient boolean expanded2;
   public transient float renderPos2;
   public transient String configsText;
   public transient AnimationTimer animationTimer4;
   public transient float assetsMinecraftField;
   public transient AnimationTimer animationTimer5;
   public transient float renderPos3;
   public transient float renderPos4;
   public transient float renderPos5;

   public void resetState() {
      this.renderPos4 = 125.0F;
      this.renderPos = 175.0F;
   }

   public Map<String, ModernConfigCard> getMap() {
      return ZeroDayClient.guiModernGuiModern.lookupMap;
   }

   public String getConfigsText() {
      return this.configsText;
   }

   public GuiModernConfigsHelper() {
      
      this.animationTimer4 = new AnimationTimer();
      this.animationTimer3 = new AnimationTimer();
      this.animationTimer5 = new AnimationTimer();
      this.animationTimer2 = new AnimationTimer();
      this.animationTimer = new AnimationTimer();
      this.guiSlideAnimationTimer = new GuiSlideAnimationTimer(0.0F, 0.0F);
      this.configsText = "Configs";
      this.renderPos4 = 125.0F;
      this.renderPos = 175.0F;
      this.clickguicategorysText = String.format("clickgui/category/%s.png", this.getConfigsText().toLowerCase());

      try {
         BufferedImage bufferedImage = ImageIO.read(ZeroDayClient.class.getClassLoader().getResourceAsStream("assets/minecraft/ZeroDay/" + this.clickguicategorysText));
         this.assetsMinecraftField = bufferedImage.getWidth() / 2.0F;
         this.height = bufferedImage.getHeight() / 2.0F;
      } catch (Exception ex) {
         ex.printStackTrace();
      }
   }
}
