package intent.zeroday.ui.component;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.ui.hud.HudRenderer;
import java.util.HashMap;
import java.util.Map;

public final class HudRendererCategoryHelper {
   public transient float renderPos;
   private transient int offsetPx;
   private transient int timerUtil3;
   public transient HashMap<Integer, Module> lookupMap;
   private transient int offsetPx2;
   public transient float renderPos2;
   public transient HashMap<Integer, Module> lookupMap2;
   public transient float renderPos3;
   private transient int offsetPx3;
   private transient int offsetPx4;
   public transient HashMap<Integer, Module> lookupMap3;
   public transient float renderPos4;
   public transient float renderPos5;
   public transient float renderPos6;
   public transient HashMap<Integer, Module> lookupMap4;
   public transient Map<Integer, Boolean> lookupMap5 = new HashMap<>();
   private static int[] intValueArray;
   private transient int offsetPx5;
   public transient float timerUtil32;
   public transient HashMap<Integer, Module> lookupMap6;
   public transient float renderPos7;
   public transient HashMap<Integer, Module> lookupMap7;
   public transient float renderPos8;
   private transient int offsetPx6;
   private transient int offsetPx7;
   public transient HashMap<Integer, Module> lookupMap8;
   public transient float renderPos9;

   public float getRenderPos9() {
      return this.renderPos9;
   }

   public int getOffsetPx2() {
      return this.offsetPx2;
   }

   public void setRenderPos6(float renderPos6) {
      this.renderPos6 = renderPos6;
   }

   public int getIndex() {
      switch (this.offsetPx) {
         case 0:
            return 86;
         case 1:
            return 75;
         case 2:
            return 75;
         case 3:
            return 100;
         case 4:
            return 82;
         case 5:
            return 82;
         case 6:
            return 82;
         default:
            return 86;
      }
   }

