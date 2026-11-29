package intent.zeroday.module;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.component.GuiSlideAnimationTimer;
import java.awt.image.BufferedImage;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.imageio.ImageIO;

public enum Category {
   RENDER(0, "Render"),
   MOVEMENT(1, "Movement"),
   COMBAT(2, "Combat"),
   PLAYER(3, "Player"),
   ZERODAYS(4, "ZeroDays"),
   GHOST(5, "Ghost"),
   MEME(6, "Memes"),
   DEVELOP(7, "Develop");

   public transient AnimationTimer animationTimer;
   public transient float height;
   public transient AnimationTimer animationTimer2;
   transient int count;
   
   public transient float factor;
   public transient float factor2;
   public transient float assetsMinecraftField;
   
   public transient AnimationTimer animationTimer3;
   
   public transient String clickguicategorysText;
   public transient float factor3;
   public transient AnimationTimer animationTimer4;
   public transient AnimationTimer animationTimer5;
   public transient float factor4;
   public transient List<Module> timestampMs;
   public transient float factor5;
   public transient String nameText;
   public transient boolean active;
   public transient GuiSlideAnimationTimer guiSlideAnimationTimer;
   public transient boolean active2;

   public String getNameText() {
      return this.nameText;
   }

   public List<Module> getList() {
      
      if (System.currentTimeMillis() % 50L == 0L) {
         this.timestampMs = ZeroDayClient.resolveArrayList2(this);
      }

      Category category = this;
      if (this.timestampMs != null) {
            return this.timestampMs;
         }

         category = this;

      return category.timestampMs = ZeroDayClient.resolveArrayList2(this);
   }


   Category(int count, String nameText) {
      
      this.timestampMs = new CopyOnWriteArrayList<>();
      this.animationTimer5 = new AnimationTimer();
      this.animationTimer = new AnimationTimer();
      this.animationTimer4 = new AnimationTimer();
      this.animationTimer3 = new AnimationTimer();
      this.animationTimer2 = new AnimationTimer();
      this.guiSlideAnimationTimer = new GuiSlideAnimationTimer(0.0F, 0.0F);
      this.count = count;
      this.nameText = nameText;
      this.clickguicategorysText = String.format("clickgui/category/%s.png", this.getNameText().toLowerCase());

      try {
         BufferedImage bufferedImage = ImageIO.read(ZeroDayClient.class.getClassLoader().getResourceAsStream("assets/minecraft/ZeroDay/" + this.clickguicategorysText));
         this.assetsMinecraftField = bufferedImage.getWidth() / 2.0F;
         this.height = bufferedImage.getHeight() / 2.0F;
      } catch (Exception ex) {
         ex.printStackTrace();
      }

      if (count % 5 == 4) {
         Module.count10++;
      }

      this.factor3 = 50 + Module.count10 * 50;
      this.factor = 50 + count % 4 * 50;
   }

   private static final String a(byte[] byteValArr) {
      int value = 0;
      int length;
      char[] charValArr = new char[length = byteValArr.length];

      for (int idx = 0; idx < length; idx++) {
         int value2;
         if ((value2 = 255 & byteValArr[idx]) < 192) {
            charValArr[value++] = (char)value2;
         } else if (value2 < 224) {
            char charCode = (char)((char)(value2 & 31) << 6);
            byte byteData = byteValArr[++idx];
            charCode = (char)(charCode | (char)(byteData & 63));
            charValArr[value++] = charCode;
         } else if (idx < length - 2) {
            char charCode2 = (char)((char)(value2 & 15) << '\f');
            byte byteData2 = byteValArr[++idx];
            charCode2 = (char)(charCode2 | (char)(byteData2 & 63) << 6);
            byteData2 = byteValArr[++idx];
            charCode2 = (char)(charCode2 | (char)(byteData2 & 63));
            charValArr[value++] = charCode2;
         }
      }

      return new String(charValArr, 0, value);
   }

   public void updateIndex(int value) {
      label13: {
         
         int value2 = value % 5;
         byte byteData = 4;
         if (value2 != 4) {
               break label13;
            }

            value2 = Module.count10;
            byteData = 1;

         Module.count10 = value2 + byteData;
      }

      this.factor3 = 50 + Module.count10 * 50;
      this.factor = 50 + value % 4 * 50;
   }
}
