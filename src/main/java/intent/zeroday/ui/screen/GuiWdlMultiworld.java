package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiSpawnDesktopUtil;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;

public final class GuiWdlMultiworld extends GuiScreen {
   private transient List<String> entries;
   private transient int viewWidth;
   private transient GuiButton guiButton;
   private transient int viewHeight;
   private transient int buttonList2;
   private transient boolean expanded = false;
   private transient GuiWdlMultiworld$Callback callback;
   private transient int fontRendererObj2;

   @Override
   public void updateScreen() {
      
      super.updateScreen();
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      super.mouseClicked(mouseX, mouseY, mouseButton);
   }

   private void updateState() {
      
      
      if (this.expanded) {
         this.expanded = false;
      } else {
         this.expanded = true;
      }

      this.guiButton.displayString = this.getString();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      this.drawDefaultBackground();
      
      GuiSpawnDesktopUtil.renderIndex(32, 32, 0, 0, this.height, this.width);
      this.processFontRenderer2(this.fontRendererObj, I18n.format("wdl.gui.multiworld.title"), this.width / 2, 8.0F, 16777215);
      
      processInt14(
         this.viewWidth,
         this.viewHeight,
         this.viewWidth + this.buttonList2,
         this.viewHeight + this.fontRendererObj2,
         -1342177280
      );
      int value = this.viewWidth + 10;
      int value2 = this.viewHeight + 10;
      Iterator iter = this.entries.iterator();
      

      while (true) {
         Object target;
         if (!iter.hasNext()) {
            processInt14(
               this.guiButton.xPosition - 2,
               this.guiButton.yPosition - 2,
               this.guiButton.xPosition + this.guiButton.getButtonWidth() + 2,
               this.guiButton.yPosition + 20 + 2,
               -65536
            );
            target = this;
            super.drawScreen(mouseX, mouseY, partialTicks);
               return;
         } else {
            target = iter.next();
         }

         String str = (String)target;
         this.processFontRenderer(this.fontRendererObj, str, value, value2, 16777215);
         value2 += this.fontRendererObj.FONT_HEIGHT;
      }
   }

   @Override
   public void actionPerformed(GuiButton guiButton2) {
      
      
      
      
      if (guiButton2.id == 1) {
         this.updateState();
      } else if (guiButton2.id == 100) {
         this.callback.updateState2();
      } else if (guiButton2.id == 101) {
         this.callback.updateFlag(this.expanded);
      }
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) throws IOException {
      
      super.keyTyped(typedChar, keyCode);
   }

   private String getString() {
      
      
      return I18n.format("wdl.gui.multiworld." + this.expanded);
   }

   @Override
   public void initGui() {
      
      
      
      this.buttonList.clear();
      String str = I18n.format("wdl.gui.multiworld.descirption.requiredWhen") + "\n\n" + I18n.format("wdl.gui.multiworld.descirption.whatIs");
      this.buttonList2 = 320;
      this.entries = GuiSpawnDesktopUtil.resolveList(str, this.buttonList2 - 20);
      this.fontRendererObj2 = this.fontRendererObj.FONT_HEIGHT * (this.entries.size() + 1) + 40;
      this.viewWidth = this.width / 2 - this.buttonList2 / 2;
      this.viewHeight = this.height / 2 - this.fontRendererObj2 / 2;
      this.guiButton = new GuiButton(1, this.width / 2 - 100, this.viewHeight + this.fontRendererObj2 - 30, this.getString());
      this.buttonList.add(this.guiButton);
      this.buttonList.add(new GuiButton(100, this.width / 2 - 155, this.height - 29, 150, 20, I18n.format("gui.cancel")));
      this.buttonList.add(new GuiButton(101, this.width / 2 + 5, this.height - 29, 150, 20, I18n.format("gui.done")));
   }

   public GuiWdlMultiworld(GuiWdlMultiworld$Callback callback2) {
      this.callback = callback2;
   }
}
