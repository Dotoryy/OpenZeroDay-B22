package intent.zeroday.util;
import intent.zeroday.util.module.KillAuraChestESP;


import intent.zeroday.module.Category;
import java.awt.Color;
import net.minecraft.client.Minecraft;

public final class CategoryHelper {
   private transient int count;
   private transient float infinite;
   private transient int count2;
   private transient boolean active;
   private transient Color color;
   private transient int count3;
   private transient Category category;
   private transient int count4;

   public void setCategory(Category category2) {
      this.category = category2;
   }

   public void setCount(int count) {
      this.count = count;
   }

   public void updateIndex(int infinite) {
      this.infinite = infinite;
   }

   public int getCount() {
      return this.count;
   }

   public void setColor(Color color2) {
      this.color = color2;
   }

   public boolean isActive() {
      return this.active;
   }

   public void setCount4(int count4) {
      this.count4 = count4;
   }

   public Color getColor() {
      return this.color;
   }

   public CategoryHelper(Category category3, int count4, int count, int count2, int count3) {
      this.category = category3;
      this.count4 = count4;
      this.count = count;
      this.count2 = count2;
      this.count3 = count3;
      this.color = new Color(150, 150, 150, 120);
      this.infinite = 0.0F;
      this.active = true;
   }

   public int getCount4() {
      return this.count4;
   }

   public void setActive(boolean active) {
      this.active = active;
   }

   public Category getCategory() {
      return this.category;
   }

   public void handleIndex(int value, int value2) {
      float amountF;
         int value3 = (amountF = this.infinite - 49.0F) == 0.0F ? 0 : (amountF < 0.0F ? -1 : 1);
         if (value3 > 0) {
            this.active = false;
         }

         label26: {
            if (!Float.isNaN(this.infinite)) {
               boolean infinite = Float.isInfinite(this.infinite);
               if (!infinite) {
                  break label26;
               }
            }

            this.infinite = 0.0F;
         }

         float amountF2;
         int value4 = (amountF2 = this.infinite - 50.0F) == 0.0F ? 0 : (amountF2 < 0.0F ? -1 : 1);
         if (value4 < 0) {
            double infinite2 = this.infinite;
            double amountD = 50.0F - this.infinite;
            Minecraft.getMinecraft();
            this.infinite = (float)(infinite2 + amountD / (5 * Minecraft.getDebugFPS() * (0.04)));
         }

         this.color = new Color(200, 200, 200, Math.max(0, Math.min(255, (int)(120.0 - this.infinite / (0.4) + (3.0)))));
         KillAuraChestESP.renderDistance5(
            this.count4 + (value - this.count2),
            this.count + (value2 - this.count3),
            this.infinite * 2.0F,
            0,
            this.color.getRGB()
         );
   }

   public float getInfinite() {
      return this.infinite;
   }
}
