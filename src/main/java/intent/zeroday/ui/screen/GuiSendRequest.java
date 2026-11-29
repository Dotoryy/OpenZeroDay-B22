package intent.zeroday.ui.screen;

import com.google.common.collect.Multimap;
import intent.zeroday.util.GuiSendChunkRange;
import intent.zeroday.wdl.handler.WdlPermissionsUtil;
import intent.zeroday.util.GuiSpawnDesktopUtil;
import intent.zeroday.wdl.WDLManager;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public final class GuiSendRequest extends GuiScreen {
   
   private transient int offsetPx3;
   private transient GuiSendRequest$StateType stateType = GuiSendRequest$StateType.PANNING;
   private transient int offsetPx4;
   private transient int offsetPx5;
   private transient GuiScreen guiScreen;
   private transient int offsetPx6;
   private static int offsetPx7;
   private transient int offsetPx8;
   
   private static int[] intValueArray;
   
   private transient int offsetPx9;
   private static int offsetPx10;
   private transient boolean expanded;
   private transient boolean hasStateType;
   private static ResourceLocation resourceLocation;
   private static int offsetPx11;
   private transient float chunkCoordZ;
   private transient GuiButton guiButton;
   private static int offsetPx12;
   private transient float chunkCoordX;

   @Override
   protected void mouseClickMove(int offsetPx8, int offsetPx4, int clickedButton, long clickDurationMs) {
      if (this.hasStateType) {
         int value = this.offsetPx8 - offsetPx8;
         int value2 = this.offsetPx4 - offsetPx4;
         this.offsetPx8 = offsetPx8;
         this.offsetPx4 = offsetPx4;
         this.chunkCoordX += value / 8.0F;
         this.chunkCoordZ += value2 / 8.0F;
      }
   }

   @Override
   public void mouseClicked(int offsetPx8, int offsetPx4, int mouseButton) throws IOException {
      
      
      
      super.mouseClicked(offsetPx8, offsetPx4, mouseButton);
      if (offsetPx4 > 61 && offsetPx4 < this.height - 32 && mouseButton == 0) {
         switch (getIndexArray()[this.stateType.ordinal()]) {
            case 1:
               this.hasStateType = true;
               this.offsetPx8 = offsetPx8;
               this.offsetPx4 = offsetPx4;
               break;
            case 2:
               if (this.expanded) {
                  this.offsetPx3 = this.transformIndex3(offsetPx8);
                  this.offsetPx5 = this.transformIndex4(offsetPx4);
                  GuiSendChunkRange guiSendChunkRange = new GuiSendChunkRange("", this.offsetPx6, this.offsetPx9, this.offsetPx3, this.offsetPx5);
                  WdlPermissionsUtil.updateGuiSendChunkRange(guiSendChunkRange);
                  this.expanded = false;
               } else {
                  this.offsetPx6 = this.transformIndex3(offsetPx8);
                  this.offsetPx9 = this.transformIndex4(offsetPx4);
                  this.expanded = true;
               }

               this.mc.getSoundHandler().playSound(PositionedSoundRecord.create(new ResourceLocation("gui.button.press"), 1.0F));
         }
      }
   }

   private int transformIndex(int value) {
      return (int)((value - this.chunkCoordZ) * 8.0F + this.height / 2);
   }

   private int transformIndex2(int value) {
      return (int)((value - this.chunkCoordX) * 8.0F + this.width / 2);
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      
      super.mouseReleased(mouseX, mouseY, state);
      if (state == 0) {
         this.hasStateType = false;
      }
   }

   static {
      resourceLocation = new ResourceLocation("wdl:textures/permission_widgets.png");
   }




   @Override
   public void initGui() {
      
      this.buttonList.add(new GuiSendRequest$GuiButtonImpl(this, 0, this.width / 2 - 155, 18, GuiSendRequest$StateType.PANNING));
      this.buttonList.add(new GuiSendRequest$GuiButtonImpl(this, 1, this.width / 2 - 130, 18, GuiSendRequest$StateType.REQUESTING));
      this.buttonList.add(new GuiSendRequest$1(this, this, 2, this.width / 2 - 105, 18, GuiSendRequest$StateType.ERASING));
      this.buttonList.add(new GuiSendRequest$2(this, this, 3, this.width / 2 - 80, 18, GuiSendRequest$StateType.MOVING));
      this.buttonList.add(new GuiButton(4, this.width / 2 - 80, 18, 80, 20, "Send request"));
      this.guiButton = new GuiButton(6, this.width / 2 + 5, 18, 150, 20, "Start download in these ranges");
      this.guiButton.enabled = WdlPermissionsUtil.isActive2();
      this.buttonList.add(this.guiButton);
      this.buttonList.add(new GuiButton(100, this.width / 2 - 100, this.height - 29, I18n.format("gui.done")));
      this.buttonList.add(new GuiButton(200, this.width / 2 - 155, 39, 100, 20, I18n.format("wdl.gui.permissions.current")));
      this.buttonList.add(new GuiButton(201, this.width / 2 - 50, 39, 100, 20, I18n.format("wdl.gui.permissions.request")));
      this.buttonList.add(new GuiButton(202, this.width / 2 + 55, 39, 100, 20, I18n.format("wdl.gui.permissions.overrides")));
   }

   

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      
      GuiSpawnDesktopUtil.renderIndex2(0, 0, this.height, this.width);
      if (this.stateType == GuiSendRequest$StateType.REQUESTING) {
         int value = this.expanded ? this.offsetPx6 : this.transformIndex3(mouseX);
         int value2 = this.expanded ? this.offsetPx9 : this.transformIndex4(mouseY);
         int value3 = this.transformIndex3(mouseX);
         int value4 = this.transformIndex4(mouseY);
         GuiSendChunkRange guiSendChunkRange2 = new GuiSendChunkRange("", value, value2, value3, value4);
         int value5 = 127 + (int)(Math.sin(Minecraft.getSystemTime() * (Math.PI - 0.0) / (5000.0)) * (64.0));
         this.handleGuiSendChunkRange(guiSendChunkRange2, 16777215, value5);
      }

      for (Multimap multimap : WdlPermissionsUtil.getMap().values()) {
         for (GuiSendChunkRange guiSendChunkRange3 : (java.lang.Iterable<intent.zeroday.util.GuiSendChunkRange>) (java.lang.Iterable<?>) (multimap.values())) {
            this.handleGuiSendChunkRange(guiSendChunkRange3, 769532, 255);
         }
      }

      for (GuiSendChunkRange guiSendChunkRange4 : WdlPermissionsUtil.getList()) {
         int value6 = 127 + (int)(Math.sin(Minecraft.getSystemTime() * (3.141592653589793) / (5000.0)) * (64.0));
         this.handleGuiSendChunkRange(guiSendChunkRange4, 8421504, value6);
      }

      int value7 = (int)((WDLManager.entityPlayerSP.posX / (16.0) - this.chunkCoordX) * (8.0) + this.width / 2);
      int value8 = (int)((WDLManager.entityPlayerSP.posZ / (16.0) - this.chunkCoordZ) * (8.0) + this.height / 2);
      this.processInt13(value7 - 3, value7 + 3, value8, -1);
      this.processInt12(value7, value8 - 4, value8 + 4, -1);
      GuiSpawnDesktopUtil.renderIndex(61, 32, 0, 0, this.height, this.width);
      this.processFontRenderer2(this.fontRendererObj, "Chunk overrides", this.width / 2, 8.0F, 16777215);
      super.drawScreen(mouseX, mouseY, partialTicks);
      this.processFontRenderer2(this.fontRendererObj, "\u00a7c\u00a7lThis is a work in progress.", this.width / 2, this.height / 2, 16777215);
   }

   private int transformIndex3(int value) {
      return MathHelper.floor_float(((float)value - this.width / 2) / 8.0F + this.chunkCoordX);
   }

   public GuiSendRequest(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
      if (WDLManager.entityPlayerSP != null) {
         this.chunkCoordX = WDLManager.entityPlayerSP.chunkCoordX;
         this.chunkCoordZ = WDLManager.entityPlayerSP.chunkCoordZ;
      }
   }

   private int transformIndex4(int value) {
      return MathHelper.floor_float(((float)value - this.height / 2) / 8.0F + this.chunkCoordZ);
   }

   private int transformIndex5(int value) {
      int value2 = value >> 16 & 0xFF;
      int value3 = value >> 8 & 0xFF;
      int value4 = value & 0xFF;
      value2 /= 2;
      value3 /= 2;
      value4 /= 2;
      return (value2 << 16) + (value3 << 8) + value4;
   }

   @Override
   public void actionPerformed(GuiButton guiButton2) throws IOException {
      
      
      
      if (guiButton2.id == 0) {
         this.stateType = GuiSendRequest$StateType.PANNING;
      }

      if (guiButton2.id == 1) {
         this.stateType = GuiSendRequest$StateType.REQUESTING;
         this.expanded = false;
      }

      if (guiButton2.id == 4) {
         WdlPermissionsUtil.sendPacketUpdate();
      }

      if (guiButton2.id == 6) {
         if (!WdlPermissionsUtil.isActive2()) {
            guiButton2.enabled = false;
            return;
         }

         WDLManager.syncStorage();
      }

      if (guiButton2.id == 100) {
         this.mc.displayGuiScreen(this.guiScreen);
      }

      if (guiButton2.id == 200) {
         this.mc.displayGuiScreen(new GuiReloadPermissions(this.guiScreen));
      }

      if (guiButton2.id == 201) {
         this.mc.displayGuiScreen(new GuiPermissionRequest(this.guiScreen));
      }
   }

   static final int[] getIndexArray() {
      if (intValueArray != null) {
         return intValueArray;
      }

      int[] intValArr = new int[GuiSendRequest$StateType.values().length];

      try {
         intValArr[GuiSendRequest$StateType.ERASING.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         intValArr[GuiSendRequest$StateType.MOVING.ordinal()] = 4;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         intValArr[GuiSendRequest$StateType.PANNING.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      try {
         intValArr[GuiSendRequest$StateType.REQUESTING.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError4) {
      }

      intValueArray = intValArr;
      return intValArr;
   }

   private void handleGuiSendChunkRange(GuiSendChunkRange guiSendChunkRange5, int value, int value2) {
      
      
      
      
      int value3 = (guiSendChunkRange5.labelText.hashCode() ^ value) & 16777215;
      int value4 = this.transformIndex2(guiSendChunkRange5.offsetPx3);
      int value5 = this.transformIndex(guiSendChunkRange5.offsetPx4);
      int value6 = this.transformIndex2(guiSendChunkRange5.offsetPx) + 8 - 1;
      int value7 = this.transformIndex(guiSendChunkRange5.offsetPx2) + 8 - 1;
      processInt14(value4, value5, value6, value7, value3 + (value2 << 24));
      int value8 = this.transformIndex5(value3);
      this.processInt12(value4, value5, value7, value8 + (value2 << 24));
      this.processInt12(value6, value5, value7, value8 + (value2 << 24));
      this.processInt13(value4, value6, value5, value8 + (value2 << 24));
      this.processInt13(value4, value6, value7, value8 + (value2 << 24));
   }

   static final GuiSendRequest$StateType resolveGuiSendRequestStateType(GuiSendRequest guiSendRequest) {
      return guiSendRequest.stateType;
   }

   static final ResourceLocation getResourceLocation() {
      return resourceLocation;
   }
}
