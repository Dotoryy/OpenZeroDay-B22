package intent.zeroday.ui.screen;
import intent.zeroday.ui.screen.GuiMusicPlayer$1;
import javax.sound.sampled.DataLine;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.render.Music;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.audio.GuiMusicEntityLiving;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.ui.component.GuiClickRoundHelper;
import intent.zeroday.audio.GuiMusicGuiMusic;
import intent.zeroday.util.HttpPipelineExtClient;
import intent.zeroday.audio.GuiMusicTextureHelper;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.AudioFormat.Encoding;
import javax.sound.sampled.DataLine.Info;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;

public final class GuiMusicPlayer extends GuiScreen {
   public static String storezerodaymusicText = "https://intent.store/zeroday/music/";
   public static String traptownText = "traptown/";
   public static String trapnationText = "trapnation/";
   public static String vevoText = "vevo/";
   public static String ncsText = "ncs/";
   public static String g59Text = "g59/";
   public static String chillText = "chill/";
   public static String mp3Text = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "Yoppa.mp3";
   public static String mp3Text2 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "MoBamba.mp3";
   public static String mp3Text3 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "LPSMD.mp3";
   public static String mp3Text4 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "KLE.mp3";
   public static int offsetPx = -10110371;
   public static String mp3Text5 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.trapnationText + "MLWBBTGR.mp3";
   public static String mp3Text6 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "LPWYGS.mp3";
   public static String mp3Text7 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "LPGG.mp3";
   public static String mp3Text8 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "SYM.mp3";
   public static String mp3Text9 = GuiMusicPlayer.storezerodaymusicText + traptownText + "DG.mp3";
   public static String mp3Text10 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "MSGM.mp3";
   public static String mp3Text11 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "RSS.mp3";
   transient int offsetPx2;
   public static String mp3Text12 = GuiMusicPlayer.storezerodaymusicText + traptownText + "FCPSRXIDOG.mp3";
   public static String mp3Text13 = GuiMusicPlayer.storezerodaymusicText + traptownText + "DBB.mp3";
   public static String mp3Text14 = GuiMusicPlayer.storezerodaymusicText + traptownText + "BTSR.mp3";
   public static String mp3Text15 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "LBCAMA.mp3";
   public static String mp3Text16 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "ATR.mp3";
   public static String mp3Text17 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "KLH.mp3";
   public static String mp3Text18 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "LPPRRR.mp3";
   public static String mp3Text19 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "MNMCBM.mp3";
   public static String mp3Text20 = GuiMusicPlayer.storezerodaymusicText + traptownText + "TBKTFB.mp3";
   public static String mp3Text21 = GuiMusicPlayer.storezerodaymusicText + traptownText + "DSPAJR.mp3";
   public static String mp3Text22 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "RSBBGM.mp3";
   public static ArrayList<String> entries = new ArrayList<>();
   public static String mp3Text23 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.ncsText + "ICMA.mp3";
   public static String mp3Text24 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "Nuketown.mp3";
   public static String mp3Text25 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "LPATD.mp3";
   public static String mp3Text26 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "QXCIIFFYLTR.mp3";
   public static String mp3Text27 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.g59Text + "SBOP.mp3";
   public static String mp3Text28 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "21SFT.mp3";
   public static String mp3Text29 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.trapnationText + "ZLNFYPTR.mp3";
   public static String labelText;
   public static String mp3Text30 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.ncsText + "DHEMH.mp3";
   public static String mp3Text31 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "GBRMMINSR.mp3";
   public static String mp3Text32 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "TWPR.mp3";
   public static ArrayList<String> entries2 = new ArrayList<>();
   public static String mp3Text33 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "ORIL.mp3";
   public static String mp3Text34 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.ncsText + "ZBT.mp3";
   public static String mp3Text35 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "LPYFGM.mp3";
   public static boolean activeState;
   public transient float scaledHeight;
   public static String mp3Text36 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.vevoText + "Thotiana.mp3";
   public static boolean hasMc;
   public static String mp3Text37 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "ENP.mp3";
   public static String mp3Text38 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "SF.mp3";
   public static String mp3Text39 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.g59Text + "SBM.mp3";
   public static String mp3Text40 = GuiMusicPlayer.storezerodaymusicText + traptownText + "VKR.mp3";
   public static String mp3Text41 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.g59Text + "SBP.mp3";
   public static String mp3Text42 = GuiMusicPlayer.storezerodaymusicText + traptownText + "DOBU.mp3";
   public static String mp3Text43 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "NSBTLGK.mp3";
   public transient boolean hasTrapNationText;
   public static String mp3Text44 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "TCHCRR.mp3";
   public static String labelText2;
   public static String mp3Text45 = GuiMusicPlayer.storezerodaymusicText + vevoText + "TCCH.mp3";
   public static String mp3Text46 = GuiMusicPlayer.storezerodaymusicText + vevoText + "RespectMyCrypn.mp3";
   public static String mp3Text47 = GuiMusicPlayer.storezerodaymusicText + vevoText + "FootFungus.mp3";
   public static String mp3Text48 = GuiMusicPlayer.storezerodaymusicText + traptownText + "BCUT.mp3";
   public static String mp3Text49 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.g59Text + "SBE.mp3";
   public static String mp3Text50 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.ncsText + "KTFA.mp3";
   public static String mp3Text51 = GuiMusicPlayer.storezerodaymusicText + traptownText + "MDICPR.mp3";
   public static String mp3Text52 = GuiMusicPlayer.storezerodaymusicText + vevoText + "PMCQ.mp3";
   public static String mp3Text53 = GuiMusicPlayer.storezerodaymusicText + vevoText + "BleedIt.mp3";
   public static String mp3Text54 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "WLLMNTS.mp3";
   public static String mp3Text55 = GuiMusicPlayer.storezerodaymusicText + vevoText + "LFDYDRAJB.mp3";
   public static String mp3Text56 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "ACHLR.mp3";
   public static String mp3Text57 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.ncsText + "EE.mp3";
   public static String mp3Text58 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "GRUIGR.mp3";
   public static String mp3Text59 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.ncsText + "COODL.mp3";
   public static String mp3Text60 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "ZPNSR.mp3";
   public transient long guiMusicHttpPipeline;
   public static String mp3Text61 = GuiMusicPlayer.storezerodaymusicText + vevoText + "LPF.mp3";
   public static String mp3Text62 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "WSFPM.mp3";
   public static String mp3Text63 = GuiMusicPlayer.storezerodaymusicText + traptownText + "STAAR.mp3";
   public static String mp3Text64 = GuiMusicPlayer.storezerodaymusicText + traptownText + "TCXLLE.mp3";
   public static String mp3Text65 = GuiMusicPlayer.storezerodaymusicText + vevoText + "LPWCK.mp3";
   public static String mp3Text66 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.ncsText + "FDFPP.mp3";
   public static String mp3Text67 = GuiMusicPlayer.storezerodaymusicText + traptownText + "WKTSBSTKR.mp3";
   public static String mp3Text68 = GuiMusicPlayer.storezerodaymusicText + vevoText + "Kamikaze.mp3";
   public static String mp3Text69 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.ncsText + "PSCC.mp3";
   public static String mp3Text70 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.g59Text + "SBNCSS.mp3";
   public static String mp3Text71 = GuiMusicPlayer.storezerodaymusicText + vevoText + "ZLMNEKNFY.mp3";
   public static String mp3Text72 = GuiMusicPlayer.storezerodaymusicText + vevoText + "PMWI.mp3";
   public static String mp3Text73 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "TOPSOTR.mp3";
   public static String mp3Text74 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "WSBDF.mp3";
   public static String mp3Text75 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "DCL.mp3";
   public static String mp3Text76 = GuiMusicPlayer.storezerodaymusicText + vevoText + "DontCry.mp3";
   public static ArrayList<String> entries3 = new ArrayList<>();
   public static String mp3Text77 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "TOPRUPR.mp3";
   public static String mp3Text78 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "IDPUBJ.mp3";
   public static String mp3Text79 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "BGTLTKR.mp3";
   public static String mp3Text80 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "BIDFCTR.mp3";
   transient boolean expanded;
   public static String mp3Text81 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.g59Text + "SBMKP.mp3";
   public static String mp3Text82 = GuiMusicPlayer.storezerodaymusicText + vevoText + "BLACKJACK.mp3";
   public static String mp3Text83 = GuiMusicPlayer.storezerodaymusicText + vevoText + "PMR21S.mp3";
   public static String mp3Text84 = GuiMusicPlayer.storezerodaymusicText + traptownText + "ZH.mp3";
   public static ArrayList<String> entries4 = new ArrayList<>();
   public static String mp3Text85 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.g59Text + "ONDALSA666R.mp3";
   public static ArrayList<GuiClickRoundHelper> entries5;
   public static String mp3Text86 = GuiMusicPlayer.storezerodaymusicText + ncsText + "AOV.mp3";
   public static String mp3Text87 = GuiMusicPlayer.storezerodaymusicText + vevoText + "ArmsAroundYou.mp3";
   public static String mp3Text88 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "BCTR.mp3";
   public static String mp3Text89 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "SHWR.mp3";
   public static float infinite;
   public static String mp3Text90 = GuiMusicPlayer.storezerodaymusicText + ncsText + "IVS.mp3";
   public static String mp3Text91 = GuiMusicPlayer.storezerodaymusicText + vevoText + "LeaveMeAlone.mp3";
   public static GuiMusicTextureHelper guiMusicTextureHelper;
   public static String trapNationText = "Trap Nation";
   public static String mp3Text92 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "PSBMNGR.mp3";
   public static String mp3Text93 = GuiMusicPlayer.storezerodaymusicText + vevoText + "LPM.mp3";
   public static String mp3Text94 = GuiMusicPlayer.storezerodaymusicText + ncsText + "SWZA.mp3";
   public static String mp3Text95 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "MPITAPIISR.mp3";
   public static String mp3Text96 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.g59Text + "SBDB.mp3";
   public static String mp3Text97 = GuiMusicPlayer.storezerodaymusicText + vevoText + "DNCECBTO.mp3";
   public static String mp3Text98 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "TRSM.mp3";
   public static String mp3Text99 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "DDTNESHR.mp3";
   public static String mp3Text100 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "BGLUTR.mp3";
   public static String trapNationText2;
   public static String mp3Text101 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "ACCDPR.mp3";
   public static String mp3Text102 = GuiMusicPlayer.storezerodaymusicText + vevoText + "LPSTDQ.mp3";
   public static String mp3Text103 = GuiMusicPlayer.storezerodaymusicText + ncsText + "SCFG.mp3";
   public static String mp3Text104 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "JCKID.mp3";
   public static String mp3Text105 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "MTO.mp3";
   public static String mp3Text106 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.g59Text + "SBPSSS.mp3";
   public static float infinite2;
   public static String mp3Text107 = GuiMusicPlayer.storezerodaymusicText + vevoText + "LPLP.mp3";
   private transient URL urL;
   public static String mp3Text108 = GuiMusicPlayer.storezerodaymusicText + vevoText + "Noticed.mp3";
   public static String mp3Text109 = GuiMusicPlayer.storezerodaymusicText + vevoText + "LPDR.mp3";
   public static String labelText3 = "0:00";
   public static String mp3Text110 = GuiMusicPlayer.storezerodaymusicText + ncsText + "NLMSY.mp3";
   public static ArrayList<String> entries6 = new ArrayList<>();
   public static String mp3Text111 = GuiMusicPlayer.storezerodaymusicText + vevoText + "IDB.mp3";
   public static String mp3Text112 = GuiMusicPlayer.storezerodaymusicText + ncsText + "ALIO.mp3";
   public static String mp3Text113 = GuiMusicPlayer.storezerodaymusicText + traptownText + "HOLPDR.mp3";
   public static ArrayList<String> entries7 = new ArrayList<>();
   public static String mp3Text114 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "DHBCPKCWACR.mp3";
   transient int offsetPx3;
   public static String mp3Text115 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "PYB.mp3";
   public static String mp3Text116 = GuiMusicPlayer.storezerodaymusicText + ncsText + "KTMAS.mp3";
   public static String labelText4;
   public static String mp3Text117 = GuiMusicPlayer.storezerodaymusicText + traptownText + "SBIO.mp3";
   public static String mp3Text118 = GuiMusicPlayer.storezerodaymusicText + vevoText + "War.mp3";
   private transient double dWheel;
   public static String mp3Text119 = GuiMusicPlayer.storezerodaymusicText + traptownText + "JDWOR.mp3";
   public static String mp3Text120 = GuiMusicPlayer.storezerodaymusicText + ncsText + "DHN.mp3";
   public static String mp3Text121 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "M10VSMHR.mp3";
   public static String mp3Text122 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "PBLBTRGR.mp3";
   public static String mp3Text123 = GuiMusicPlayer.storezerodaymusicText + ncsText + "JPBDTNAA.mp3";
   public static String mp3Text124 = GuiMusicPlayer.storezerodaymusicText + vevoText + "LPC.mp3";
   public static String mp3Text125 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "BSH.mp3";
   public static String mp3Text126 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "SC.mp3";
   public static String mp3Text127 = GuiMusicPlayer.storezerodaymusicText + vevoText + "21SBA.mp3";
   public static String mp3Text128 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.g59Text + "SBPRTT7WMW.mp3";
   public static String mp3Text129 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "GIHUILUOO.mp3";
   public static String mp3Text130 = GuiMusicPlayer.storezerodaymusicText + g59Text + "SBPCT.mp3";
   public static String mp3Text131 = GuiMusicPlayer.storezerodaymusicText + traptownText + "TF.mp3";
   public static String mp3Text132 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "MHIDR.mp3";
   public static String mp3Text133 = GuiMusicPlayer.storezerodaymusicText + vevoText + "LPB.mp3";
   public static String mp3Text134 = GuiMusicPlayer.storezerodaymusicText + GuiMusicPlayer.chillText + "CCNRS.mp3";
   public static String mp3Text135 = GuiMusicPlayer.storezerodaymusicText + ncsText + "LFTL.mp3";
   public static String mp3Text136 = GuiMusicPlayer.storezerodaymusicText + vevoText + "KYDB.mp3";
   public static double coordVal;
   public static String mp3Text137 = GuiMusicPlayer.storezerodaymusicText + vevoText + "MBB.mp3";
   public static String mp3Text138 = GuiMusicPlayer.storezerodaymusicText + vevoText + "DripTooHard.mp3";
   public static String mp3Text139 = GuiMusicPlayer.storezerodaymusicText + trapnationText + "SSBGU.mp3";
   public static String mp3Text140 = GuiMusicPlayer.storezerodaymusicText + vevoText + "LPIO2C.mp3";
   public static String mp3Text141 = GuiMusicPlayer.storezerodaymusicText + vevoText + "21SMBXF.mp3";
   public static String mp3Text142 = GuiMusicPlayer.storezerodaymusicText + vevoText + "SICKOMODE.mp3";
   public static String mp3Text143 = storezerodaymusicText + chillText + "ANRBPB.mp3";
   public static String mp3Text144 = storezerodaymusicText + g59Text + "SBA.mp3";
   public static String mp3Text145 = storezerodaymusicText + vevoText + "Sunflower.mp3";
   public static String mp3Text146 = storezerodaymusicText + trapnationText + "TCDDLMDTMR.mp3";
   public static String mp3Text147 = storezerodaymusicText + ncsText + "DKI.mp3";
   public static String mp3Text148 = storezerodaymusicText + trapnationText + "BCTLR.mp3";
   public static String mp3Text149 = storezerodaymusicText + vevoText + "LPE.mp3";
   public static ArrayList<String> entries8 = new ArrayList<>();
   private transient double infinite3;
   public static String mp3Text150 = storezerodaymusicText + vevoText + "HNON.mp3";
   public static String mp3Text151 = storezerodaymusicText + traptownText + "JMM.mp3";
   public static String mp3Text152 = storezerodaymusicText + ncsText + "PSH.mp3";
   public static String mp3Text153 = storezerodaymusicText + traptownText + "JWRDW.mp3";
   public static String mp3Text154 = storezerodaymusicText + traptownText + "JPTO.mp3";
   public static String mp3Text155 = storezerodaymusicText + ncsText + "DH.mp3";
   public static String mp3Text156 = storezerodaymusicText + traptownText + "TLBLOWEYBR.mp3";
   public static String mp3Text157 = storezerodaymusicText + vevoText + "LPNRTK.mp3";
   public static String mp3Text158 = storezerodaymusicText + trapnationText + "WF.mp3";
   public static String mp3Text159 = storezerodaymusicText + vevoText + "KCBTG.mp3";
   public static String mp3Text160 = storezerodaymusicText + vevoText + "LPBY.mp3";
   public static String mp3Text161 = storezerodaymusicText + ncsText + "EJRO.mp3";