   public static final int[] getIndexArray() {
      if (intValueArray != null) {
         return intValueArray;
      }

      int[] intValArr = new int[Category.values().length];

      try {
         intValArr[Category.COMBAT.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         intValArr[Category.DEVELOP.ordinal()] = 8;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         intValArr[Category.GHOST.ordinal()] = 6;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      try {
         intValArr[Category.MEME.ordinal()] = 7;
      } catch (NoSuchFieldError noSuchFieldError4) {
      }

      try {
         intValArr[Category.MOVEMENT.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError5) {
      }

      try {
         intValArr[Category.PLAYER.ordinal()] = 4;
      } catch (NoSuchFieldError noSuchFieldError6) {
      }

      try {
         intValArr[Category.RENDER.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError7) {
      }

      try {
         intValArr[Category.ZERODAYS.ordinal()] = 5;
      } catch (NoSuchFieldError noSuchFieldError8) {
      }

      intValueArray = intValArr;
      return intValArr;
   }

   public void setRenderPos9(float renderPos9) {
      this.renderPos9 = renderPos9;
   }

   public int getOffsetPx() {
      return this.offsetPx;
   }

   public void renderIndex(int value) {
      
      
      
      switch (value) {
         case 200:
            HudRenderer.timerUtil3.reset();
            if (this.lookupMap5.get(this.offsetPx)) {
               switch (this.offsetPx) {
                  case 0:
                     if (this.timerUtil3 != 0) {
                        this.timerUtil3--;
                        this.setRenderPos9(13.0F);
                        this.renderPos2 = 13.0F;
                        break;
                     } else {
                        this.timerUtil3 = this.lookupMap8.size() - 1;
                     }
                  case 1:
                     if (this.offsetPx6 != 0) {
                        this.offsetPx6--;
                        this.setRenderPos9(13.0F);
                        this.renderPos2 = 13.0F;
                        break;
                     } else {
                        this.offsetPx6 = this.lookupMap.size() - 1;
                     }
                  case 2:
                     if (this.offsetPx5 != 0) {
                        this.offsetPx5--;
                        this.setRenderPos9(13.0F);
                        this.renderPos2 = 13.0F;
                        break;
                     } else {
                        this.offsetPx5 = this.lookupMap4.size() - 1;
                     }
                  case 3:
                     if (this.offsetPx4 != 0) {
                        this.offsetPx4--;
                        this.setRenderPos9(13.0F);
                        this.renderPos2 = 13.0F;
                        break;
                     } else {
                        this.offsetPx4 = this.lookupMap3.size() - 1;
                     }
                  case 4:
                     if (this.offsetPx2 != 0) {
                        this.offsetPx2--;
                        this.setRenderPos9(13.0F);
                        this.renderPos2 = 13.0F;
                        break;
                     } else {
                        this.offsetPx2 = this.lookupMap6.size() - 1;
                     }
                  case 5:
                     if (this.offsetPx7 != 0) {
                        this.offsetPx7--;
                        this.setRenderPos9(13.0F);
                        this.renderPos2 = 13.0F;
                        break;
                     } else {
                        this.offsetPx7 = this.lookupMap2.size() - 1;
                     }
                  case 6:
                     if (this.offsetPx3 != 0) {
                        this.offsetPx3--;
                        this.setRenderPos9(13.0F);
                        this.renderPos2 = 13.0F;
                     } else {
                        this.offsetPx3 = this.lookupMap7.size() - 1;
                        this.setRenderPos9(13.0F);
                        this.renderPos2 = 13.0F;
                     }
               }
            } else {
               this.setRenderPos(13.0F);
               this.renderPos3 = 13.0F;
               if (this.offsetPx != 0) {
                  this.offsetPx--;
               } else {
                  this.offsetPx = 6;
               }
            }
         case 201:
         case 202:
         case 204:
         case 206:
         case 207:
         default:
            break;
         case 203:
            HudRenderer.timerUtil3.reset();
            if (this.lookupMap5.get(this.offsetPx)) {
               this.lookupMap5.put(this.offsetPx, false);
            }
            break;
         case 205:
            HudRenderer.timerUtil3.reset();
            if (this.lookupMap5.get(this.offsetPx)) {
               switch (this.offsetPx) {
                  case 0:
                     this.lookupMap8.get(this.timerUtil3).toggle();
                     return;
                  case 1:
                     this.lookupMap.get(this.offsetPx6).toggle();
                     return;
                  case 2:
                     this.lookupMap4.get(this.offsetPx5).toggle();
                     return;
                  case 3:
                     this.lookupMap3.get(this.offsetPx4).toggle();
                     return;
                  case 4:
                     this.lookupMap6.get(this.offsetPx2).toggle();
                     return;
                  case 5:
                     this.lookupMap2.get(this.offsetPx7).toggle();
                     return;
                  case 6:
                     this.lookupMap7.get(this.offsetPx3).toggle();
               }
            } else {
               this.lookupMap5.put(this.offsetPx, true);
               if (this.offsetPx == 0) {
                  this.timerUtil32 = 86.0F;
                  this.renderPos8 = 86.0F;
               } else if (this.offsetPx == 1) {
                  this.timerUtil32 = 75.0F;
                  this.renderPos8 = 75.0F;
               } else if (this.offsetPx == 2) {
                  this.timerUtil32 = 75.0F;
                  this.renderPos8 = 75.0F;
               } else if (this.offsetPx == 3) {
                  this.timerUtil32 = 100.0F;
                  this.renderPos8 = 100.0F;
               } else if (this.offsetPx == 4) {
                  this.timerUtil32 = 82.0F;
                  this.renderPos8 = 82.0F;
               } else if (this.offsetPx == 5) {
                  this.timerUtil32 = 82.0F;
                  this.renderPos8 = 82.0F;
               } else if (this.offsetPx == 6) {
                  this.timerUtil32 = 82.0F;
                  this.renderPos8 = 82.0F;
               }
            }
            break;
         case 208:
            HudRenderer.timerUtil3.reset();
            if (this.lookupMap5.get(this.offsetPx)) {
               switch (this.offsetPx) {
                  case 0:
                     if (this.timerUtil3 != this.lookupMap8.size() - 1) {
                        this.timerUtil3++;
                        this.setRenderPos6(13.0F);
                        this.renderPos7 = 13.0F;
                        break;
                     } else {
                        this.timerUtil3 = 0;
                     }
                  case 1:
                     if (this.offsetPx6 != this.lookupMap.size() - 1) {
                        this.offsetPx6++;
                        this.setRenderPos6(13.0F);
                        this.renderPos7 = 13.0F;
                        break;
                     } else {
                        this.offsetPx6 = 0;
                     }
                  case 2:
                     if (this.offsetPx5 != this.lookupMap4.size() - 1) {
                        this.offsetPx5++;
                        this.setRenderPos6(13.0F);
                        this.renderPos7 = 13.0F;
                        break;
                     } else {
                        this.offsetPx5 = 0;
                     }
                  case 3:
                     if (this.offsetPx4 != this.lookupMap3.size() - 1) {
                        this.offsetPx4++;
                        this.setRenderPos6(13.0F);
                        this.renderPos7 = 13.0F;
                        break;
                     } else {
                        this.offsetPx4 = 0;
                     }
                  case 4:
                     if (this.offsetPx2 != this.lookupMap6.size() - 1) {
                        this.offsetPx2++;
                        this.setRenderPos6(13.0F);
                        this.renderPos7 = 13.0F;
                        break;
                     } else {
                        this.offsetPx2 = 0;
                     }
                  case 5:
                     if (this.offsetPx7 != this.lookupMap2.size() - 1) {
                        this.offsetPx7++;
                        this.setRenderPos6(13.0F);
                        this.renderPos7 = 13.0F;
                        break;
                     } else {
                        this.offsetPx7 = 0;
                     }
                  case 6:
                     if (this.offsetPx3 != this.lookupMap7.size() - 1) {
                        this.offsetPx3++;
                        this.setRenderPos6(13.0F);
                        this.renderPos7 = 13.0F;
                     } else {
                        this.offsetPx3 = 0;
                        this.setRenderPos6(13.0F);
                        this.renderPos7 = 13.0F;
                     }
               }
            } else {
               this.setRenderPos4(13.0F);
               this.renderPos5 = 13.0F;
               if (this.offsetPx != 6) {
                  this.offsetPx++;
               } else {
                  this.offsetPx = 0;
               }
            }
      }
   }

   public int getOffsetPx5() {
      return this.offsetPx5;
   }

   public int getOffsetPx3() {
      return this.offsetPx3;
   }

   public float getRenderPos() {
      return this.renderPos;
   }

   public int resolveIndex(Category category) {
      switch (getIndexArray()[category.ordinal()]) {
         case 1:
            return this.timerUtil3;
         case 2:
            return this.offsetPx6;
         case 3:
            return this.offsetPx5;
         case 4:
            return this.offsetPx4;
         case 5:
            return this.offsetPx2;
         case 6:
            return this.offsetPx7;
         case 7:
            return this.offsetPx3;
         default:
            return this.timerUtil3;
      }
   }

   public int getOffsetPx4() {
      return this.offsetPx4;
   }

   public void setRenderPos(float renderPos) {
      this.renderPos = renderPos;
   }

   public float getRenderPos6() {
      return this.renderPos6;
   }

   public HudRendererCategoryHelper() {
      this.lookupMap5.put(0, false);
      this.lookupMap5.put(1, false);
      this.lookupMap5.put(2, false);
      this.lookupMap5.put(3, false);
      this.lookupMap5.put(4, false);
      this.lookupMap5.put(5, false);
      this.lookupMap5.put(6, false);
      this.offsetPx = 0;
      this.lookupMap8 = new HashMap<>();
      this.lookupMap = new HashMap<>();
      this.lookupMap4 = new HashMap<>();
      this.lookupMap3 = new HashMap<>();
      this.lookupMap6 = new HashMap<>();
      this.lookupMap2 = new HashMap<>();
      this.lookupMap7 = new HashMap<>();
      this.timerUtil3 = this.offsetPx6 = this.offsetPx5 = this.offsetPx4 = this.offsetPx2 = this.offsetPx7 = this.offsetPx3 = 0;
      int value = 0;

      for (Module module2 : ZeroDayClient.resolveArrayList(Category.RENDER)) {
         this.lookupMap8.put(value, module2);
         value++;
      }

      value = 0;

      for (Module module3 : ZeroDayClient.resolveArrayList(Category.MOVEMENT)) {
         this.lookupMap.put(value, module3);
         value++;
      }

      value = 0;

      for (Module module4 : ZeroDayClient.resolveArrayList(Category.COMBAT)) {
         this.lookupMap4.put(value, module4);
         value++;
      }

      value = 0;

      for (Module module5 : ZeroDayClient.resolveArrayList(Category.PLAYER)) {
         this.lookupMap3.put(value, module5);
         value++;
      }

      value = 0;

      for (Module module6 : ZeroDayClient.resolveArrayList(Category.ZERODAYS)) {
         this.lookupMap6.put(value, module6);
         value++;
      }

      value = 0;

      for (Module module7 : ZeroDayClient.resolveArrayList(Category.GHOST)) {
         this.lookupMap2.put(value, module7);
         value++;
      }

      value = 0;

      for (Module module8 : ZeroDayClient.resolveArrayList(Category.MEME)) {
         this.lookupMap7.put(value, module8);
         value++;
      }
   }

   public int getOffsetPx6() {
      return this.offsetPx6;
   }

   public int getTimerUtil3() {
      return this.timerUtil3;
   }

   public float getRenderPos4() {
      return this.renderPos4;
   }

   public void setRenderPos4(float renderPos4) {
      this.renderPos4 = renderPos4;
   }

   public int getOffsetPx7() {
      return this.offsetPx7;
   }
}
