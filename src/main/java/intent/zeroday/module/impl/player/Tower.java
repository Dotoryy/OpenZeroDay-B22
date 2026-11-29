package intent.zeroday.module.impl.player;

import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.EnumModeSetting;
import intent.zeroday.ui.component.GuiBackCreatingUtil;
import intent.zeroday.util.AimbotMinecraftHelper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.BlockPos;
import org.lwjgl.opengl.GL11;

public final class Tower extends Module {
   public static boolean activeState;
   
   
   
   public transient boolean active;
   private transient EnumModeSetting enumModeSetting;
   transient boolean active2;
   transient double targetY;
   public transient boolean automaticallyTowerField;

   static {
      activeState = false;
   }




   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void updateState() {
      
      
      
      if (this.isEnabled()) {
         if (mc.gameSettings.keyBindJump.isKeyDown()) {
            BlockPos pos = new BlockPos(mc.thePlayer.posX, mc.thePlayer.posY - (2.0), mc.thePlayer.posZ);
            ItemStack stack = mc.thePlayer.getCurrentEquippedItem();
            if (stack != null && stack.getItem() instanceof ItemBlock) {
               if (mc.theWorld.getBlockState(pos).getBlock() == Blocks.air) {
                  if (!mc.thePlayer.onGround) {
                     return;
                  }

                  mc.thePlayer.jump();
                  this.resetState2();
               }

               if (mc.thePlayer.onGround) {
                  this.targetY = mc.thePlayer.posY;
                  this.resetState();
                  this.resetState2();
               }

               if (mc.thePlayer.posY > this.targetY + (0.9)) {
                  mc.thePlayer.setPosition(mc.thePlayer.posX, (int)mc.thePlayer.posY, mc.thePlayer.posZ);
                  this.sendPacketUpdate();
                  this.resetState();
                  this.resetState2();
                  this.targetY = mc.thePlayer.posY;
               }
            }
         }
      }
   }


   public void resetState() {
      mc.thePlayer.motionY = 0.41999998688697815;
   }

   @Override
   public void onEnable() {
      activeState = true;
      this.enumModeSetting = null;
   }

   

   public Tower() {
      super("Tower", "Automatically tower up with blocks", 0, -13638656, Category.PLAYER);
      
      
      
      this.automaticallyTowerField = true;
      this.active = true;
      this.targetY = 0.0;
      this.updateModuleStateTypeArray(Module$StateType.NCP);
      this.updateState13();
   }

   public void sendPacketUpdate() {
      
      
      
      
      
      BlockPos pos2 = new BlockPos(mc.thePlayer.posX, mc.thePlayer.posY - (2.0), mc.thePlayer.posZ);
      ItemStack stack2 = mc.thePlayer.getCurrentEquippedItem();
      if (mc.theWorld.getBlockState(pos2.add(0, 1, 0)).getBlock() == Blocks.air) {
         mc.thePlayer.swingItem();
         IBlockState state2 = ((ItemBlock)stack2.getItem()).getBlock().getDefaultState();
         mc.theWorld.setBlockState(pos2.add(0, 1, 0), state2);
         C08PacketPlayerBlockPlacement c08PacketPlayerBlockPlac = new C08PacketPlayerBlockPlacement(pos2, 1, mc.thePlayer.getCurrentEquippedItem(), 0.0F, 0.0F, 0.0F);
         mc.thePlayer.sendQueue.addToSendQueue(c08PacketPlayerBlockPlac);
      }
   }

   

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      
      EventNetworkPacket eventNetworkPacket2 = eventNetworkPacket;
      if (eventNetworkPacket2.getPacket() instanceof C03PacketPlayer && eventNetworkPacket.eventState == EventState.PRE) {
         C03PacketPlayer c03PacketPlayer = (C03PacketPlayer)eventNetworkPacket2.getPacket();
         if (this.enumModeSetting == null) {
            return;
         }

         float[] floatValArr = AimbotMinecraftHelper.resolveAngleArray2(
            this.enumModeSetting.blockPos.getX(), this.enumModeSetting.blockPos.getY(), this.enumModeSetting.blockPos.getZ(), this.enumModeSetting.enumFacing
         );
         c03PacketPlayer.yaw = floatValArr[0];
         c03PacketPlayer.pitch = floatValArr[1];
         this.resetState2();
      }
   }

   @Override
   public void renderOverlay() {
      if (this.isEnabled() && !Scaffold.hasHotbarSlot) {
         GL11.glPushMatrix();
         GL11.glRotatef(270.0F, 1.0F, 0.0F, 0.0F);
         GL11.glTranslatef(0.0F, 0.0F, 0.05F);
         GuiBackCreatingUtil.renderAngle(-0.6F, 0.6F, 0.6F, -0.6F, 2.0F, mc.gameSettings.keyBindJump.isKeyDown() ? -28672 : -16777216, -2135891738);
         GuiBackCreatingUtil.renderAngle(-0.5F, 0.5F, 0.5F, -0.5F, 2.0F, this.enumModeSetting != null ? -16740097 : -16777216, -2135891738);
         GL11.glRotatef(0.0F, 1.0F, 90.0F, 100.0F);
         GL11.glPopMatrix();
      }
   }
}