   public void writeString(String str) throws Exception {
      AudioInputStream audioInputStream = null;
      InputStream inputStream = null;

      try {
         inputStream = new BufferedInputStream(new URL(str).openStream());
         AudioInputStream audioInputStream2 = AudioSystem.getAudioInputStream(inputStream);
         AudioFormat audioFormat = audioInputStream2.getFormat();
         AudioFormat audioFormat2 = new AudioFormat(
            Encoding.PCM_SIGNED, audioFormat.getSampleRate(), 16, audioFormat.getChannels(), audioFormat.getChannels() * 2, audioFormat.getSampleRate(), false
         );
         audioInputStream = AudioSystem.getAudioInputStream(audioFormat2, audioInputStream2);
         Info info = new Info(SourceDataLine.class, audioFormat2);
         SourceDataLine sourceDataLine = (SourceDataLine)AudioSystem.getLine(info);
         if (sourceDataLine != null) {
            sourceDataLine.open(audioFormat2);
            byte[] byteValArr = new byte[4096];
            sourceDataLine.start();

            int value;
            while ((value = audioInputStream.read(byteValArr, 0, byteValArr.length)) != -1) {
               sourceDataLine.write(byteValArr, 0, value);
            }

            sourceDataLine.drain();
            sourceDataLine.stop();
            sourceDataLine.close();
            audioInputStream.close();
         }
      } catch (Exception ex) {
      } finally {
         if (audioInputStream != null) {
            try {
               audioInputStream.close();
            } catch (IOException ioException) {
            }
         }
      }
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      
      
      
      
      
      ScaledResolution scaledRes = new ScaledResolution(this.mc);
      int value = Display.getHeight() / scaledRes.getScaledHeight();
      int value2 = Display.getWidth() / scaledRes.getScaledWidth();
      if (Float.isNaN(infinite) || Float.isInfinite(infinite)) {
         infinite = 0.0F;
      }

      if (Float.isNaN(infinite2) || Float.isInfinite(infinite2)) {
         infinite2 = 0.0F;
      }

      if (infinite > 0.0F && !hasMc) {
         double amountD = infinite;
         double amountD2 = 0.1 - infinite;
         Minecraft.getMinecraft();
         infinite = (float)(amountD + amountD2 / (3 * Minecraft.getDebugFPS() * (0.04)));
         GuiMusicEntityLiving.renderAngle4(
            Display.getWidth() / 2 - 400 * value2 / 2 + infinite,
            Display.getHeight() / 2 + 200 * value2 / 2 - infinite,
            Display.getWidth() / 2 + 400 * value2 / 2 - infinite,
            Display.getHeight() / 2 - 224 * value2 / 2 + infinite
         );
      }

      if (infinite2 > 0.0F && hasMc) {
         double amountD3 = infinite2;
         double amountD4 = 0.1 - infinite2;
         Minecraft.getMinecraft();
         infinite2 = (float)(amountD3 + amountD4 / (3 * Minecraft.getDebugFPS() * (0.04)));
         GuiMusicEntityLiving.renderAngle4(
            Display.getWidth() / 2 - 400 * value2 / 2 + 100 - infinite2,
            Display.getHeight() / 2 + 200 * value2 / 2 - 100 + infinite2,
            Display.getWidth() / 2 + 400 * value2 / 2 - 100 + infinite2,
            Display.getHeight() / 2 - 224 * value2 / 2 + 100 - infinite2
         );
      }

      if (infinite2 <= 5.0F && hasMc) {
         this.updateState();
      }

      super.drawScreen(mouseX, mouseY, partialTicks);
      processInt14(
         scaledRes.getScaledWidth() / 2 - 200,
         scaledRes.getScaledHeight() / 2 - 112,
         scaledRes.getScaledWidth() / 2 + 200,
         scaledRes.getScaledHeight() / 2 + 100,
         -15658735
      );
      processInt14(
         scaledRes.getScaledWidth() / 2 - 100,
         scaledRes.getScaledHeight() / 2 - 100,
         scaledRes.getScaledWidth() / 2 + 200,
         scaledRes.getScaledHeight() / 2 + 100,
         -1879048192
      );
      processInt14(
         scaledRes.getScaledWidth() / 2 - 200,
         scaledRes.getScaledHeight() / 2 - 100,
         scaledRes.getScaledWidth() / 2 + 200,
         scaledRes.getScaledHeight() / 2 - 112,
         -14540254
      );
      int scaledWidth = scaledRes.getScaledWidth();
      int scaledHeight = scaledRes.getScaledHeight();
      if (trapNationText.contains("Trap Nation")) {
         processInt14(scaledWidth / 2 - 200, scaledHeight / 2 - 100, scaledWidth / 2 - 100, scaledHeight / 2 - 85, -14540254);
         if (infinite == 0.0F && activeState) {
            GuiMusicEntityLiving.renderAngle4(0.0F, (float)(Display.getHeight() / 2 - 200 * value2 / 2), (float)Display.getWidth(), (float)(Display.getHeight() / 2 + 75 * value2 / 2));
         }

         double amountD5 = coordVal + this.dWheel;
         int value3 = 0;

         for (String str : entries2) {
            if (str != null && labelText4 != null && str.contains(labelText4)) {
               processDouble9(
                  scaledWidth / 2 - 100,
                  scaledHeight / 2 - 100 + value3 * 15 - this.infinite3,
                  scaledWidth / 2 + 200,
                  scaledHeight / 2 - 85 + value3 * 15 - this.infinite3,
                  -14540254
               );
            }

            FontManager.customFontRenderer15
               .resolveIndex9(
                  (str.split(":")[0] + str.split(":")[1] + str.split(":")[2]).replace(":", ""),
                  scaledRes.getScaledWidth() / 2
                        + 50
                        - FontManager.customFontRenderer15
                              .resolveIndex4((str.split(":")[0] + str.split(":")[1] + str.split(":")[2]).replace(":", ""))
                           / 2
                     + infinite
                     - (!activeState ? -100.0F + infinite2 : 0.0F),
                  scaledRes.getScaledHeight() / 2 - 96 + value3 * 15 - (float)this.infinite3,
                  -1
               );
            value3++;
         }

         processInt14(
            scaledRes.getScaledWidth() / 2 - 200,
            scaledRes.getScaledHeight() / 2 - 100,
            scaledRes.getScaledWidth() / 2 + 200,
            scaledRes.getScaledHeight() / 2 - 112,
            -14540254
         );
         if (infinite == 0.0F && infinite2 == 0.0F && activeState) {
            GuiMusicEntityLiving.renderOverlay();
         }
      }

      if (trapNationText.contains("Chill Nation")) {
         processInt14(scaledWidth / 2 - 200, scaledHeight / 2 - 85, scaledWidth / 2 - 100, scaledHeight / 2 - 70, -14540254);
         if (infinite == 0.0F && activeState) {
            GuiMusicEntityLiving.renderAngle4(0.0F, (float)(Display.getHeight() / 2 - 200 * value2 / 2), (float)Display.getWidth(), (float)(Display.getHeight() / 2 + 75 * value2 / 2));
         }

         int value4 = 0;

         for (String str2 : entries) {
            if (str2 != null && labelText4 != null && str2.contains(labelText4)) {
               processDouble9(
                  scaledWidth / 2 - 100,
                  scaledHeight / 2 - 100 + value4 * 15 - this.infinite3,
                  scaledWidth / 2 + 200,
                  scaledHeight / 2 - 85 + value4 * 15 - this.infinite3,
                  -14540254
               );
            }

            FontManager.customFontRenderer15
               .resolveIndex9(
                  (str2.split(":")[0] + str2.split(":")[1] + str2.split(":")[2]).replace(":", ""),
                  scaledRes.getScaledWidth() / 2
                        + 50
                        - FontManager.customFontRenderer15
                              .resolveIndex4((str2.split(":")[0] + str2.split(":")[1] + str2.split(":")[2]).replace(":", ""))
                           / 2
                     + infinite
                     - (!activeState ? -100.0F + infinite2 : 0.0F),
                  scaledRes.getScaledHeight() / 2 - 96 + value4 * 15 - (float)this.infinite3,
                  -1
               );
            value4++;
         }

         processInt14(
            scaledRes.getScaledWidth() / 2 - 200,
            scaledRes.getScaledHeight() / 2 - 100,
            scaledRes.getScaledWidth() / 2 + 200,
            scaledRes.getScaledHeight() / 2 - 112,
            -14540254
         );
         if (infinite == 0.0F && infinite2 == 0.0F && activeState) {
            GuiMusicEntityLiving.renderOverlay();
         }
      }

      if (trapNationText.contains("NoCopyrightSounds")) {
         processInt14(scaledWidth / 2 - 200, scaledHeight / 2 - 70, scaledWidth / 2 - 100, scaledHeight / 2 - 55, -14540254);
         if (infinite == 0.0F && activeState) {
            GuiMusicEntityLiving.renderAngle4(0.0F, (float)(Display.getHeight() / 2 - 200 * value2 / 2), (float)Display.getWidth(), (float)(Display.getHeight() / 2 + 75 * value2 / 2));
         }

         int value5 = 0;

         for (String str3 : entries3) {
            if (str3 != null && labelText4 != null && str3.contains(labelText4)) {
               processDouble9(
                  scaledWidth / 2 - 100,
                  scaledHeight / 2 - 100 + value5 * 15 - this.infinite3,
                  scaledWidth / 2 + 200,
                  scaledHeight / 2 - 85 + value5 * 15 - this.infinite3,
                  -14540254
               );
            }

            FontManager.customFontRenderer15
               .resolveIndex9(
                  (str3.split(":")[0] + str3.split(":")[1] + str3.split(":")[2]).replace(":", ""),
                  scaledRes.getScaledWidth() / 2
                        + 50
                        - FontManager.customFontRenderer15
                              .resolveIndex4((str3.split(":")[0] + str3.split(":")[1] + str3.split(":")[2]).replace(":", ""))
                           / 2
                     + infinite
                     - (!activeState ? -100.0F + infinite2 : 0.0F),
                  scaledRes.getScaledHeight() / 2 - 96 + value5 * 15 - (float)this.infinite3,
                  -1
               );
            value5++;
         }

         processInt14(
            scaledRes.getScaledWidth() / 2 - 200,
            scaledRes.getScaledHeight() / 2 - 100,
            scaledRes.getScaledWidth() / 2 + 200,
            scaledRes.getScaledHeight() / 2 - 112,
            -14540254
         );
         if (infinite == 0.0F && infinite2 == 0.0F && activeState) {
            GuiMusicEntityLiving.renderOverlay();
         }
      }

      if (trapNationText.contains("Trap Town")) {
         processInt14(scaledWidth / 2 - 200, scaledHeight / 2 - 55, scaledWidth / 2 - 100, scaledHeight / 2 - 40, -14540254);
         if (infinite == 0.0F && activeState) {
            GuiMusicEntityLiving.renderAngle4(0.0F, (float)(Display.getHeight() / 2 - 200 * value2 / 2), (float)Display.getWidth(), (float)(Display.getHeight() / 2 + 75 * value2 / 2));
         }

         int value6 = 0;

         for (String str4 : entries6) {
            if (str4 != null && labelText4 != null && str4.contains(labelText4)) {
               processDouble9(
                  scaledWidth / 2 - 100,
                  scaledHeight / 2 - 100 + value6 * 15 - this.infinite3,
                  scaledWidth / 2 + 200,
                  scaledHeight / 2 - 85 + value6 * 15 - this.infinite3,
                  -14540254
               );
            }

            FontManager.customFontRenderer15
               .resolveIndex9(
                  (str4.split(":")[0] + str4.split(":")[1] + str4.split(":")[2]).replace(":", ""),
                  scaledRes.getScaledWidth() / 2
                        + 50
                        - FontManager.customFontRenderer15
                              .resolveIndex4((str4.split(":")[0] + str4.split(":")[1] + str4.split(":")[2]).replace(":", ""))
                           / 2
                     + infinite
                     - (!activeState ? -100.0F + infinite2 : 0.0F),
                  scaledRes.getScaledHeight() / 2 - 96 + value6 * 15 - (float)this.infinite3,
                  -1
               );
            value6++;
         }

         processInt14(
            scaledRes.getScaledWidth() / 2 - 200,
            scaledRes.getScaledHeight() / 2 - 100,
            scaledRes.getScaledWidth() / 2 + 200,
            scaledRes.getScaledHeight() / 2 - 112,
            -14540254
         );
         if (infinite == 0.0F && infinite2 == 0.0F && activeState) {
            GuiMusicEntityLiving.renderOverlay();
         }
      }

      if (trapNationText.contains("Vevo")) {
         processInt14(scaledWidth / 2 - 200, scaledHeight / 2 - 40, scaledWidth / 2 - 100, scaledHeight / 2 - 25, -14540254);
         if (infinite == 0.0F && activeState) {
            GuiMusicEntityLiving.renderAngle4(0.0F, (float)(Display.getHeight() / 2 - 200 * value2 / 2), (float)Display.getWidth(), (float)(Display.getHeight() / 2 + 75 * value2 / 2));
         }

         int value7 = 0;

         for (String str5 : entries7) {
            if (str5 != null && labelText4 != null && str5.contains(labelText4)) {
               processDouble9(
                  scaledWidth / 2 - 100,
                  scaledHeight / 2 - 100 + value7 * 15 - this.infinite3,
                  scaledWidth / 2 + 200,
                  scaledHeight / 2 - 85 + value7 * 15 - this.infinite3,
                  -14540254
               );
            }

            FontManager.customFontRenderer15
               .resolveIndex9(
                  (str5.split(":")[0] + str5.split(":")[1] + str5.split(":")[2]).replace(":", ""),
                  scaledRes.getScaledWidth() / 2
                        + 50
                        - FontManager.customFontRenderer15
                              .resolveIndex4((str5.split(":")[0] + str5.split(":")[1] + str5.split(":")[2]).replace(":", ""))
                           / 2
                     + infinite
                     - (!activeState ? -100.0F + infinite2 : 0.0F),
                  scaledRes.getScaledHeight() / 2 - 96 + value7 * 15 - (float)this.infinite3,
                  -1
               );
            value7++;
         }

         processInt14(
            scaledRes.getScaledWidth() / 2 - 200,
            scaledRes.getScaledHeight() / 2 - 100,
            scaledRes.getScaledWidth() / 2 + 200,
            scaledRes.getScaledHeight() / 2 - 112,
            -14540254
         );
         if (infinite == 0.0F && infinite2 == 0.0F && activeState) {
            GuiMusicEntityLiving.renderOverlay();
         }
      }

      if (trapNationText.contains("G*59 Records")) {
         processInt14(scaledWidth / 2 - 200, scaledHeight / 2 - 25, scaledWidth / 2 - 100, scaledHeight / 2 - 10, -14540254);
         if (infinite == 0.0F && activeState) {
            GuiMusicEntityLiving.renderAngle4(0.0F, (float)(Display.getHeight() / 2 - 200 * value2 / 2), (float)Display.getWidth(), (float)(Display.getHeight() / 2 + 75 * value2 / 2));
         }

         int value8 = 0;

         for (String str6 : entries8) {
            if (str6 != null && labelText4 != null && str6.contains(labelText4)) {
               processDouble9(
                  scaledWidth / 2 - 100,
                  scaledHeight / 2 - 100 + value8 * 15 - this.infinite3,
                  scaledWidth / 2 + 200,
                  scaledHeight / 2 - 85 + value8 * 15 - this.infinite3,
                  -14540254
               );
            }

            FontManager.customFontRenderer15
               .resolveIndex9(
                  (str6.split(":")[0] + str6.split(":")[1] + str6.split(":")[2]).replace(":", ""),
                  scaledRes.getScaledWidth() / 2
                        + 50
                        - FontManager.customFontRenderer15
                              .resolveIndex4((str6.split(":")[0] + str6.split(":")[1] + str6.split(":")[2]).replace(":", ""))
                           / 2
                     + infinite
                     - (!activeState ? -100.0F + infinite2 : 0.0F),
                  scaledRes.getScaledHeight() / 2 - 96 + value8 * 15 - (float)this.infinite3,
                  -1
               );
            value8++;
         }

         processInt14(
            scaledRes.getScaledWidth() / 2 - 200,
            scaledRes.getScaledHeight() / 2 - 100,
            scaledRes.getScaledWidth() / 2 + 200,
            scaledRes.getScaledHeight() / 2 - 112,
            -14540254
         );
         if (infinite == 0.0F && infinite2 == 0.0F && activeState) {
            GuiMusicEntityLiving.renderOverlay();
         }
      }

      int value9 = 0;

      for (String str7 : entries4) {
         if (str7.contains("Channel")) {
            FontManager.customFontRenderer15
               .resolveIndex9(
                  str7.split(":")[1],
                  scaledRes.getScaledWidth() / 2 - 196 - infinite + (!activeState ? -100.0F + infinite2 : 0.0F),
                  scaledRes.getScaledHeight() / 2 - 96 + value9 * 15,
                  -1
               );
         }

         value9++;
      }

      FontManager.customFontRenderer15.resolveIndex9("ZeroDay Music", scaledRes.getScaledWidth() / 2 - 196, scaledRes.getScaledHeight() / 2 - 110, -1);
      FontManager.customFontRenderer15
         .resolveIndex9(
            trapNationText,
            scaledRes.getScaledWidth() / 2 + 50 - FontManager.customFontRenderer15.resolveIndex4(trapNationText) / 2,
            scaledRes.getScaledHeight() / 2 - 110,
            -1
         );
      GlStateManager.enableBlend();
      GlStateManager.blendFunc(770, 771);
      String replace = trapNationText.replace(" ", "");
      GlStateManager.disableAlpha();
      this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/" + (replace.contains("*") ? "G59Records" : replace) + ".png"));
      Gui.processDouble10(
         scaledRes.getScaledWidth() / 2 - 200,
         scaledRes.getScaledHeight() / 2 - 100 + infinite - (!activeState ? -100.0F + infinite2 : 0.0F),
         400.0,
         200.0,
         400.0,
         200.0,
         400.0,
         200.0
      );
      if (!GuiMusicGuiMusic.activeState) {
         if (GuiMusicGuiMusic.activeState3) {
            this.mc
               .getTextureManager()
               .bindTexture(
                  new ResourceLocation(
                     mouseX >= scaledWidth / 2 - 60 && mouseY >= scaledHeight / 2 + 40 && mouseX <= scaledWidth / 2 - 40 && mouseY <= scaledHeight / 2 + 60
                        ? "ZeroDay/playhover.png"
                        : "ZeroDay/play.png"
                  )
               );
         } else {
            this.mc
               .getTextureManager()
               .bindTexture(
                  new ResourceLocation(
                     mouseX >= scaledWidth / 2 - 60 && mouseY >= scaledHeight / 2 + 40 && mouseX <= scaledWidth / 2 - 40 && mouseY <= scaledHeight / 2 + 60
                        ? "ZeroDay/pausehover.png"
                        : "ZeroDay/pause.png"
                  )
               );
         }

         Gui.processDouble10(
            scaledWidth / 2 - 60,
            scaledHeight / 2
               + (!trapNationText.contains("Trap Nation") && !trapNationText.contains("Chill Nation") ? 42.0 : 41.5)
               + infinite
               - (!activeState ? -100.0F + infinite2 : 0.0F),
            20.0,
            20.0,
            20.0,
            20.0,
            20.0,
            20.0
         );
         this.mc
            .getTextureManager()
            .bindTexture(
               new ResourceLocation(
                  mouseX >= scaledWidth / 2 - 90 && mouseY >= scaledHeight / 2 + 40 && mouseX <= scaledWidth / 2 - 70 && mouseY <= scaledHeight / 2 + 60
                     ? "ZeroDay/stophover.png"
                     : "ZeroDay/stop.png"
               )
            );
         Gui.processDouble10(
            scaledWidth / 2 - 85,
            scaledHeight / 2
               + (!trapNationText.contains("Trap Nation") && !trapNationText.contains("Chill Nation") ? 42.0 : 41.5)
               + infinite
               - (!activeState ? -100.0F + infinite2 : 0.0F),
            20.0,
            20.0,
            20.0,
            20.0,
            20.0,
            20.0
         );
      }

      this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/volume.png"));
      Gui.processDouble10(
         scaledWidth / 2 + 170,
         scaledHeight / 2 + 57 + infinite - (!activeState ? -100.0F + infinite2 : 0.0F),
         20.0,
         20.0,
         20.0,
         20.0,
         20.0,
         20.0
      );
      GlStateManager.enableAlpha();
      if (mouseX >= scaledWidth / 2 - 90 && mouseY >= scaledHeight / 2 + 40 && mouseX <= scaledWidth / 2 - 70) {
         int value10 = scaledHeight / 2;
      }

      GlStateManager.disableBlend();
      if (this.hasTrapNationText) {
         this.scaledHeight = scaledRes.getScaledHeight() / 2 + 50 - mouseY + 50;
      }

      this.scaledHeight = Math.min(
         Math.max(0.0F, this.scaledHeight),
         67.0F + (float)(!trapNationText.equalsIgnoreCase("Trap Nation") && !trapNationText.equalsIgnoreCase("Chill Nation") ? 0.5 : (-0.5))
      );
      float amountF = 0.014925373F * this.scaledHeight * 100.0F;
      GuiMusicGuiMusic.updateAngle(amountF);
      Gui.processDouble9(
         scaledRes.getScaledWidth() / 2 + 200 - 8,
         scaledRes.getScaledHeight() / 2 + 100 - this.scaledHeight,
         scaledRes.getScaledWidth() / 2 + 200,
         scaledRes.getScaledHeight() / 2 + (!trapNationText.equalsIgnoreCase("Trap Nation") && !trapNationText.equalsIgnoreCase("Chill Nation") ? 32.5 : 33.5),
         Integer.MIN_VALUE
      );
      Gui.processDouble9(
         scaledRes.getScaledWidth() / 2 + 200 - 8,
         scaledRes.getScaledHeight() / 2 + 100 - this.scaledHeight,
         scaledRes.getScaledWidth() / 2 + 200,
         scaledRes.getScaledHeight() / 2 + 100,
         -855638017
      );
      if (GuiMusicGuiMusic.hasGuiMusicHttpPipeline) {
         this.guiMusicHttpPipeline = GuiMusicGuiMusic.guiMusicHttpPipeline.getIndex();
      }

      String str8 = "0:00";
      String str9 = labelText4;
      String str10 = labelText;
      float amountF2 = 1.0F
         / (Integer.valueOf(labelText3.split(":")[0]) * 60 + Integer.valueOf(labelText3.split(":")[1]))
         * (float)(this.guiMusicHttpPipeline + 1L);
      if (this.guiMusicHttpPipeline >= 3600000L) {
         String str11 = "%2d:%02d:%02d";
         str8 = String.format(
            str11,
            TimeUnit.MILLISECONDS.toHours(this.guiMusicHttpPipeline),
            TimeUnit.MILLISECONDS.toMinutes(this.guiMusicHttpPipeline) % TimeUnit.HOURS.toMinutes(1L),
            TimeUnit.MILLISECONDS.toSeconds(this.guiMusicHttpPipeline) % TimeUnit.MINUTES.toSeconds(1L)
         );
      } else if (this.guiMusicHttpPipeline >= 60000L) {
         String str12 = "%2d:%02d";
         str8 = String.format(
            str12,
            TimeUnit.MILLISECONDS.toMinutes(this.guiMusicHttpPipeline) % TimeUnit.HOURS.toMinutes(1L),
            TimeUnit.MILLISECONDS.toSeconds(this.guiMusicHttpPipeline) % TimeUnit.MINUTES.toSeconds(1L)
         );
      } else if (this.guiMusicHttpPipeline >= 1000L) {
         String str13 = "0:%02d";
         str8 = String.format(str13, TimeUnit.MILLISECONDS.toSeconds(this.guiMusicHttpPipeline) % TimeUnit.MINUTES.toSeconds(1L));
      }

      int value11 = 250 / 1;
      if (GuiMusicGuiMusic.activeState3 || GuiMusicGuiMusic.hasGuiMusicHttpPipeline) {
         processInt14(
            scaledRes.getScaledWidth() / 2 - 100,
            scaledRes.getScaledHeight() / 2 + 98,
            scaledRes.getScaledWidth() / 2 + 100,
            scaledRes.getScaledHeight() / 2 + 100,
            -1862270977
         );
         processDouble9(
            scaledRes.getScaledWidth() / 2 - 100,
            scaledRes.getScaledHeight() / 2 + 98,
            scaledRes.getScaledWidth() / 2 - 100 + amountF2 / 5.0F,
            scaledRes.getScaledHeight() / 2 + 100,
            -1
         );
         FontManager.customFontRenderer15
            .resolveIndex9(
               str9,
               scaledRes.getScaledWidth() / 2 - 196,
               scaledRes.getScaledHeight() / 2 + 65 + infinite - (!activeState ? -100.0F + infinite2 : 0.0F),
               -1
            );
         FontManager.customFontRenderer15
            .resolveIndex9(
               str10,
               scaledRes.getScaledWidth() / 2 - 196,
               scaledRes.getScaledHeight() / 2 + 75 + infinite - (!activeState ? -100.0F + infinite2 : 0.0F),
               -1
            );
         FontManager.customFontRenderer15
            .resolveIndex9(
               str8,
               scaledRes.getScaledWidth() / 2 - 100,
               scaledRes.getScaledHeight() / 2 + 89 + infinite - (!activeState ? -100.0F + infinite2 : 0.0F),
               -1
            );
         FontManager.customFontRenderer15
            .resolveIndex9(
               labelText3,
               scaledRes.getScaledWidth() / 2 + 99 - FontManager.customFontRenderer15.resolveIndex4(labelText3),
               scaledRes.getScaledHeight() / 2 + 89 + infinite - (!activeState ? -100.0F + infinite2 : 0.0F),
               -1
            );
      }

      GuiMusicEntityLiving.renderOverlay();
      if (Double.isNaN(this.infinite3) || Double.isInfinite(this.infinite3)) {
         this.infinite3 = 0.0;
      }

      if (this.infinite3 < this.dWheel) {
         double infinite3 = this.infinite3;
         double amountD6 = this.dWheel - this.infinite3;
         Minecraft.getMinecraft();
         this.infinite3 = infinite3 + amountD6 / (3 * Minecraft.getDebugFPS() * (0.04));
      }

      if (this.infinite3 > this.dWheel) {
         double infinite4 = this.infinite3;
         double amountD7 = this.dWheel - this.infinite3;
         Minecraft.getMinecraft();
         this.infinite3 = infinite4 + amountD7 / (3 * Minecraft.getDebugFPS() * (0.04));
      }

      double amountD8 = 15.0 - this.dWheel;
      if (Mouse.hasWheel() && this.canAcceptIndex(mouseX, mouseY)) {
         int dWheel = Mouse.getDWheel();
         if (dWheel < 0) {
            this.dWheel += 15.0;
            if (this.dWheel < 0.0) {
               this.dWheel = 0.0;
            }
         } else if (dWheel > 0) {
            this.dWheel -= 15.0;
            if (this.dWheel < 0.0) {
               this.dWheel = 0.0;
            }
         }
      }

      if (this.canAcceptIndex(mouseX, mouseY)) {
         if (Keyboard.isKeyDown(200)) {
            this.dWheel -= 0.5;
            if (this.dWheel < 0.0) {
               this.dWheel = 0.0;
            }
         } else if (Keyboard.isKeyDown(208)) {
            this.dWheel += 0.5;
            if (this.dWheel < 0.0) {
               this.dWheel = 0.0;
            }
         }
      }
   }

