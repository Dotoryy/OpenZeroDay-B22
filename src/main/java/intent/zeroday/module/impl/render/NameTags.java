package intent.zeroday.module.impl.render;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.impl.EventRenderWorld;
import intent.zeroday.event.impl.EventRender2D;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.module.SpeedUtil;
import intent.zeroday.util.ESPEnumFacingUtil;
import intent.zeroday.ui.component.GuiZeroGuiZero;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import intent.zeroday.irc.protocol.IRCChatHelper;
import intent.zeroday.util.TracersUtil;
import java.text.DecimalFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraft.nbt.NBTTagList;
import org.lwjgl.opengl.GL11;

public final class NameTags extends Module {
   public static boolean activeState;
   public static String hP = "HP";
   public static boolean activeState2;
   public static boolean activeState3 = false;
   public static boolean activeState4;
   private static DecimalFormat decimalFormat = new DecimalFormat("#.#");
   public static boolean activeState5;
   public transient NumberSetting sizeSetting;
   public transient BooleanSetting itemsSetting;

   public static final String resolveString(EntityLivingBase living) {
      
      
      
      
      String str = (KillAuraCubecraftUtil.isActive2() ? living.getCubeCraftHealth() : living.getHealth()) > 14.0F
         ? " | \u00a7a"
         : ((KillAuraCubecraftUtil.isActive2() ? living.getCubeCraftHealth() : living.getHealth()) > 8.0F ? " | \u00a76" : " | \u00a74");
      String str2 = "";
      if (IRCChatHelper.asString.containsKey(living.getName())) {
         str2 = " \u00a78[\u00a77" + IRCChatHelper.asString.get(living.getName()) + "\u00a78]";
      }

      return !hP.equalsIgnoreCase("HP")
         ? "\u00a7a[\u00a7f"
            + (int)living.getDistanceToEntity(mc.thePlayer)
            + "\u00a7a] \u00a7r"
            + living.getName()
            + str2
            + str
            + (int)((KillAuraCubecraftUtil.isActive2() ? living.getCubeCraftHealth() : living.getHealth()) * 5.0F)
            + "%"
         : "\u00a7a[\u00a7f"
            + (int)living.getDistanceToEntity(mc.thePlayer)
            + "\u00a7a] \u00a7r"
            + living.getDisplayName().getFormattedText()
            + str2
            + str
            + decimalFormat.format(KillAuraCubecraftUtil.isActive2() ? living.getCubeCraftHealth() : living.getHealth());
   }

   public static final int resolveIndex(EntityLivingBase living2) {
      
      
      if (GuiZeroGuiZero.canAcceptString(living2.getName())) {
         return 65424;
      } else {
         return living2.isInvisible() ? -22016 : -1;
      }
   }

