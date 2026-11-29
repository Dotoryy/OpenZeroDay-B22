package intent.zeroday.ui.component;

import intent.zeroday.module.Category;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import org.lwjgl.input.Mouse;

public class GuiTabCategoryHelper {
   public static int offsetPx;
   private transient int offsetPx2;
   private transient int offsetPx3;
   private transient int offsetPx4;
   private transient int dWheel;
   private transient int offsetPx5;
   private transient int offsetPx6;
   private transient boolean hasTextWidth;
   private transient int offsetPx7;
   public static Category category;
   private transient int offsetPx8;
   private transient boolean expanded;
   private transient int offsetPx9;
   private transient int offsetPx10;
   private transient boolean expanded2;
   private transient String labelText;
   private transient Category category2;
   private transient int offsetPx11;
   private transient int offsetPx12;
   private transient List<ClickGuiRectComponent> entries = new ArrayList<>();
   public transient boolean expanded3;

   public int getOffsetPx8() {
      return this.offsetPx8;
   }

   public void updateState() {
   }

   public int getOffsetPx4() {
      return this.offsetPx4;
   }

   public void handleIndex(int posX, int posY, int posZ) {
      if (posZ == 0) {
         this.expanded = false;
      }

      if (this.expanded3) {
         for (ClickGuiRectComponent clickGuiRectComponent : this.entries) {
            clickGuiRectComponent.handleIndex3(posX, posY, posZ);
         }
      }
   }

   public List<ClickGuiRectComponent> getEntries() {
      return this.entries;
   }

   public void setOffsetPx4(int offsetPx4) {
      this.offsetPx4 = offsetPx4;
   }

   public GuiTabCategoryHelper(String labelText, Category category3, int offsetPx4, int offsetPx9, int offsetPx6, int offsetPx8, boolean expanded3) {
      this.hasTextWidth = false;
      this.labelText = labelText;
      this.category2 = category3;
      this.offsetPx4 = offsetPx4;
      this.offsetPx9 = offsetPx9;
      this.offsetPx6 = offsetPx6;
      this.offsetPx8 = offsetPx8;
      this.expanded3 = expanded3;
      this.updateState();
   }

   public void renderIndex(int value, int value2, float amountF) {
      
      
      
      
      
      
      if (this.expanded && this.offsetPx7 > 0) {
         this.offsetPx7--;
      } else if (!this.expanded && this.offsetPx7 < 10) {
         this.offsetPx7++;
      }

      if (!this.expanded) {
         this.expanded2 = true;
      } else {
         this.expanded2 = false;
      }

      this.handleIndex2(value, value2);
      float amountF2 = this.expanded3 ? this.getIndex() - 1 : 0;
      Minecraft.getMinecraft();
      float textWidth = Minecraft.getMinecraft().fontRendererObj.getStringWidth(this.labelText);
      boolean hasTextWidth = this.entries.size() >= 11;
      if (this.hasTextWidth != hasTextWidth) {
         this.hasTextWidth = hasTextWidth;
      }

      int value3 = 0;

      for (ClickGuiRectComponent clickGuiRectComponent : this.getEntries()) {
         if (clickGuiRectComponent.getCount3() > value3) {
            value3 = clickGuiRectComponent.getCount3();
         }
      }

      Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(this.getLabelText(), this.getOffsetPx4() + 5, this.getOffsetPx9() + 4, -1);
      if (Mouse.hasWheel()
         && value >= this.getOffsetPx4()
         && value <= this.getOffsetPx4() + 100
         && value2 >= this.getOffsetPx9()
         && value2 <= this.getOffsetPx9() + 19 + amountF2) {
         int dWheel = Mouse.getDWheel();
         if (dWheel < 0 && this.dWheel < this.entries.size() - 10) {
            this.dWheel++;
            if (this.dWheel < 0) {
               this.dWheel = 0;
            }
         } else if (dWheel > 0) {
            this.dWheel--;
            if (this.dWheel < 0) {
               this.dWheel = 0;
            }
         }

         if (dWheel < 0) {
            if (this.offsetPx10 < this.entries.size() - 10) {
               this.offsetPx10++;
            }
         } else if (dWheel > 0 && this.offsetPx10 >= 1) {
            this.offsetPx10--;
         }
      }

      if (this.expanded3) {
         Gui.processInt14(
            this.getOffsetPx4(),
            this.getOffsetPx9() + 16,
            this.getOffsetPx4() + 4 + 86,
            this.getOffsetPx9() + 16 + 1 + (int)amountF2,
            !this.expanded && !this.expanded2 ? -1728053248 : this.offsetPx2
         );
         if (hasTextWidth) {
            GuiBackCreatingUtil.renderAngle5(
               this.getOffsetPx4() - 2,
               this.getOffsetPx9() + 26 + (amountF2 - 24.0F) / (this.entries.size() - 10) * this.offsetPx10 - 10.0F,
               this.getOffsetPx4(),
               this.getOffsetPx9() + 41 + (amountF2 - 24.0F) / (this.entries.size() - 10) * this.offsetPx10,
               -1
            );
         }

         int value4 = this.offsetPx9 + this.offsetPx8 - 2;
         int value5 = 0;
         this.entries.size();
         Minecraft.getMinecraft()
            .fontRendererObj
            .drawStringWithShadow(
               this.expanded3 ? "-" : "+", this.getOffsetPx4() + this.getOffsetPx6() - 26, this.getOffsetPx9() + 4, -1
            );

         for (ClickGuiRectComponent clickGuiRectComponent2 : this.entries) {
            value5++;
            if (value5 > this.dWheel && value5 < this.dWheel + 11 && this.dWheel < this.entries.size()) {
               clickGuiRectComponent2.handleIndex2(this.offsetPx4 + 2, value4);
               clickGuiRectComponent2.setCount3(this.getOffsetPx6() - 16);
               clickGuiRectComponent2.renderIndex(value, value2, amountF);
               value4 += clickGuiRectComponent2.getIndex() + 1;
            }
         }
      } else {
         Minecraft.getMinecraft()
            .fontRendererObj
            .drawStringWithShadow("+", this.getOffsetPx4() + this.getOffsetPx6() - 26, this.getOffsetPx9() + 4, -1);
      }
   }