   private boolean canAcceptIndex(int value, int value2) {
      ScaledResolution scaledRes2 = new ScaledResolution(this.mc);
      return value >= scaledRes2.getScaledWidth() / 2 - 100
         && value2 >= scaledRes2.getScaledHeight() / 2 - 100
         && value <= scaledRes2.getScaledWidth() / 2 + 200
         && value2 <= scaledRes2.getScaledHeight() / 2 + 30
         && value >= 0
         && value <= this.width
         && value2 <= this.height - 50;
   }

   @Override
   public void initGui() {
      
      infinite = 100.0F;
      infinite2 = 0.0F;
      activeState = true;
      if (((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).hudBlurSetting.isEnabled()
         && OpenGlHelper.shadersSupported
         && this.mc.getRenderViewEntity() instanceof EntityPlayer) {
         if (this.mc.entityRenderer.theShaderGroup != null) {
            this.mc.entityRenderer.theShaderGroup.deleteShaderGroup();
         }

         this.mc.entityRenderer.loadShader(EntityRenderer.shaderResourceLocations[18]);
      }
   }

   public String transformString(String str, List<String> list) {
        try {
            int value = 0;
            for (String str2 : list) {
                if (!str2.equals(str)) continue;
                value = list.indexOf(str) + 1;
                break;
            }
            if (value != 0 && value <= list.size() && list.get(value) != null) {
                return list.get(value);
            }
            return null;
        }
        catch (Exception exception) {
            return null;
        }
    }

   @Override
   public void onGuiClosed() {
      this.mc.entityRenderer.theShaderGroup = null;
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   public void handleDistance(double amountD, String str) {
      
      
      
      trapNationText2 = (str.split(":")[0] + str.split(":")[1] + str.split(":")[2]).replace(":", "");
      labelText4 = str.split(":")[2];
      labelText = str.split(":")[0];
      labelText3 = str.split(":")[3] + ":" + str.split(":")[4];
      coordVal = amountD;
      GuiZeroCustomUtil.handleString("Now Playing", trapNationText2, 2000L, GuiZeroModeType.MUSIC);
      if (trapNationText2.equalsIgnoreCase("Abstract - Neverland (ft. Ruth B) (Prod. Blulake)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text143);
         } catch (Exception ex2) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Big Gigantic - The Little Things (Kasbo remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text79);
         } catch (Exception ex3) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Blackbear - Califormula (Tarro Remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text88);
         } catch (Exception ex4) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Blackbear - Girls Like U (Tarro Remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text100);
         } catch (Exception ex5) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Blackbear - Idfc (Tarro Remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text80);
         } catch (Exception ex6) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Break - Sometimes (Ft. Hilton)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text125);
         } catch (Exception ex7) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Cheat Codes & Nicky Romero - Sober")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text134);
         } catch (Exception ex8) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Deep Chills - Lighthearted")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text75);
         } catch (Exception ex9) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Eljay - No Pressure")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text37);
         } catch (Exception ex10) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("G-Eazy & Bebe Rexha - Me, Myself & I (No Sleep Remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text31);
         } catch (Exception ex11) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("gnash - i hate u, i love u (ft. olivia o'brien)(BAYNK Remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text129);
         } catch (Exception ex12) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("MaLuca - The One")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text105);
         } catch (Exception ex13) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Mike Posner - I Took A Pill In Ibiza (SeeB Remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text95);
         } catch (Exception ex14) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("No Sleep - Born To Lose (ft. Gia Koka)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text43);
         } catch (Exception ex15) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Quinn XCII - FFYL (Tarro Remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text26);
         } catch (Exception ex16) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Skrux - You & Me")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text8);
         } catch (Exception ex17) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Stephen - Crossfire")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text126);
         } catch (Exception ex18) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Subtact - Falling")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text38);
         } catch (Exception ex19) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("The Chainsmokers & Halsey - Closer (R3hab Remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text44);
         } catch (Exception ex20) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Timeflies - Raincoat (feat. Shy Martin)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text98);
         } catch (Exception ex21) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Twenty One Pilots - Ride (Unlike Pluto remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text77);
         } catch (Exception ex22) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Witt Lowry - Let Me Know (feat. Tori Solkowski)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text54);
         } catch (Exception ex23) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Zayn - Pillowtalk (No Sleep Remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text60);
         } catch (Exception ex24) {
         }
      }
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      if (keyCode == 1 && activeState) {
         infinite2 = 100.0F;
         hasMc = true;
         activeState = false;
      }

      if (keyCode == ZeroDayClient.resolveModule("Music").getKeyBind() && activeState) {
         infinite2 = 100.0F;
         hasMc = true;
         activeState = false;
      }
   }

   public void updateState() {
      
      
      this.mc.displayGuiScreen(null);
      hasMc = false;
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      this.hasTrapNationText = false;
   }

   private boolean canAcceptIndex2(int value, int value2, double amountD) {
      ScaledResolution scaledRes3 = new ScaledResolution(this.mc);
      return value >= scaledRes3.getScaledWidth() / 2 - 100
         && value2 >= scaledRes3.getScaledHeight() / 2 - 102 + amountD - (14.0)
         && value <= scaledRes3.getScaledWidth() / 2 + 200
         && value2 <= scaledRes3.getScaledHeight() / 2 - 102 + amountD + (0.0)
         && value >= 0
         && value <= this.width
         && value2 <= this.height - 50;
   }

   public void updateState2() {
      
      if (((Music)ZeroDayClient.resolveModule("Music")).autoPlaySetting.isEnabled()) {
         new Thread(new GuiMusicPlayer$1(this)).start();
      }
   }

   public void handleDistance2(double amountD, String str) {
      
      
      
      trapNationText2 = (str.split(":")[0] + str.split(":")[1] + str.split(":")[2]).replace(":", "");
      labelText4 = str.split(":")[2];
      labelText = str.split(":")[0];
      labelText3 = str.split(":")[3] + ":" + str.split(":")[4];
      coordVal = amountD;
      GuiZeroCustomUtil.handleString("Now Playing", trapNationText2, 2000L, GuiZeroModeType.MUSIC);
      if (trapNationText2.equalsIgnoreCase("Whethan - Savage (feat. Flux Pavilion & MAX)")) {
         GuiMusicGuiMusic.updateString2(mp3Text62);
      }

      if (trapNationText2.equalsIgnoreCase("MAX - Home (it's different Remix)")) {
         GuiMusicGuiMusic.updateString2(mp3Text132);
      }

      if (trapNationText2.equalsIgnoreCase("MAX - 10 Victoria's Secret Models (Whethan Remix)")) {
         GuiMusicGuiMusic.updateString2(mp3Text121);
      }

      if (trapNationText2.equalsIgnoreCase("Zara Larsson - Never Forget You (Price & Takis Remix)")) {
         GuiMusicGuiMusic.updateString2(mp3Text29);
      }

      if (trapNationText2.equalsIgnoreCase("Wizard - Sixth Birthday (Dont Flop)")) {
         GuiMusicGuiMusic.updateString2(mp3Text74);
      }

      if (trapNationText2.equalsIgnoreCase("Twenty One Pilots - Stressed Out (Tomsize Remix)")) {
         GuiMusicGuiMusic.updateString2(mp3Text73);
      }

      if (trapNationText2.equalsIgnoreCase("The Chainsmokers ft. Daya - Don't Let Me Down (T-Mass Remix)")) {
         GuiMusicGuiMusic.updateString2(mp3Text146);
         if (trapNationText2.equalsIgnoreCase("Sloth Syndrome & Brevis - Give U")) {
            try {
               GuiMusicGuiMusic.updateString2(mp3Text139);
            } catch (Exception ex25) {
            }
         }

         if (trapNationText2.equalsIgnoreCase("San Holo - We Rise")) {
            try {
               GuiMusicGuiMusic.updateString2(mp3Text89);
            } catch (Exception ex26) {
            }
         }

         if (trapNationText2.equalsIgnoreCase("Pluto x ye. - Breath")) {
            try {
               GuiMusicGuiMusic.updateString2(mp3Text115);
            } catch (Exception ex27) {
            }
         }

         if (trapNationText2.equalsIgnoreCase("Playmen - Stand By Me Now (Gioni Remix)")) {
            try {
               GuiMusicGuiMusic.updateString2(mp3Text92);
            } catch (Exception ex28) {
            }
         }

         if (trapNationText2.equalsIgnoreCase("Paris Blohm - Left Behinds ft. Taylr Renee (Gioni Remix)")) {
            try {
               GuiMusicGuiMusic.updateString2(mp3Text122);
            } catch (Exception ex29) {
            }
         }

         if (trapNationText2.equalsIgnoreCase("Major Lazer feat. Wild Belle - Be Together (Gioni Remix)")) {
            try {
               GuiMusicGuiMusic.updateString2(mp3Text5);
            } catch (Exception ex30) {
            }
         }

         if (trapNationText2.equalsIgnoreCase("it's different - Pokemon \u00ef\u00bf\u00bd (feat. Broderick Jones)")) {
            try {
               GuiMusicGuiMusic.updateString2(mp3Text78);
            } catch (Exception ex31) {
            }
         }

         if (trapNationText2.equalsIgnoreCase("Galantis - Runaway (U & I) (Gioni Remix)")) {
            try {
               GuiMusicGuiMusic.updateString2(mp3Text58);
            } catch (Exception ex32) {
            }
         }

         if (trapNationText2.equalsIgnoreCase("Drake - Hotline Bling Cover (Wildfellaz & Arman Cekin Remix)")) {
            try {
               GuiMusicGuiMusic.updateString2(mp3Text114);
            } catch (Exception ex33) {
            }
         }

         if (trapNationText2.equalsIgnoreCase("Dr. Dre - The Next Episode (San Holo Remix)")) {
            try {
               GuiMusicGuiMusic.updateString2(mp3Text99);
            } catch (Exception ex34) {
            }
         }

         if (trapNationText2.equalsIgnoreCase("Black Coast - TRNDSTTR (Lucian Remix)")) {
            try {
               GuiMusicGuiMusic.updateString2(mp3Text148);
            } catch (Exception ex35) {
            }
         }

         if (trapNationText2.equalsIgnoreCase("Arman Cekin - California Dreaming (feat. Paul Rey)")) {
            try {
               GuiMusicGuiMusic.updateString2(mp3Text101);
            } catch (Exception ex36) {
            }
         }

         if (trapNationText2.equalsIgnoreCase("Alessia Cara - Here (Lucian Remix)")) {
            try {
               GuiMusicGuiMusic.updateString2(mp3Text56);
            } catch (Exception ex37) {
            }
         }

         if (trapNationText2.equalsIgnoreCase("Jordan Comolli & Killercats - I DO")) {
            try {
               GuiMusicGuiMusic.updateString2(mp3Text104);
            } catch (Exception ex38) {
            }
         }

         if (trapNationText2.equalsIgnoreCase("Wizard - Forgive")) {
            try {
               GuiMusicGuiMusic.updateString2(mp3Text158);
            } catch (Exception ex39) {
            }
         }
      }
   }

   public GuiMusicPlayer() {
      super();
      
      this.offsetPx2 = 5;
      this.offsetPx3 = 5;
      this.expanded = true;
      this.scaledHeight = 66.5F;

      try {
         URL urL2 = new URL(storezerodaymusicText + "channels.txt");
         new ArrayList();
         HttpsURLConnection httpsURLConnection = (HttpsURLConnection)urL2.openConnection();
         httpsURLConnection.addRequestProperty(HttpPipelineExtClient.userAgent, HttpPipelineExtClient.nameText);
         BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
         entries4.clear();

         String readLine;
         while ((readLine = bufferedReader.readLine()) != null) {
            entries4.add(readLine);
         }
      } catch (Exception ex40) {
      }

      entries2.add("Whethan: - :Savage (feat. Flux Pavilion & MAX):3:25");
      entries2.add("MAX: - :Home (it's different Remix):3:40");
      entries2.add("MAX: - :10 Victoria's Secret Models (Whethan Remix):3:37");
      entries2.add("Zara Larsson: - :Never Forget You (Price & Takis Remix):4:15");
      entries2.add("Wizard: - :Sixth Birthday (Dont Flop):2:50");
      entries2.add("Twenty One Pilots: - :Stressed Out (Tomsize Remix):3:44");
      entries2.add("The Chainsmokers ft. Daya: - :Don't Let Me Down (T-Mass Remix):3:27");
      entries2.add("Sloth Syndrome & Brevis: - :Give U:3:19");
      entries2.add("San Holo: - :We Rise:4:26");
      entries2.add("Pluto x ye.: - :Breath:3:21");
      entries2.add("Playmen: - :Stand By Me Now (Gioni Remix):3:09");
      entries2.add("Paris Blohm: - :Left Behinds ft. Taylr Renee (Gioni Remix):4:26");
      entries2.add("Major Lazer feat. Wild Belle: - :Be Together (Gioni Remix):3:37");
      entries2.add("it's different: - :Pokemon \u00ef\u00bf\u00bd (feat. Broderick Jones):3:13");
      entries2.add("Galantis: - :Runaway (U & I) (Gioni Remix):3:15");
      entries2.add("Drake: - :Hotline Bling Cover (Wildfellaz & Arman Cekin Remix):3:35");
      entries2.add("Dr. Dre: - :The Next Episode (San Holo Remix):4:00");
      entries2.add("Black Coast: - :TRNDSTTR (Lucian Remix):3:00");
      entries2.add("Arman Cekin: - :California Dreaming (feat. Paul Rey):3:06");
      entries2.add("Alessia Cara: - :Here (Lucian Remix):3:27");
      entries2.add("Jordan Comolli & Killercats: - :I DO:3:12");
      entries2.add("Wizard: - :Forgive:2:57");
      entries.add("Abstract: - :Neverland (ft. Ruth B) (Prod. Blulake):5:11");
      entries.add("Big Gigantic: - :The Little Things (Kasbo remix):3:04");
      entries.add("Blackbear: - :Califormula (Tarro Remix):3:10");
      entries.add("Blackbear: - :Girls Like U (Tarro Remix):3:01");
      entries.add("Blackbear: - :Idfc (Tarro Remix):4:09");
      entries.add("Break: - :Sometimes (Ft. Hilton):3:44");
      entries.add("Cheat Codes & Nicky Romero: - :Sober:2:43");
      entries.add("Deep Chills: - :Lighthearted:3:58");
      entries.add("Eljay: - :No Pressure:3:15");
      entries.add("G-Eazy & Bebe Rexha: - :Me, Myself & I (No Sleep Remix):4:00");
      entries.add("gnash: - :i hate u, i love u (ft. olivia o'brien)(BAYNK Remix):3:38");
      entries.add("MaLuca: - :The One:3:38");
      entries.add("Mike Posner: - :I Took A Pill In Ibiza (SeeB Remix):3:19");
      entries.add("No Sleep: - :Born To Lose (ft. Gia Koka):3:13");
      entries.add("Quinn XCII: - :FFYL (Tarro Remix):3:16");
      entries.add("Skrux: - :You & Me:4:11");
      entries.add("Stephen: - :Crossfire:4:30");
      entries.add("Subtact: - :Falling:4:57");
      entries.add("The Chainsmokers & Halsey: - :Closer (R3hab Remix):2:40");
      entries.add("Timeflies: - :Raincoat (feat. Shy Martin):3:37");
      entries.add("Twenty One Pilots: - :Ride (Unlike Pluto remix):3:16");
      entries.add("Witt Lowry: - :Let Me Know (feat. Tori Solkowski):4:16");
      entries.add("Zayn: - :Pillowtalk (No Sleep Remix):4:44");
      entries6.add("MUST DIE!: - :Imprint (Chocolate Puma Remix):2:21");
      entries6.add("Borgore & Caked Up: - :Tomahawk:4:15");
      entries6.add("Bryson Tiller: - :Self Righteous:4:01");
      entries6.add("D\u00ef\u00bf\u00bdKAY x Oceans: - :Blow Up:3:40");
      entries6.add("DJ Snake: - :Propaganda (Avila & JVO Remix):3:25");
      entries6.add("Dubscribe: - :Gunfinger:4:10");
      entries6.add("Duelle: - :Bang Bang:2:29");
      entries6.add("Face Lift x Palm Springs x RXID: - :OG:3:11");
      entries6.add("Hydraulix x Oski: - :Let's Play (Dreamer Remix):2:43");
      entries6.add("JAEGER & Meric: - :Mammoth:2:39");
      entries6.add("Jason Derulo: - :Wiggle (Onderkoffer Remix):3:55");
      entries6.add("Jayceeoh & Woogie: - :Rap Don't Work:3:19");
      entries6.add("JayKode x Party Thieves: - :Origin:4:52");
      entries6.add("Steal This x Andy Alent: - :Roll:3:03");
      entries6.add("Surce: - :Bring It On:4:24");
      entries6.add("TERRA BLVCK: - :KTFB:2:37");
      entries6.add("THIRTYRACK & Carnage: - :Xan Man (Lit Lords Edition):3:00");
      entries6.add("Tory Lanez: - :B.L.O.W. (E.Y. Beats Remix):5:04");
      entries6.add("Tyraz: - :Flames:4:14");
      entries6.add("Vinz Kante: - :Rocknrollz:4:12");
      entries6.add("Wiz Khalifa Ft. Travis Scott: - :Bake Sale (Tempest x Kompany Remix):3:31");
      entries6.add("ZwiReK: - :Haram:3:49");
      entries3.add("Anikdote: - :Life Is Over:3:49");
      entries3.add("Ash O'Connor: - :Vibe:2:49");
      entries3.add("Cartoon: - :On & On (feat. Daniel Levi):3:28");
      entries3.add("DEAF KEV: - :Invincible:4:33");
      entries3.add("Desmeon: - :Hellcat:3:46");
      entries3.add("Different Heaven: - :Nekozilla:2:46");
      entries3.add("Different Heaven & EH!DE: - :My Heart:4:27");
      entries3.add("Electric Joy Ride: - :Origin:4:28");
      entries3.add("Elektronomia: - :Energy:3:18");
      entries3.add("Fransis Derelle: - :Fly (feat. Parker Pohill):3:23");
      entries3.add("Itro x Valcos: - :Starbound:3:25");
      entries3.add("IZECOLD: - :Close (feat. Molly Ann):4:42");
      entries3.add("JPB: - :Defeat The Night (feat. Ashley Apollodor):4:14");
      entries3.add("Killercats: - :Tell Me (feat. Alex Skrindo):3:03");
      entries3.add("Laszlo: - :Fall To Light:3:02");
      entries3.add("NAIMA: - :Let Me See You:2:40");
      entries3.add("Phantom Sage: - :Crystal Clouds:4:18");
      entries3.add("Phantom Sage: - :Hollow:3:47");
      entries3.add("Ship Wrek & Zookeepers: - :Ark:2:59");
      entries3.add("Syn Cole: - :Feel Good:3:02");
      entries3.add("Zaza: - :Be Together:3:34");
      entries3.add("Krys Talk: - :Fly Away:4:45");
      entries7.add("Amin\u00ef\u00bf\u00bd: - :BLACKJACK:3:16");
      entries7.add("Blueface: - :Bleed It:2:26");
      entries7.add("Blueface: - :Respect My Crypn:2:21");
      entries7.add("Blueface x YG: - :Thotiana (Remix):3:46");
      entries7.add("Lil Baby: - :Drip Too Hard ft. Gunna:2:27");
      entries7.add("Ski Mask: - :Foot Fungus:2:10");
      entries7.add("Flipp Dinero: - :Leave Me Alone:3:16");
      entries7.add("Lil Mosey: - :Kamikaze:2:19");
      entries7.add("Lil Mosey, BlocBoy JB: - :Yoppa:2:44");
      entries7.add("Lil Wayne: - :Dont Cry ft. XXXTENTACION:4:12");
      entries7.add("Lil Mosey: - :Noticed:2:45");
      entries7.add("Ski Mask: - :Nuketown:2:47");
      entries7.add("Post Malone, Swae Lee: - :Sunflower:2:42");
      entries7.add("Quadeca x Dax: - :War!:2:44");
      entries7.add("Sheck Wes: - :Mo Bamba:3:06");
      entries7.add("Travis Scott: - :SICKO MODE ft. Drake:5:24");
      entries7.add("XXXTENTACION x Lil Pump: - :Arms Around You:3:06");
      entries7.add("Ayo & Teo: - :Rolex:4:02");
      entries7.add("DNCE: - :Cake By The Ocean:3:38");
      entries7.add("Halsey: - :Now Or Never:3:34");
      entries7.add("Imagine Dragons: - :Believer:3:22");
      entries7.add("Lil Pump: - :Elementary:1:32");
      entries7.add("Lil Pump: - :Next ft. Rich The Kid:2:27");
      entries7.add("Lil Pump: - :Molly:2:03");
      entries7.add("Lil Pump: - :Boss:1:46");
      entries7.add("Lil Pump: - :Lil Pump:2:12");
      entries7.add("Lil Pump: - :D Rose:2:16");
      entries7.add("Lil Pump: - :Gucci Gang:2:04");
      entries7.add("Lil Pump: - :Foreign:1:53");
      entries7.add("Lil Pump: - :Pinky Ring ft. Rick Ross:3:12");
      entries7.add("Lil Pump: - :Iced Out ft. 2 Chainz:3:12");
      entries7.add("Lil Pump: - :Whitney ft. Chief Keef:3:12");
      entries7.add("Lil Pump: - :Youngest Flexer ft. Gucci Mane:3:19");
      entries7.add("Lil Pump: - :At The Door:2:03");
      entries7.add("Lil Pump: - :Back ft. Lil Yachty:3:17");
      entries7.add("Lil Pump: - :Crazy:2:05");
      entries7.add("Lil Pump: - :Smoke My Dope ft. Smokepurpp:2:15");
      entries7.add("Lil Pump: - :What You Gotta Say ft. Smokepurpp:2:20");
      entries7.add("Migos: - :Bad and Boujee ft. Lil Uzi Vert:5:34");
      entries7.add("Migos: - :Slippery ft. Gucci Mane:5:06");
      entries7.add("Migos, Nicki Minaj, Cardi B: - :MotorSport:5:17");
      entries7.add("Post Malone: - :White Iverson:4:14");
      entries7.add("21 Savage & Metro Boomin: - :X ft. Future:4:18");
      entries7.add("Post Malone: - :rockstar ft. 21 Savage:3:38");
      entries7.add("21 Savage: - :FaceTime:3:59");
      entries7.add("21 Savage: - :Bank Account:3:40");
      entries7.add("Kendrick Lamar: - :ELEMENT.:3:33");
      entries7.add("Kendrick Lamar: - :HUMBLE.:3:03");
      entries7.add("Kungs vs Cookin on 3 Burners: - :This Girl:3:17");
      entries7.add("Liam Payne: - :Strip That Down ft. Quavo:3:24");
      entries7.add("Logic: - :Ballin (ft. Castro) (Prod. Arthur McArthur):3:49");
      entries7.add("Luis Fonsi, Daddy Yankee: - :Despacito ft. Justin Bieber:3:49");
      entries7.add("Post Malone: - :Congratulations ft. Quavo:3:46");
      entries7.add("Rae Sremmurd: - :Black Beatles ft. Gucci Mane:4:53");
      entries7.add("Rae Sremmurd: - :Swang:3:48");
      entries7.add("twenty one pilots: - :Ride:3:34");
      entries7.add("The Chainsmokers: - :Closer ft. Halsey:4:21");
      entries7.add("Khalid: - :Young Dumb & Broke:3:22");
      entries7.add("Zara Larsson, MNEK: - :Never Forget You:4:02");
      entries7.add("One Republic: - :I Lived:3:54");
      entries8.add("$UICIDEBOY$ x POUYA: - :COLD TURKEY:3:03");
      entries8.add("$UICIDEBOY$: - :PARIS:1:46");
      entries8.add("$UICIDEBOY$: - :EXODUS:2:04");
      entries8.add("$UICIDEBOY$: - :O PANA!:1:39");
      entries8.add("$UICIDEBOY$ x POUYA: - :RUNNIN' THRU THE 7TH WITH MY WOADIES:3:26");
      entries8.add("$UICIDEBOY$ x MAXO KREAM: - :PICTURES:2:45");
      entries8.add("$UICIDEBOY$: - :MAGAZINE:1:37");
      entries8.add("$UICIDEBOY$: - :ANTARCTICA:2:06");
      entries8.add("$UICIDEBOY$ x POUYA: - :SOUTH SIDE $UICIDE:2:50");
      entries8.add("$UICIDEBOY$: - :NEW CHAINS, SAME SHACKLES:1:57");
      entries8.add("$UICIDEBOY$: - :DEAD BATTERIES:2:24");
      entries8.add("ODDY NUFF DA $NOW LEOPARD: - :$HARK ATTACK (666 REMIX):2:23");
   }

   public void handleDistance3(double amountD, String str) {
      
      
      
      trapNationText2 = (str.split(":")[0] + str.split(":")[1] + str.split(":")[2]).replace(":", "");
      labelText4 = str.split(":")[2];
      labelText = str.split(":")[0];
      labelText3 = str.split(":")[3] + ":" + str.split(":")[4];
      coordVal = amountD;
      GuiZeroCustomUtil.handleString("Now Playing", trapNationText2, 2000L, GuiZeroModeType.MUSIC);
      if (trapNationText2.equalsIgnoreCase("Anikdote - Life Is Over")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text112);
         } catch (Exception ex41) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Ash O'Connor - Vibe")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text86);
         } catch (Exception ex42) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Cartoon - On & On (feat. Daniel Levi)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text59);
         } catch (Exception ex43) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("DEAF KEV - Invincible")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text147);
         } catch (Exception ex44) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Desmeon - Hellcat")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text155);
         } catch (Exception ex45) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Different Heaven - Nekozilla")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text120);
         } catch (Exception ex46) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Different Heaven & EH!DE - My Heart")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text30);
         } catch (Exception ex47) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Electric Joy Ride - Origin")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text161);
         } catch (Exception ex48) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Elektronomia - Energy")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text57);
         } catch (Exception ex49) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Fransis Derelle - Fly (feat. Parker Pohill)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text66);
         } catch (Exception ex50) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Itro x Valcos - Starbound")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text90);
         } catch (Exception ex51) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("IZECOLD - Close (feat. Molly Ann)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text23);
         } catch (Exception ex52) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("JPB - Defeat The Night (feat. Ashley Apollodor)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text123);
         } catch (Exception ex53) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Killercats - Tell Me (feat. Alex Skrindo)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text116);
         } catch (Exception ex54) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Laszlo - Fall To Light")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text135);
         } catch (Exception ex55) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("NAIMA - Let Me See You")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text110);
         } catch (Exception ex56) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Phantom Sage - Crystal Clouds")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text69);
         } catch (Exception ex57) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Phantom Sage - Hollow")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text152);
         } catch (Exception ex58) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Ship Wrek & Zookeepers - Ark")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text94);
         } catch (Exception ex59) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Syn Cole - Feel Good")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text103);
         } catch (Exception ex60) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Zaza - Be Together")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text34);
         } catch (Exception ex61) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Krys Talk - Fly Away")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text50);
         } catch (Exception ex62) {
         }
      }
   }

   public void handleDistance4(double amountD, String str) {
      
      
      
      
      trapNationText2 = (str.split(":")[0] + str.split(":")[1] + str.split(":")[2]).replace(":", "");
      labelText4 = str.split(":")[2];
      labelText = str.split(":")[0];
      labelText3 = str.split(":")[3] + ":" + str.split(":")[4];
      coordVal = amountD;
      GuiZeroCustomUtil.handleString("Now Playing", trapNationText2, 2000L, GuiZeroModeType.MUSIC);
      if (trapNationText2.equalsIgnoreCase("Ayo & Teo - Rolex")) {
         updateString(mp3Text16);
      }

      if (trapNationText2.equalsIgnoreCase("DNCE - Cake By The Ocean")) {
         updateString(mp3Text97);
      }

      if (trapNationText2.equalsIgnoreCase("Halsey - Now Or Never")) {
         updateString(mp3Text150);
      }

      if (trapNationText2.equalsIgnoreCase("Imagine Dragons - Believer")) {
         updateString(mp3Text111);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - Elementary")) {
         updateString(mp3Text149);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - Next ft. Rich The Kid")) {
         updateString(mp3Text157);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - Molly")) {
         updateString(mp3Text93);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - Boss")) {
         updateString(mp3Text133);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - Lil Pump")) {
         updateString(mp3Text107);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - D Rose")) {
         updateString(mp3Text109);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - Gucci Gang")) {
         updateString(mp3Text7);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - Foreign")) {
         updateString(mp3Text61);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - Pinky Ring ft. Rick Ross")) {
         updateString(mp3Text18);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - Iced Out ft. 2 Chainz")) {
         updateString(mp3Text140);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - Whitney ft. Chief Keef")) {
         updateString(mp3Text65);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - Youngest Flexer ft. Gucci Mane")) {
         updateString(mp3Text35);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - At The Door")) {
         updateString(mp3Text25);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - Back ft. Lil Yachty")) {
         updateString(mp3Text160);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - Crazy")) {
         updateString(mp3Text124);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - Smoke My Dope ft. Smokepurpp")) {
         updateString(mp3Text3);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Pump - What You Gotta Say ft. Smokepurpp")) {
         updateString(mp3Text6);
      }

      if (trapNationText2.equalsIgnoreCase("Migos - Bad and Boujee ft. Lil Uzi Vert")) {
         updateString(mp3Text137);
      }

      if (trapNationText2.equalsIgnoreCase("Migos - Slippery ft. Gucci Mane")) {
         updateString(mp3Text10);
      }

      if (trapNationText2.equalsIgnoreCase("Migos, Nicki Minaj, Cardi B - MotorSport")) {
         updateString(mp3Text19);
      }

      if (trapNationText2.equalsIgnoreCase("Post Malone - White Iverson")) {
         updateString(mp3Text72);
      }

      if (trapNationText2.equalsIgnoreCase("21 Savage & Metro Boomin - X ft. Future")) {
         updateString(mp3Text141);
      }

      if (trapNationText2.equalsIgnoreCase("Post Malone - rockstar ft. 21 Savage")) {
         updateString(mp3Text83);
      }

      if (trapNationText2.equalsIgnoreCase("21 Savage - FaceTime")) {
         updateString(mp3Text28);
      }

      if (trapNationText2.equalsIgnoreCase("21 Savage - Bank Account")) {
         updateString(mp3Text127);
      }

      if (trapNationText2.equalsIgnoreCase("Amin\u00ef\u00bf\u00bd - BLACKJACK")) {
         updateString(mp3Text82);
      }

      if (trapNationText2.equalsIgnoreCase("Blueface - Bleed It")) {
         updateString(mp3Text53);
      }

      if (trapNationText2.equalsIgnoreCase("Blueface - Respect My Crypn")) {
         updateString(mp3Text46);
      }

      if (trapNationText2.equalsIgnoreCase("Blueface x YG - Thotiana (Remix)")) {
         updateString(mp3Text36);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Baby - Drip Too Hard ft. Gunna")) {
         updateString(mp3Text138);
      }

      if (trapNationText2.equalsIgnoreCase("Ski Mask - Foot Fungus")) {
         updateString(mp3Text47);
      }

      if (trapNationText2.equalsIgnoreCase("Flipp Dinero - Leave Me Alone")) {
         updateString(mp3Text91);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Mosey - Kamikaze")) {
         updateString(mp3Text68);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Mosey, BlocBoy JB - Yoppa")) {
         updateString(mp3Text);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Wayne - Dont Cry ft. XXXTENTACION")) {
         updateString(mp3Text76);
      }

      if (trapNationText2.equalsIgnoreCase("Lil Mosey - Noticed")) {
         updateString(mp3Text108);
      }

      if (trapNationText2.equalsIgnoreCase("Ski Mask - Nuketown")) {
         updateString(mp3Text24);
      }

      if (trapNationText2.equalsIgnoreCase("Post Malone, Swae Lee - Sunflower")) {
         updateString(mp3Text145);
      }

      if (trapNationText2.equalsIgnoreCase("Quadeca x Dax - War!")) {
         updateString(mp3Text118);
      }

      if (trapNationText2.equalsIgnoreCase("Sheck Wes - Mo Bamba")) {
         updateString(mp3Text2);
      }

      if (trapNationText2.equalsIgnoreCase("Travis Scott - SICKO MODE ft. Drake")) {
         updateString(mp3Text142);
      }

      if (trapNationText2.equalsIgnoreCase("XXXTENTACION x Lil Pump - Arms Around You")) {
         updateString(mp3Text87);
      }

      if (trapNationText2.equalsIgnoreCase("Kendrick Lamar - ELEMENT.")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text4);
         } catch (Exception ex63) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Kendrick Lamar - HUMBLE.")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text17);
         } catch (Exception ex64) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Kungs vs Cookin on 3 Burners - This Girl")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text159);
         } catch (Exception ex65) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Liam Payne - Strip That Down ft. Quavo")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text102);
         } catch (Exception ex66) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Logic - Ballin (ft. Castro) (Prod. Arthur McArthur)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text15);
         } catch (Exception ex67) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Luis Fonsi, Daddy Yankee - Despacito ft. Justin Bieber")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text55);
         } catch (Exception ex68) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Post Malone - Congratulations ft. Quavo")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text52);
         } catch (Exception ex69) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Rae Sremmurd - Black Beatles ft. Gucci Mane")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text22);
         } catch (Exception ex70) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Rae Sremmurd - Swang")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text11);
         } catch (Exception ex71) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("twenty one pilots - Ride")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text32);
         } catch (Exception ex72) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("The Chainsmokers - Closer ft. Halsey")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text45);
         } catch (Exception ex73) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Khalid - Young Dumb & Broke")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text136);
         } catch (Exception ex74) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Zara Larsson, MNEK - Never Forget You")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text71);
         } catch (Exception ex75) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("One Republic - I Lived")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text33);
         } catch (Exception ex76) {
         }
      }
   }

   public void handleDistance5(double amountD, String str) {
      
      
      
      trapNationText2 = (str.split(":")[0] + str.split(":")[1] + str.split(":")[2]).replace(":", "");
      labelText4 = str.split(":")[2];
      labelText = str.split(":")[0];
      labelText3 = str.split(":")[3] + ":" + str.split(":")[4];
      coordVal = amountD;
      GuiZeroCustomUtil.handleString("Now Playing", trapNationText2, 2000L, GuiZeroModeType.MUSIC);
      if (trapNationText2.equalsIgnoreCase("$UICIDEBOY$ x POUYA - COLD TURKEY")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text130);
         } catch (Exception ex77) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("$UICIDEBOY$ - PARIS")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text41);
         } catch (Exception ex78) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("$UICIDEBOY$ - EXODUS")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text49);
         } catch (Exception ex79) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("$UICIDEBOY$ - O PANA!")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text27);
         } catch (Exception ex80) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("$UICIDEBOY$ x POUYA - RUNNIN' THRU THE 7TH WITH MY WOADIES")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text128);
         } catch (Exception ex81) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("$UICIDEBOY$ x MAXO KREAM - PICTURES")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text81);
         } catch (Exception ex82) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("$UICIDEBOY$ - MAGAZINE")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text39);
         } catch (Exception ex83) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("$UICIDEBOY$ - ANTARCTICA")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text144);
         } catch (Exception ex84) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("$UICIDEBOY$ x POUYA - SOUTH SIDE $UICIDE")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text106);
         } catch (Exception ex85) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("$UICIDEBOY$ - NEW CHAINS, SAME SHACKLES")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text70);
         } catch (Exception ex86) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("$UICIDEBOY$ - DEAD BATTERIES")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text96);
         } catch (Exception ex87) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("ODDY NUFF DA $NOW LEOPARD - $HARK ATTACK (666 REMIX)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text85);
         } catch (Exception ex88) {
         }
      }
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      
      
      
      
      
      
      if (this.dWheel < 0.0) {
         this.dWheel = 0.0;
      }

      double amountD = 15.0 - this.dWheel;
      ScaledResolution scaledRes4 = new ScaledResolution(this.mc);
      int scaledWidth = scaledRes4.getScaledWidth();
      int scaledHeight = scaledRes4.getScaledHeight();
      if (mouseButton == 0) {
         if (mouseX >= scaledRes4.getScaledWidth() / 2 + 200 - 8
            && mouseY <= scaledRes4.getScaledHeight() / 2 + 100
            && mouseX <= scaledRes4.getScaledWidth() / 2 + 200
            && mouseY
               >= scaledRes4.getScaledHeight() / 2 + (!trapNationText.equalsIgnoreCase("Trap Nation") && !trapNationText.equalsIgnoreCase("Chill Nation") ? 32.5 : 33.5)
            )
          {
            this.hasTrapNationText = true;
         }

         if (trapNationText.contains("Trap Nation")) {
            for (String str : entries2) {
               if (this.canAcceptIndex2(mouseX, mouseY, amountD) && this.canAcceptIndex(mouseX, mouseY)) {
                  this.handleDistance2(amountD, str);
               } else {
                  trapNationText2 = "";
               }

               amountD += 15.0;
            }
         }

         if (trapNationText.contains("Vevo")) {
            for (String str2 : entries7) {
               if (this.canAcceptIndex2(mouseX, mouseY, amountD) && this.canAcceptIndex(mouseX, mouseY)) {
                  this.handleDistance4(amountD, str2);
               } else {
                  trapNationText2 = "";
               }

               amountD += 15.0;
            }
         }

         if (trapNationText.contains("Chill Nation")) {
            for (String str3 : entries) {
               if (this.canAcceptIndex2(mouseX, mouseY, amountD) && this.canAcceptIndex(mouseX, mouseY)) {
                  this.handleDistance(amountD, str3);
               } else {
                  trapNationText2 = "";
               }

               amountD += 15.0;
            }
         }

         if (trapNationText.contains("NoCopyrightSounds")) {
            for (String str4 : entries3) {
               if (this.canAcceptIndex2(mouseX, mouseY, amountD) && this.canAcceptIndex(mouseX, mouseY)) {
                  this.handleDistance3(amountD, str4);
               } else {
                  trapNationText2 = "";
               }

               amountD += 15.0;
            }
         }

         if (trapNationText.contains("Trap Town")) {
            for (String str5 : entries6) {
               if (this.canAcceptIndex2(mouseX, mouseY, amountD) && this.canAcceptIndex(mouseX, mouseY)) {
                  this.handleDistance6(amountD, str5);
               } else {
                  trapNationText2 = "";
               }

               amountD += 15.0;
            }
         }

         if (trapNationText.contains("G*59 Records")) {
            for (String str6 : entries8) {
               if (this.canAcceptIndex2(mouseX, mouseY, amountD) && this.canAcceptIndex(mouseX, mouseY)) {
                  this.handleDistance5(amountD, str6);
               } else {
                  trapNationText2 = "";
               }

               amountD += 15.0;
            }
         }

         if (mouseX >= scaledWidth / 2 - 200 && mouseY >= scaledHeight / 2 - 100 && mouseX <= scaledWidth / 2 - 100 && mouseY <= scaledHeight / 2 - 85) {
            trapNationText = "Trap Nation";
            this.dWheel = 0.0;
         }

         if (mouseX >= scaledWidth / 2 - 200 && mouseY >= scaledHeight / 2 - 85 && mouseX <= scaledWidth / 2 - 100 && mouseY <= scaledHeight / 2 - 70) {
            trapNationText = "Chill Nation";
            this.dWheel = 0.0;
         }

         if (mouseX >= scaledWidth / 2 - 200 && mouseY >= scaledHeight / 2 - 70 && mouseX <= scaledWidth / 2 - 100 && mouseY <= scaledHeight / 2 - 55) {
            trapNationText = "NoCopyrightSounds";
            this.dWheel = 0.0;
         }

         if (mouseX >= scaledWidth / 2 - 200 && mouseY >= scaledHeight / 2 - 55 && mouseX <= scaledWidth / 2 - 100 && mouseY <= scaledHeight / 2 - 40) {
            trapNationText = "Trap Town";
            this.dWheel = 0.0;
         }

         if (mouseX >= scaledWidth / 2 - 200 && mouseY >= scaledHeight / 2 - 40 && mouseX <= scaledWidth / 2 - 100 && mouseY <= scaledHeight / 2 - 25) {
            trapNationText = "Vevo";
            this.dWheel = 0.0;
         }

         if (mouseX >= scaledWidth / 2 - 200 && mouseY >= scaledHeight / 2 - 25 && mouseX <= scaledWidth / 2 - 100 && mouseY <= scaledHeight / 2 - 10) {
            trapNationText = "G*59 Records";
            this.dWheel = 0.0;
         }

         if (mouseX >= scaledWidth / 2 - 90 && mouseY >= scaledHeight / 2 + 40 && mouseX <= scaledWidth / 2 - 70 && mouseY <= scaledHeight / 2 + 60) {
            GuiMusicGuiMusic.activeState2 = true;
            GuiMusicGuiMusic.updateState2();
         }

         if (mouseX >= scaledWidth / 2 - 60 && mouseY >= scaledHeight / 2 + 40 && mouseX <= scaledWidth / 2 - 40 && mouseY <= scaledHeight / 2 + 60) {
            if (!GuiMusicGuiMusic.activeState3) {
               GuiMusicGuiMusic.updateState();
            } else {
               GuiMusicGuiMusic.updateState3();
            }
         }
      }
   }

   public void handleDistance6(double amountD, String str) {
      
      
      
      trapNationText2 = (str.split(":")[0] + str.split(":")[1] + str.split(":")[2]).replace(":", "");
      labelText4 = str.split(":")[2];
      labelText = str.split(":")[0];
      labelText3 = str.split(":")[3] + ":" + str.split(":")[4];
      coordVal = amountD;
      GuiZeroCustomUtil.handleString("Now Playing", trapNationText2, 2000L, GuiZeroModeType.MUSIC);
      if (trapNationText2.equalsIgnoreCase("Borgore & Caked Up - Tomahawk")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text48);
         } catch (Exception ex89) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Bryson Tiller - Self Righteous")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text14);
         } catch (Exception ex90) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("D\u00ef\u00bf\u00bdKAY x Oceans - Blow Up")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text42);
         } catch (Exception ex91) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("DJ Snake - Propaganda (Avila & JVO Remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text21);
         } catch (Exception ex92) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Dubscribe - Gunfinger")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text9);
         } catch (Exception ex93) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Duelle - Bang Bang")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text13);
         } catch (Exception ex94) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Face Lift x Palm Springs x RXID - OG")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text12);
         } catch (Exception ex95) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Hydraulix x Oski - Let's Play (Dreamer Remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text113);
         } catch (Exception ex96) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("JAEGER & Meric - Mammoth")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text151);
         } catch (Exception ex97) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Jason Derulo - Wiggle (Onderkoffer Remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text119);
         } catch (Exception ex98) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Jayceeoh & Woogie - Rap Don't Work")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text153);
         } catch (Exception ex99) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("JayKode x Party Thieves - Origin")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text154);
         } catch (Exception ex100) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("MUST DIE! - Imprint (Chocolate Puma Remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text51);
         } catch (Exception ex101) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Steal This x Andy Alent - Roll")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text63);
         } catch (Exception ex102) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Surce - Bring It On")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text117);
         } catch (Exception ex103) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("TERRA BLVCK - KTFB")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text20);
         } catch (Exception ex104) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("THIRTYRACK & Carnage - Xan Man (Lit Lords Edition)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text64);
         } catch (Exception ex105) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Tory Lanez - B.L.O.W. (E.Y. Beats Remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text156);
         } catch (Exception ex106) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Tyraz - Flames")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text131);
         } catch (Exception ex107) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Vinz Kante - Rocknrollz")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text40);
         } catch (Exception ex108) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("Wiz Khalifa Ft. Travis Scott - Bake Sale (Tempest x Kompany Remix)")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text67);
         } catch (Exception ex109) {
         }
      }

      if (trapNationText2.equalsIgnoreCase("ZwiReK - Haram")) {
         try {
            GuiMusicGuiMusic.updateString2(mp3Text84);
         } catch (Exception ex110) {
         }
      }
   }

   public static final void updateString(String str) {
      
      

      try {
         GuiMusicGuiMusic.updateString2(str);
      } catch (Exception ex111) {
      }
   }

   public void resetState() {
      this.expanded = false;
   }

   public Thread resolveThread(String str) {
      for (Thread thread : Thread.getAllStackTraces().keySet()) {
         if (thread.getName().equals(str)) {
            return thread;
         }
      }

      return null;
   }
}