   public void renderEntityPlayer(EntityPlayer player2, double posX, double posY, double posZ) {
      int value;
      int value2;
      net.minecraft.client.gui.Gui gui2;
      net.minecraft.client.gui.FontRenderer font;
      java.lang.String str;
      float amountF;
      
      
      
      
      
      
      
      
      
      
      
      
      
      GL11.glPushMatrix();
      float amountF2;
         int value3 = (amountF2 = (KillAuraCubecraftUtil.isActive2() ? player2.getCubeCraftHealth() : player2.getHealth()) - 14.0F) == 0.0F
            ? 0
            : (amountF2 < 0.0F ? -1 : 1);
         String str2 = value3 > 0
            ? " | \u00a7a"
            : ((KillAuraCubecraftUtil.isActive2() ? player2.getCubeCraftHealth() : player2.getHealth()) > 8.0F ? " | \u00a76" : " | \u00a74");
         String toString;
         if (!hP.equalsIgnoreCase("HP")) {
            StringBuilder builder = new StringBuilder("\u00a7a[\u00a7f").append((int)player2.getDistanceToEntity(mc.thePlayer)).append("\u00a7a] \u00a7r");
            EntityPlayer player3 = player2;
            StringBuilder builder2 = builder;
            toString = builder2.append(player3.getName())
               .append(str2)
               .append(String.valueOf((int)((KillAuraCubecraftUtil.isActive2() ? player2.getCubeCraftHealth() : player2.getHealth()) * 5.0F)))
               .append("%")
               .toString();
         } else {
            toString = "\u00a7a[\u00a7f"
               + (int)player2.getDistanceToEntity(mc.thePlayer)
               + "\u00a7a] \u00a7r"
               + player2.getDisplayName().getFormattedText()
               + str2
               + decimalFormat.format(KillAuraCubecraftUtil.isActive2() ? player2.getCubeCraftHealth() : player2.getHealth());
         }

         String str3 = toString;
         boolean activeState = StreamerMode.activeState;
         String str4 = activeState && ZeroDayClient.computeObjectFromClass(StreamerMode.class).allSetting.getMode().equals("All")
            ? str3
            : resolveString(player2);
         float distance = mc.thePlayer.getDistanceToEntity(player2);
         float amountF3 = 0.02672F;
         float amountF4 = 0.15F;
         double amountD = 8.0;
         float amountF5 = distance;
         float amountF6 = (float)(amountF5 <= amountD ? amountD * amountF4 : distance * amountF4);
         amountF3 *= amountF6;
         GL11.glTranslated((float)posX, (float)posY + (2.5) + this.sizeSetting.getValue() / (5.0) - (0.5), (float)posZ);
         GL11.glNormal3f(0.0F, 1.0F, 0.0F);
         Minecraft mcClient = mc;
         if (mcClient.gameSettings.thirdPersonView == 2) {
            GL11.glRotatef(-RenderManager.playerViewY, 0.0F, 1.0F, 0.0F);
            GL11.glRotatef(-RenderManager.playerViewX, 1.0F, 0.0F, 0.0F);
         } else {
            GlStateManager.rotate(-Minecraft.getMinecraft().thePlayer.rotationYaw, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(Minecraft.getMinecraft().thePlayer.rotationPitch, 1.0F, 0.0F, 0.0F);
         }

         int value4;
         byte byteData;
         byte byteData2;
         label222: {
            GL11.glScalef(
               (float)(-amountF3 * this.sizeSetting.getValue() / (2.0)),
               (float)(-amountF3 * this.sizeSetting.getValue() / (2.0)),
               (float)(amountF3 * this.sizeSetting.getValue()) / 2.0F
            );
            GlStateManager.disableLighting();
            GlStateManager.depthMask(false);
            GL11.glDisable(2929);
            boolean activeState2 = StreamerMode.activeState;
            value4 = activeState2 && ZeroDayClient.computeObjectFromClass(StreamerMode.class).allSetting.getMode().equals("All")
               ? mc.fontRendererObj
                     .getStringWidth(
                        (int)player2.getDistanceToEntity(mc.thePlayer)
                           + " ] "
                           + player2.getDisplayName().getFormattedText().replace(player2.getName(), "Player 1")
                           + " ] "
                           + decimalFormat.format(KillAuraCubecraftUtil.isActive2() ? player2.getCubeCraftHealth() : player2.getHealth())
                     )
                  / 2
               : mc.fontRendererObj.getStringWidth(str4) / 2;
            int value5 = -value4 - 2;
            boolean enabled = ((ESP)ZeroDayClient.resolveModule("ESP")).hollowSetting.getMode().contains("2D");
            byte byteData3 = 0;
            int value6 = value5;
            value = value6;
            byteData = byteData3;
            if (enabled) {
               boolean activeState3 = ESP.activeState;
               byte byteData4 = byteData3;
               int value7 = value6;
               value = value7;
               byteData = byteData4;
               if (activeState3) {
                  byteData2 = 10;
                  break label222;
               }
            }

            byteData2 = 0;
         }

         byte byteData5;
         byte byteData6;
         label217: {
            byteData -= byteData2;
            boolean enabled2 = ((ESP)ZeroDayClient.resolveModule("ESP")).hollowSetting.getMode().contains("2D");
            byte byteData7 = 9;
            int value8 = value4;
            int value9 = byteData;
            int value10 = value;
            value2 = value10;
            byteData = (byte) (value9);
            byteData2 = (byte) (value8);
            byteData5 = byteData7;
            if (enabled2) {
               boolean activeState4 = ESP.activeState;
               byte byteData8 = byteData7;
               int value11 = value8;
               int value12 = value9;
               int value13 = value10;
               value2 = value13;
               byteData = (byte) (value12);
               byteData2 = (byte) (value11);
               byteData5 = byteData8;
               if (activeState4) {
                  byteData6 = 10;
                  break label217;
               }
            }

            byteData6 = 0;
         }

         byte byteData9;
         label212: {
            TracersUtil.handleIndex(value2, byteData, byteData2, byteData5 - byteData6, -1442840576, -1442840576, 1);
            net.minecraft.client.gui.Gui gui3 = net.minecraft.client.gui.Gui.gui;
            FontRenderer font2 = mc.fontRendererObj;
            float amountF7 = -value4 - 1;
            boolean enabled3 = ((ESP)ZeroDayClient.resolveModule("ESP")).hollowSetting.getMode().contains("2D");
            byte byteData10 = 1;
            float amountF8 = amountF7;
            String str5 = str4;
            FontRenderer font3 = font2;
            net.minecraft.client.gui.Gui gui4 = gui3;
            gui2 = gui4;
            font = font3;
            str = str5;
            amountF = amountF8;
            byteData6 = byteData10;
            if (enabled3) {
               boolean activeState5 = ESP.activeState;
               byte byteData11 = byteData10;
               float amountF9 = amountF8;
               String str6 = str5;
               FontRenderer font4 = font3;
               net.minecraft.client.gui.Gui gui5 = gui4;
               gui2 = gui5;
               font = font4;
               str = str6;
               amountF = amountF9;
               byteData6 = byteData11;
               if (activeState5) {
                  byteData9 = 10;
                  break label212;
               }
            }

            byteData9 = 0;
         }

         gui2.processFontRenderer(font, str, amountF, byteData6 - byteData9, resolveIndex(player2));
         boolean enabled4 = this.itemsSetting.isEnabled();
         if (enabled4) {
            int value14 = 0;
            ItemStack[] stackArr = player2.inventory.armorInventory;
            int length = player2.inventory.armorInventory.length;

            for (int idx = 0; idx < length; idx++) {
               ItemStack stack = stackArr[idx];
               if (stack != null) {
                  value14 -= 8;
               }
            }

            if (player2.getCurrentEquippedItem() != null) {
               value14 -= 8;
               ItemStack stack2 = player2.getCurrentEquippedItem().copy();
               if (stack2.hasEffect() && (stack2.getItem() instanceof ItemTool || stack2.getItem() instanceof ItemArmor)) {
                  stack2.stackSize = 1;
               }

               value14 += 16;
            }

            if (player2.getCurrentEquippedItem() != null) {
               value14 -= 8;
               ItemStack stack3 = player2.getCurrentEquippedItem().copy();
               if (stack3.hasEffect() && (stack3.getItem() instanceof ItemTool || stack3.getItem() instanceof ItemArmor)) {
                  stack3.stackSize = 1;
               }

               renderItemStack(
                  stack3, value14 - 6, -26 - (((ESP)ZeroDayClient.resolveModule("ESP")).hollowSetting.getMode().contains("2D") && ESP.activeState ? 10 : 0)
               );
               value14 += 16;
            }

            stackArr = player2.inventory.armorInventory;
            length = player2.inventory.armorInventory.length;

            for (int idx2 = 0; idx2 < length; idx2++) {
               ItemStack stack4 = stackArr[idx2];
               if (stack4 != null) {
                  ItemStack stack5 = stack4.copy();
                  if (stack5.hasEffect() && (stack5.getItem() instanceof ItemTool || stack5.getItem() instanceof ItemArmor)) {
                     stack5.stackSize = 1;
                  }

                  if (player2.getCurrentEquippedItem() == null) {
                     renderItemStack(
                        stack5,
                        value14,
                        -26 - (((ESP)ZeroDayClient.resolveModule("ESP")).hollowSetting.getMode().contains("2D") && ESP.activeState ? 10 : 0)
                     );
                  } else {
                     renderItemStack(
                        stack5,
                        value14 - 6,
                        -26 - (((ESP)ZeroDayClient.resolveModule("ESP")).hollowSetting.getMode().contains("2D") && ESP.activeState ? 10 : 0)
                     );
                  }

                  value14 += 16;
               }
            }
         }

         GL11.glEnable(2929);
         GlStateManager.depthMask(true);
         GlStateManager.enableLighting();
         GL11.glPopMatrix();
   }

   public static final void renderItemStack(ItemStack stack6, int value, int value2) {
      
      
      
      
      GL11.glPushMatrix();
      GL11.glDepthMask(true);
      GlStateManager.clear(256);
      RenderHelper.enableStandardItemLighting();
      mc.getRenderItem().zLevel = -100.0F;
      GlStateManager.scale(1.0F, 1.0F, 0.01F);
      GlStateManager.enableDepth();
      GL11.glEnable(2929);
      mc.getRenderItem().processItemStack(stack6, value, value2 + 8);
      mc.getRenderItem().renderItemOverlayIntoGUI(mc.fontRendererObj, stack6, value - 1, value2 + 10, null);
      mc.getRenderItem().zLevel = 0.0F;
      GlStateManager.scale(1.0F, 1.0F, 1.0F);
      RenderHelper.disableStandardItemLighting();
      GlStateManager.disableCull();
      GlStateManager.enableAlpha();
      GlStateManager.disableBlend();
      GlStateManager.disableLighting();
      GlStateManager.scale(0.5, 0.5, 0.5);
      GL11.glDisable(2929);
      GlStateManager.disableDepth();
      renderItemStack2(stack6, value, value2);
      GlStateManager.enableDepth();
      GlStateManager.scale(2.0F, 2.0F, 2.0F);
      GL11.glPopMatrix();
   }

   public NameTags() {
      super("NameTags", "Render health-name-distance tag above players.", 0, -597760, Category.RENDER);
      
      
      
      this.sizeSetting = new NumberSetting("Size", 1.3, 0.5, 4.0, 0.1, this);
      this.itemsSetting = new BooleanSetting("Items", true, this);
      this.updateState13();
   }

   public boolean canAcceptEntity(Entity entity2) {
      return mc.gameSettings.thirdPersonView != 0 || this.canAcceptEntity2(entity2, mc.gameSettings.fovSetting);
   }

   public void onRender2D(EventRender2D eventRender2D) {
      if (eventRender2D.isPre()) {
         this.setDisplayName("NameTags \u00a77" + SpeedUtil.transformDistance3(this.sizeSetting.getValue(), 1));
      }
   }

   @Override
   public void onDisable() {
      activeState3 = false;
   }

   public static final float transformAngle(float amountF, float amountF2) {
      float amountF3 = Math.abs(amountF2 - amountF) % 360.0F;
      return amountF3 > 180.0F ? 360.0F - amountF3 : amountF3;
   }

   @Override
   public void onEnable() {
      activeState3 = true;
      activeState5 = true;
      activeState2 = true;
   }

   public static final void renderItemStack2(ItemStack stack7, int value, int value2) {
      
      
      
      
      int value3 = value2 - 24;
      if (stack7.getItem() instanceof ItemArmor && activeState || activeState4) {
         net.minecraft.client.gui.Gui.gui
            .processFontRenderer(mc.fontRendererObj, String.valueOf(stack7.getMaxDamage() - stack7.getItemDamage()), value * 2 + 8, value2 + 15, -1);
      }

      NBTTagList nbtTagList;
      if ((nbtTagList = stack7.getEnchantmentTagList()) != null) {
         for (int idx = 0; idx < nbtTagList.tagCount(); idx++) {
            short shortData = nbtTagList.getCompoundTagAt(idx).getShort("id");
            short shortData2 = nbtTagList.getCompoundTagAt(idx).getShort("lvl");
            Enchantment enchantment2 = Enchantment.getEnchantmentById(shortData);
            if (enchantment2 != null) {
               String toLowerCase = enchantment2.getTranslatedName(shortData2).substring(0, 1).toLowerCase();
               toLowerCase = String.valueOf(toLowerCase) + shortData2;
               GL11.glPushMatrix();
               GL11.glScalef(0.9F, 0.9F, 0.0F);
               net.minecraft.client.gui.Gui.gui.processFontRenderer(mc.fontRendererObj, toLowerCase, value * 2, value3 + 8, -1);
               GL11.glScalef(1.0F, 1.0F, 1.0F);
               GL11.glPopMatrix();
               value3 -= 8;
            }
         }
      }
   }

   public boolean canAcceptEntity2(Entity entity3, double amountD) {
      double amountD2 = KillAura.transformAngle(mc.thePlayer.rotationYaw, ESPEnumFacingUtil.resolveAngleArray4(entity3)[0]);
      double amountD3;
      return amountD2 > 0.0 && amountD2 < amountD || -(amountD3 = amountD * (0.5)) < amountD2 && amountD2 < 0.0;
   }

   public void onRenderWorld(EventRenderWorld eventRenderWorld) {
      
      
      
      if (activeState5) {
         for (Object target : mc.theWorld.playerEntities) {
            EntityPlayer player4 = (EntityPlayer)target;
            if (player4 != mc.thePlayer) {
               double deltaX = player4.lastTickPosX + (player4.posX - player4.lastTickPosX) * mc.timer.renderPartialTicks - RenderManager.renderPosX;
               double deltaY = player4.lastTickPosY + (player4.posY - player4.lastTickPosY) * mc.timer.renderPartialTicks - RenderManager.renderPosY;
               double deltaZ = player4.lastTickPosZ + (player4.posZ - player4.lastTickPosZ) * mc.timer.renderPartialTicks - RenderManager.renderPosZ;
               if (!player4.getName().startsWith("Body #") && !player4.isInvisible() && !player4.isDead && this.canAcceptEntity((Entity)player4)) {
                  this.renderEntityPlayer(player4, deltaX, deltaY, deltaZ);
               }
            }

            if (player4 instanceof EntityPlayerSP
               && mc.gameSettings.thirdPersonView != 0
               && mc.gameSettings.thirdPersonView != 3
               && player4.isEntityAlive()
               && player4 != mc.thePlayer) {
               double deltaX2 = player4.lastTickPosX + (player4.posX - player4.lastTickPosX) * mc.timer.renderPartialTicks - RenderManager.renderPosX;
               double deltaY2 = player4.lastTickPosY + (player4.posY - player4.lastTickPosY) * mc.timer.renderPartialTicks - RenderManager.renderPosY;
               double deltaZ2 = player4.lastTickPosZ + (player4.posZ - player4.lastTickPosZ) * mc.timer.renderPartialTicks - RenderManager.renderPosZ;
               if (!player4.getName().startsWith("Body #") && !player4.isInvisible() && !player4.isDead && this.canAcceptEntity((Entity)player4)) {
                  this.renderEntityPlayer(player4, deltaX2, deltaY2, deltaZ2);
               }
            }
         }
      }
   }
}