   public int getOffsetPx6() {
      return this.offsetPx6;
   }

   public boolean isExpanded3() {
      return this.expanded3;
   }

   public void setOffsetPx9(int offsetPx9) {
      this.offsetPx9 = offsetPx9;
   }

   public void handleIndex2(int value, int value2) {
      if (this.expanded) {
         this.offsetPx4 = this.offsetPx3 + value;
         this.offsetPx9 = this.offsetPx12 + value2;
      }
   }

   public String getLabelText() {
      return this.labelText;
   }

   public int getOffsetPx9() {
      return this.offsetPx9;
   }

   public void handleIndex3(int posX, int posY, int posZ) {
      
      
      
      if (posZ == 0 && this.canAcceptIndex(posX, posY)) {
         this.offsetPx3 = this.offsetPx4 - posX;
         this.offsetPx12 = this.offsetPx9 - posY;
         this.expanded = true;
      } else if (posZ == 1 && this.canAcceptIndex(posX, posY)) {
         this.expanded3 = !this.expanded3;
         if (this.expanded3) {
            offsetPx = 100;
            category = this.category2;
         }
      } else if (this.expanded3) {
         for (ClickGuiRectComponent clickGuiRectComponent : this.entries) {
            clickGuiRectComponent.handleIndex(posX, posY, posZ);
         }
      }
   }

   public boolean canAcceptIndex(int value, int value2) {
      
      
      Minecraft.getMinecraft();
      float amountF = Minecraft.getMinecraft().fontRendererObj.getStringWidth(this.labelText) - 100.0F;
      return value >= this.offsetPx4
         && value <= this.offsetPx4 + this.getOffsetPx6() - 12
         && value2 >= this.offsetPx9
         && value2 <= this.offsetPx9 + this.offsetPx8 - (this.expanded3 ? 2 : 0);
   }

   public int getIndex() {
      int value = 0;
      int value2 = 0;

      for (ClickGuiRectComponent clickGuiRectComponent : this.entries) {
         if (value2 < 10) {
            value += clickGuiRectComponent.getIndex() + 1;
            value2++;
         }
      }

      return value;
   }

   public GuiTabCategoryHelper resolveGuiTabCategoryHelper(boolean expanded3) {
      this.expanded3 = expanded3;
      return this;
   }
}
