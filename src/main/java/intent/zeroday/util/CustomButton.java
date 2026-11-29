package intent.zeroday.util;
import intent.zeroday.ui.component.GuiBackViaMCP;
import intent.zeroday.ui.component.HudRendererMinecraftHelper;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.util.render.Render2DUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import viamcp.ProtocolCollection;

public final class CustomButton extends GuiButton {
   private transient int count;
   private transient float viewWidth;
   private transient String nameText;
   public transient boolean active;
   public transient List<ProtocolCollection> entries;
   private transient int count2;

   public void updateAngle(float viewWidth) {
      
      
      this.viewWidth = viewWidth;
      this.displayString = this.getString();
   }

   public void handleAngle(float amountF, boolean enabled) {
      
      
      this.viewWidth = (amountF - this.count2) / (this.count - this.count2);
      this.displayString = this.getString();
   }

   @Override
   public void drawButton(Minecraft mcClient, int value, int value2) {
      
      
      
      
      
      
      if (this.visible) {
            CustomButton customButton;
            boolean enabled;
            label40: {
               FontRenderer font2 = mcClient.fontRendererObj;
               int xPosition = this.xPosition;
               int value3 = value;
               CustomButton customButton2 = this;
               customButton = customButton2;
               if (value3 >= xPosition) {
                  int yPosition = this.yPosition;
                  int value4 = value2;
                  CustomButton customButton3 = customButton2;
                  customButton = customButton3;
                  if (value4 >= yPosition) {
                     int value5 = this.xPosition + this.width;
                     int value6 = value;
                     CustomButton customButton4 = customButton3;
                     customButton = customButton4;
                     if (value6 < value5 && value2 < this.yPosition + this.height) {
                        enabled = true;
                        break label40;
                     }
                  }
               }

               enabled = false;
            }

            customButton.hovered = enabled;
            mcClient.getTextureManager().bindTexture(buttonTextures);
            boolean enabled2 = ZeroDayClient.gui2.defaultSetting.is("Custom");
            Render2DUtil.handleAngle2(
               this.xPosition,
               this.yPosition,
               this.width,
               this.height,
               Render2DUtil.transformIndex3(-16777216, 0.65F - this.animationTimer.getOutput() / 2.5F)
            );
            float amountF = 2.0F * this.animationTimer.getOutput();
            float amountF2 = this.width * this.animationTimer.getOutput();
            Render2DUtil.handleAngle2(this.xPosition - amountF2 / 2.0F + this.width / 2.0F, this.yPosition + this.height - amountF, amountF2, amountF, -1);
            String displayString = this.displayString;
            float amountF3 = HudRendererMinecraftHelper.resolveIndex(displayString, FontManager.customFontRenderer32, enabled2);
            this.mouseDragged(mcClient, value, value2);
            float amountF4 = this.xPosition + this.width - amountF3 - 8.0F;
            int value7 = this.yPosition + (this.height - 8) / 2;
            boolean enabled3 = enabled2;
            int value8 = value7;
            float amountF5 = amountF4;
            String str = displayString;
            HudRendererMinecraftHelper.renderString4(
               str,
               amountF5,
               value8 - (enabled3 ? 2 : 0),
               Render2DUtil.transformIndex2(-1, ZeroDayClient.getIndex(), this.animationTimer.getOutput()),
               FontManager.customFontRenderer32,
               enabled2
            );
            float amountF6 = this.xPosition + 8;
            value7 = this.yPosition + (this.height - 8) / 2;
            boolean enabled4 = enabled2;
            int value9 = value7;
            float amountF7 = amountF6;
            String nameText = this.nameText;
            HudRendererMinecraftHelper.renderString4(
               nameText,
               amountF7,
               value9 - (enabled4 ? 2 : 0),
               Render2DUtil.transformIndex2(-1, ZeroDayClient.getIndex(), this.animationTimer.getOutput()),
               FontManager.customFontRenderer32,
               enabled2
            );
         }
   }

   @Override
   public boolean mousePressed(Minecraft mcClient2, int value, int value2) {
      
      
      if (super.mousePressed(mcClient2, value, value2)) {
         this.viewWidth = (float)(value - (this.xPosition + 4)) / (this.width - 8);
         if (this.viewWidth < 0.0F) {
            this.viewWidth = 0.0F;
         }

         if (this.viewWidth > 1.0F) {
            this.viewWidth = 1.0F;
         }

         this.displayString = this.getString();
         this.active = true;
         return true;
      } else {
         return false;
      }
   }

   private String getString() {
      
      int value = (int)(this.viewWidth * (this.count - this.count2) + this.count2);
      if (this.entries != null && value < this.entries.size()) {
         ProtocolCollection protocolCollection = this.entries.get(value);
         return protocolCollection.getProtocolVersion() == null ? "Loading..." : protocolCollection.getProtocolVersion().getName();
      } else {
         return "Loading...";
      }
   }

   public CustomButton(int posX, int posY, int posZ, String nameText, int posX2, int posY2, int posZ2) {
      super(posX, posY, posZ, 120, 20, "");
      
      
      this.viewWidth = 1.0F;
      this.nameText = nameText;
      this.count2 = 0;
      this.entries = new ArrayList<>(Arrays.asList(ProtocolCollection.values()));
      Collections.reverse(this.entries);
      this.count = this.entries.size() - 1;
      this.viewWidth = (float)(
            this.entries.indexOf(this.entries.stream().filter((java.util.function.Predicate<viamcp.ProtocolCollection>) CustomButton::canAcceptProtocolCollection).findAny().get()) - this.count2
         )
         / (this.count - this.count2);
      this.displayString = this.getString();
   }

   @Override
   protected int getHoverState(boolean enabled) {
      return 0;
   }

   private static final boolean canAcceptProtocolCollection(ProtocolCollection protocolCollection2) {
      return protocolCollection2.getProtocolVersion().getVersion() == GuiBackViaMCP.getGuiBackViaMCP().getOffsetPx();
   }

   @Override
   public void mouseDragged(Minecraft mcClient3, int value, int value2) {
      
      
      if (this.visible) {
         if (this.active) {
            this.viewWidth = (float)(value - (this.xPosition + 4)) / (this.width - 8);
            if (this.viewWidth < 0.0F) {
               this.viewWidth = 0.0F;
            }

            if (this.viewWidth > 1.0F) {
               this.viewWidth = 1.0F;
            }

            this.displayString = this.getString();
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.drawTexturedModalRect(this.xPosition + (int)(this.viewWidth * (this.width - 8)), this.yPosition, 0, 66, 4, 20);
         this.drawTexturedModalRect(this.xPosition + (int)(this.viewWidth * (this.width - 8)) + 4, this.yPosition, 196, 66, 4, 20);
      }
   }

   public float getAngle() {
      return this.count2 + (this.count - this.count2) * this.viewWidth;
   }

   public float getViewWidth() {
      return this.viewWidth;
   }

   @Override
   public void mouseReleased(int value, int value2) {
      this.active = false;
      int value3 = (int)(this.viewWidth * (this.count - this.count2) + this.count2);
      if (this.entries != null && value3 < this.entries.size()) {
         ProtocolCollection protocolCollection3 = this.entries.get(value3);
         if (protocolCollection3.getProtocolVersion() != null) {
            GuiBackViaMCP.getGuiBackViaMCP().setOffsetPx(protocolCollection3.getProtocolVersion().getVersion());
         }
      }
   }
}
