package intent.zeroday.ui.component;

public class ClickGuiRectComponent {
   public transient int count;
   public transient int count2;
   public transient int count3;
   public transient int count4;

   public void handleIndex(int posX, int posY, int posZ) {
   }

   public int getCount3() {
      return this.count3;
   }

   public void handleIndex2(int count2, int count) {
      this.count2 = count2;
      this.count = count;
   }

   public int getIndex() {
      return this.count4;
   }

   public void setCount3(int count3) {
      this.count3 = count3;
   }

   public void setCount4(int count4) {
      this.count4 = count4;
   }

   public void renderIndex(int value, int value2, float amountF) {
   }

   public int getCount() {
      return this.count;
   }

   public int getCount2() {
      return this.count2;
   }

   public void handleIndex3(int posX, int posY, int posZ) {
   }
}
