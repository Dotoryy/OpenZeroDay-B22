package intent.zeroday.audio;

import java.math.BigDecimal;

public final class Mp3SynthesisFilter {
   private static float factor;
   private transient float[] floatValueArray;
   private static float factor2;
   
   
   private transient int count;
   private transient float[] floatValueArray2;
   private static float factor3;
   private transient int count2;
   private static float factor4;
   private static float factor5;
   private static float factor6;
   private static float factor7;
   private static float factor8;
   private static float factor9;
   private static float factor10;
   private transient float[] floatValueArray3;
   private static float factor11;
   private transient float factor12;
   private static float factor13;
   private static float factor14;
   private static float factor15;
   private static float factor16;
   private static float factor17;
   private static float factor18;
   private static float factor19;
   private transient float[] floatValueArray4;
   private static float factor20;
   private static float factor21;
   private static float factor22;
   private static float factor23;
   
   private static float[] floatValueArray5;
   private static float factor24;
   private static float factor25;
   private static float factor26;
   private transient float[] floatValueArray6;
   private static float factor27;
   private static float factor28;
   private static float factor29;
   private static float[][] floatValueArray7;
   private transient float[] floatValueArray8;
   private static float factor30;
   private static double coordVal;
   private static float factor31;
   private static float factor32;

   public Mp3SynthesisFilter(int count, float factor12, float[] floatValArr) {
      
      
      
      this.floatValueArray3 = new float[32];
      if (floatValueArray5 == null) {
         floatValueArray5 = getAngleArray();
         floatValueArray7 = transformAngleArray2(floatValueArray5, 16);
      }

      this.floatValueArray6 = new float[512];
      this.floatValueArray4 = new float[512];
      this.floatValueArray8 = new float[32];
      this.count = count;
      this.factor12 = factor12;
      this.updateAngleArray(this.floatValueArray);
      this.resetState2();
   }

   static {
      factor30 = (float)((1.0) / ((2.0) * Math.cos(0.04908738521234052)));
      factor23 = (float)((1.0) / ((2.0) * Math.cos(0.14726215563702155)));
      factor18 = (float)((1.0) / ((2.0) * Math.cos(0.2454369260617026)));
      factor9 = (float)((1.0) / ((2.0) * Math.cos(0.3436116964863836)));
      factor17 = (float)((1.0) / ((2.0) * Math.cos(0.44178646691106466)));
      factor11 = (float)((1.0) / ((2.0) * Math.cos(0.5399612373357456)));
      factor3 = (float)((1.0) / ((2.0) * Math.cos(0.6381360077604268)));
      factor31 = (float)((1.0) / ((2.0) * Math.cos(0.7363107781851077)));
      factor5 = (float)((1.0) / ((2.0) * Math.cos(0.8344855486097889)));
      factor = (float)((1.0) / ((2.0) * Math.cos(0.9326603190344698)));
      factor16 = (float)((1.0) / ((2.0) * Math.cos(1.030835089459151)));
      factor20 = (float)((1.0) / ((2.0) * Math.cos(1.1290098598838318)));
      factor27 = (float)((1.0) / ((2.0) * Math.cos(1.227184630308513)));
      factor4 = (float)((1.0) / ((2.0) * Math.cos(1.325359400733194)));
      factor10 = (float)((1.0) / ((2.0) * Math.cos(1.423534171157875)));
      factor24 = (float)((1.0) / ((2.0) * Math.cos(1.5217089415825562)));
      factor13 = (float)((1.0) / ((2.0) * Math.cos(0.09817477042468103)));
      factor7 = (float)((1.0) / ((2.0) * Math.cos(0.2945243112740431)));
      factor14 = (float)((1.0) / ((2.0) * Math.cos(0.4908738521234052)));
      factor6 = (float)((1.0) / ((2.0) * Math.cos(0.6872233929727672)));
      factor26 = (float)((1.0) / ((2.0) * Math.cos(0.8835729338221293)));
      factor2 = (float)((1.0) / ((2.0) * Math.cos(1.0799224746714913)));
      factor19 = (float)((1.0) / ((2.0) * Math.cos(1.2762720155208536)));
      factor32 = (float)((1.0) / ((2.0) * Math.cos(1.4726215563702154)));
      factor22 = (float)((1.0) / ((2.0) * Math.cos((Math.PI / 16) - 0.0)));
      factor8 = (float)((1.0) / ((2.0) * Math.cos(0.5890486225480862)));
      factor25 = (float)((1.0) / ((2.0) * Math.cos(0.9817477042468103)));
      factor29 = (float)((1.0) / ((2.0) * Math.cos(1.3744467859455343)));
      factor21 = (float)((1.0) / ((2.0) * Math.cos((Math.PI / 8) + 0.0)));
      factor28 = (float)((1.0) / ((2.0) * Math.cos(1.1780972450961724)));
      factor15 = (float)((1.0) / ((2.0) * Math.cos((Math.PI / 4) - 0.0)));
      floatValueArray5 = null;
      floatValueArray7 = null;
   }




   private void resetState() {
      int count2;
      float amountF;
      float amountF2;
      float amountF3;
      float amountF4;
      float amountF5;
      float amountF6;
      float amountF7;
      float amountF8;
      float amountF9;
      float amountF10;
      float amountF11;
      float amountF12;
      float amountF13;
      float amountF14;
      float amountF15;
      float amountF16;
      float amountF17;
      float[] floatValArr2;
      label14: {
         amountF17 = 0.0F;
         amountF16 = 0.0F;
         amountF15 = 0.0F;
         amountF14 = 0.0F;
         amountF13 = 0.0F;
         amountF12 = 0.0F;
         amountF11 = 0.0F;
         amountF10 = 0.0F;
         amountF9 = 0.0F;
         amountF8 = 0.0F;
         amountF7 = 0.0F;
         amountF6 = 0.0F;
         amountF5 = 0.0F;
         amountF4 = 0.0F;
         amountF3 = 0.0F;
         amountF2 = 0.0F;
         float amountF18 = 0.0F;
         float amountF19 = 0.0F;
         float amountF20 = 0.0F;
         float amountF21 = 0.0F;
         float amountF22 = 0.0F;
         float amountF23 = 0.0F;
         float amountF24 = 0.0F;
         float amountF25 = 0.0F;
         float amountF26 = 0.0F;
         float amountF27 = 0.0F;
         float amountF28 = 0.0F;
         float amountF29 = 0.0F;
         float amountF30 = 0.0F;
         float amountF31 = 0.0F;
         float amountF32 = 0.0F;
         
         float[] floatValArr3 = this.floatValueArray8;
         float amountF33 = floatValArr3[0];
         float amountF34 = floatValArr3[1];
         float amountF35 = floatValArr3[2];
         float amountF36 = floatValArr3[3];
         float amountF37 = floatValArr3[4];
         float amountF38 = floatValArr3[5];
         float amountF39 = floatValArr3[6];
         float amountF40 = floatValArr3[7];
         float amountF41 = floatValArr3[8];
         float amountF42 = floatValArr3[9];
         float amountF43 = floatValArr3[10];
         float amountF44 = floatValArr3[11];
         float amountF45 = floatValArr3[12];
         float amountF46 = floatValArr3[13];
         float amountF47 = floatValArr3[14];
         float amountF48 = floatValArr3[15];
         float amountF49 = floatValArr3[16];
         float amountF50 = floatValArr3[17];
         float amountF51 = floatValArr3[18];
         float amountF52 = floatValArr3[19];
         float amountF53 = floatValArr3[20];
         float amountF54 = floatValArr3[21];
         float amountF55 = floatValArr3[22];
         float amountF56 = floatValArr3[23];
         float amountF57 = floatValArr3[24];
         float amountF58 = floatValArr3[25];
         float amountF59 = floatValArr3[26];
         float amountF60 = floatValArr3[27];
         float amountF61 = floatValArr3[28];
         float amountF62 = floatValArr3[29];
         float amountF63 = floatValArr3[30];
         float amountF64 = floatValArr3[31];
         float amountF65 = amountF33 + amountF64;
         float amountF66 = amountF34 + amountF63;
         float amountF67 = amountF35 + amountF62;
         float amountF68 = amountF36 + amountF61;
         float amountF69 = amountF37 + amountF60;
         float amountF70 = amountF38 + amountF59;
         float amountF71 = amountF39 + amountF58;
         
         float amountF72 = amountF40 + amountF57;
         float amountF73 = amountF41 + amountF56;
         float amountF74 = amountF42 + amountF55;
         float amountF75 = amountF43 + amountF54;
         float amountF76 = amountF44 + amountF53;
         float amountF77 = amountF45 + amountF52;
         float amountF78 = amountF46 + amountF51;
         float amountF79 = amountF47 + amountF50;
         float amountF80 = amountF48 + amountF49;
         float amountF81 = amountF65 + amountF80;
         float amountF82 = amountF66 + amountF79;
         float amountF83 = amountF67 + amountF78;
         float amountF84 = amountF68 + amountF77;
         float amountF85 = amountF69 + amountF76;
         float amountF86 = amountF70 + amountF75;
         float amountF87 = amountF71 + amountF74;
         float amountF88 = amountF72 + amountF73;
         float amountF89 = (amountF65 - amountF80) * factor13;
         float amountF90 = (amountF66 - amountF79) * factor7;
         float amountF91 = (amountF67 - amountF78) * factor14;
         float amountF92 = (amountF68 - amountF77) * factor6;
         float amountF93 = (amountF69 - amountF76) * factor26;
         float amountF94 = (amountF70 - amountF75) * factor2;
         float amountF95 = (amountF71 - amountF74) * factor19;
         float amountF96 = (amountF72 - amountF73) * factor32;
         amountF65 = amountF81 + amountF88;
         amountF66 = amountF82 + amountF87;
         amountF67 = amountF83 + amountF86;
         amountF68 = amountF84 + amountF85;
         amountF69 = (amountF81 - amountF88) * factor22;
         amountF70 = (amountF82 - amountF87) * factor8;
         amountF71 = (amountF83 - amountF86) * factor25;
         amountF72 = (amountF84 - amountF85) * factor29;
         amountF73 = amountF89 + amountF96;
         amountF74 = amountF90 + amountF95;
         amountF75 = amountF91 + amountF94;
         amountF76 = amountF92 + amountF93;
         amountF77 = (amountF89 - amountF96) * factor22;
         amountF78 = (amountF90 - amountF95) * factor8;
         amountF79 = (amountF91 - amountF94) * factor25;
         amountF80 = (amountF92 - amountF93) * factor29;
         amountF81 = amountF65 + amountF68;
         amountF82 = amountF66 + amountF67;
         amountF83 = (amountF65 - amountF68) * factor21;
         amountF84 = (amountF66 - amountF67) * factor28;
         amountF85 = amountF69 + amountF72;
         amountF86 = amountF70 + amountF71;
         amountF87 = (amountF69 - amountF72) * factor21;
         amountF88 = (amountF70 - amountF71) * factor28;
         amountF89 = amountF73 + amountF76;
         amountF90 = amountF74 + amountF75;
         amountF91 = (amountF73 - amountF76) * factor21;
         amountF92 = (amountF74 - amountF75) * factor28;
         amountF93 = amountF77 + amountF80;
         amountF94 = amountF78 + amountF79;
         amountF95 = (amountF77 - amountF80) * factor21;
         amountF96 = (amountF78 - amountF79) * factor28;
         amountF65 = amountF81 + amountF82;
         amountF66 = (amountF81 - amountF82) * factor15;
         amountF67 = amountF83 + amountF84;
         amountF68 = (amountF83 - amountF84) * factor15;
         amountF69 = amountF85 + amountF86;
         amountF70 = (amountF85 - amountF86) * factor15;
         amountF71 = amountF87 + amountF88;
         amountF72 = (amountF87 - amountF88) * factor15;
         amountF73 = amountF89 + amountF90;
         amountF74 = (amountF89 - amountF90) * factor15;
         amountF75 = amountF91 + amountF92;
         amountF76 = (amountF91 - amountF92) * factor15;
         amountF77 = amountF93 + amountF94;
         amountF78 = (amountF93 - amountF94) * factor15;
         amountF79 = amountF95 + amountF96;
         amountF80 = (amountF95 - amountF96) * factor15;
         amountF21 = amountF72;
         amountF5 = -(amountF29 = amountF72 + amountF70) - amountF71;
         amountF13 = -amountF71 - amountF72 - amountF69;
         amountF19 = amountF80;
         amountF27 = (amountF23 = amountF80 + amountF76) + amountF78;
         amountF3 = -(amountF31 = amountF80 + amountF78 + amountF74) - amountF79;
         float amountF97;
         amountF7 = (amountF97 = -amountF79 - amountF80 - amountF75 - amountF76) - amountF78;
         amountF15 = -amountF79 - amountF80 - amountF77 - amountF73;
         amountF11 = amountF97 - amountF77;
         amountF17 = -amountF65;
         amountF = amountF66;
         amountF25 = amountF68;
         amountF9 = -amountF68 - amountF67;
         amountF65 = (amountF33 - amountF64) * factor30;
         amountF66 = (amountF34 - amountF63) * factor23;
         amountF67 = (amountF35 - amountF62) * factor18;
         amountF68 = (amountF36 - amountF61) * factor9;
         amountF69 = (amountF37 - amountF60) * factor17;
         amountF70 = (amountF38 - amountF59) * factor11;
         amountF71 = (amountF39 - amountF58) * factor3;
         amountF72 = (amountF40 - amountF57) * factor31;
         amountF73 = (amountF41 - amountF56) * factor5;
         amountF74 = (amountF42 - amountF55) * factor;
         amountF75 = (amountF43 - amountF54) * factor16;
         amountF76 = (amountF44 - amountF53) * factor20;
         amountF77 = (amountF45 - amountF52) * factor27;
         amountF78 = (amountF46 - amountF51) * factor4;
         amountF79 = (amountF47 - amountF50) * factor10;
         amountF80 = (amountF48 - amountF49) * factor24;
         amountF81 = amountF65 + amountF80;
         amountF82 = amountF66 + amountF79;
         amountF83 = amountF67 + amountF78;
         amountF84 = amountF68 + amountF77;
         amountF85 = amountF69 + amountF76;
         amountF86 = amountF70 + amountF75;
         amountF87 = amountF71 + amountF74;
         amountF88 = amountF72 + amountF73;
         amountF89 = (amountF65 - amountF80) * factor13;
         amountF90 = (amountF66 - amountF79) * factor7;
         amountF91 = (amountF67 - amountF78) * factor14;
         amountF92 = (amountF68 - amountF77) * factor6;
         amountF93 = (amountF69 - amountF76) * factor26;
         amountF94 = (amountF70 - amountF75) * factor2;
         amountF95 = (amountF71 - amountF74) * factor19;
         amountF96 = (amountF72 - amountF73) * factor32;
         amountF65 = amountF81 + amountF88;
         amountF66 = amountF82 + amountF87;
         amountF67 = amountF83 + amountF86;
         amountF68 = amountF84 + amountF85;
         amountF69 = (amountF81 - amountF88) * factor22;
         amountF70 = (amountF82 - amountF87) * factor8;
         amountF71 = (amountF83 - amountF86) * factor25;
         amountF72 = (amountF84 - amountF85) * factor29;
         amountF73 = amountF89 + amountF96;
         amountF74 = amountF90 + amountF95;
         amountF75 = amountF91 + amountF94;
         amountF76 = amountF92 + amountF93;
         amountF77 = (amountF89 - amountF96) * factor22;
         amountF78 = (amountF90 - amountF95) * factor8;
         amountF79 = (amountF91 - amountF94) * factor25;
         amountF80 = (amountF92 - amountF93) * factor29;
         amountF81 = amountF65 + amountF68;
         amountF82 = amountF66 + amountF67;
         amountF83 = (amountF65 - amountF68) * factor21;
         amountF84 = (amountF66 - amountF67) * factor28;
         amountF85 = amountF69 + amountF72;
         amountF86 = amountF70 + amountF71;
         amountF87 = (amountF69 - amountF72) * factor21;
         amountF88 = (amountF70 - amountF71) * factor28;
         amountF89 = amountF73 + amountF76;
         amountF90 = amountF74 + amountF75;
         amountF91 = (amountF73 - amountF76) * factor21;
         amountF92 = (amountF74 - amountF75) * factor28;
         amountF93 = amountF77 + amountF80;
         amountF94 = amountF78 + amountF79;
         amountF95 = (amountF77 - amountF80) * factor21;
         amountF96 = (amountF78 - amountF79) * factor28;
         amountF65 = amountF81 + amountF82;
         amountF66 = (amountF81 - amountF82) * factor15;
         amountF67 = amountF83 + amountF84;
         amountF68 = (amountF83 - amountF84) * factor15;
         amountF69 = amountF85 + amountF86;
         amountF70 = (amountF85 - amountF86) * factor15;
         amountF71 = amountF87 + amountF88;
         amountF72 = (amountF87 - amountF88) * factor15;
         amountF73 = amountF89 + amountF90;
         amountF74 = (amountF89 - amountF90) * factor15;
         amountF75 = amountF91 + amountF92;
         amountF76 = (amountF91 - amountF92) * factor15;
         amountF77 = amountF93 + amountF94;
         amountF78 = (amountF93 - amountF94) * factor15;
         amountF79 = amountF95 + amountF96;
         amountF80 = (amountF95 - amountF96) * factor15;
         amountF18 = amountF80;
         amountF28 = (amountF22 = (amountF20 = amountF80 + amountF72) + amountF76) + amountF70 + amountF78;
         amountF26 = (amountF24 = amountF80 + amountF76 + amountF68) + amountF78;
         amountF2 = -(amountF32 = (amountF97 = amountF78 + amountF80 + amountF74) + amountF66) - amountF79;
         amountF4 = -(amountF30 = amountF97 + amountF70 + amountF72) - amountF71 - amountF79;
         amountF8 = (amountF97 = -amountF75 - amountF76 - amountF79 - amountF80) - amountF78 - amountF67 - amountF68;
         amountF6 = amountF97 - amountF78 - amountF70 - amountF71 - amountF72;
         amountF10 = amountF97 - amountF77 - amountF67 - amountF68;
         float amountF98;
         amountF12 = amountF97 - amountF77 - (amountF98 = amountF69 + amountF71 + amountF72);
         amountF16 = (amountF97 = -amountF73 - amountF77 - amountF79 - amountF80) - amountF65;
         amountF14 = amountF97 - amountF98;
         float[] floatValArr4 = this.floatValueArray2;
         count2 = this.count2;
         floatValArr4[0 + count2] = amountF;
         floatValArr4[16 + count2] = amountF32;
         floatValArr4[32 + count2] = amountF31;
         floatValArr4[48 + count2] = amountF30;
         floatValArr4[64 + count2] = amountF29;
         floatValArr4[80 + count2] = amountF28;
         floatValArr4[96 + count2] = amountF27;
         floatValArr4[112 + count2] = amountF26;
         floatValArr4[128 + count2] = amountF25;
         floatValArr4[144 + count2] = amountF24;
         
         floatValArr4[160 + count2] = amountF23;
         floatValArr4[176 + count2] = amountF22;
         floatValArr4[192 + count2] = amountF21;
         floatValArr4[208 + count2] = amountF20;
         floatValArr4[224 + count2] = amountF19;
         floatValArr4[240 + count2] = amountF18;
         floatValArr4[256 + count2] = 0.0F;
         floatValArr4[272 + count2] = -amountF18;
         floatValArr4[288 + count2] = -amountF19;
         floatValArr4[304 + count2] = -amountF20;
         floatValArr4[320 + count2] = -amountF21;
         floatValArr4[336 + count2] = -amountF22;
         floatValArr4[352 + count2] = -amountF23;
         floatValArr4[368 + count2] = -amountF24;
         floatValArr4[384 + count2] = -amountF25;
         floatValArr4[400 + count2] = -amountF26;
         floatValArr4[416 + count2] = -amountF27;
         floatValArr4[432 + count2] = -amountF28;
         floatValArr4[448 + count2] = -amountF29;
         floatValArr4[464 + count2] = -amountF30;
         floatValArr4[480 + count2] = -amountF31;
         floatValArr4[496 + count2] = -amountF32;
         Mp3SynthesisFilter mp3SynthesisFilter = this;
         if (this.floatValueArray2 == this.floatValueArray6) {
               floatValArr2 = this.floatValueArray4;
               break label14;
            }

            mp3SynthesisFilter = this;

         floatValArr2 = mp3SynthesisFilter.floatValueArray6;
      }

      float[] floatValArr5 = floatValArr2;
      floatValArr5[0 + count2] = -amountF;
      floatValArr5[16 + count2] = amountF2;
      floatValArr5[32 + count2] = amountF3;
      floatValArr5[48 + count2] = amountF4;
      floatValArr5[64 + count2] = amountF5;
      floatValArr5[80 + count2] = amountF6;
      floatValArr5[96 + count2] = amountF7;
      floatValArr5[112 + count2] = amountF8;
      floatValArr5[128 + count2] = amountF9;
      floatValArr5[144 + count2] = amountF10;
      floatValArr5[160 + count2] = amountF11;
      floatValArr5[176 + count2] = amountF12;
      floatValArr5[192 + count2] = amountF13;
      floatValArr5[208 + count2] = amountF14;
      floatValArr5[224 + count2] = amountF15;
      floatValArr5[240 + count2] = amountF16;
      floatValArr5[256 + count2] = amountF17;
      floatValArr5[272 + count2] = amountF16;
      floatValArr5[288 + count2] = amountF15;
      floatValArr5[304 + count2] = amountF14;
      floatValArr5[320 + count2] = amountF13;
      floatValArr5[336 + count2] = amountF12;
      floatValArr5[352 + count2] = amountF11;
      floatValArr5[368 + count2] = amountF10;
      floatValArr5[384 + count2] = amountF9;
      floatValArr5[400 + count2] = amountF8;
      floatValArr5[416 + count2] = amountF7;
      floatValArr5[432 + count2] = amountF6;
      floatValArr5[448 + count2] = amountF5;
      floatValArr5[464 + count2] = amountF4;
      floatValArr5[480 + count2] = amountF3;
      floatValArr5[496 + count2] = amountF2;
   }

   private void updateMp3OutputBuffer(Mp3OutputBuffer mp3OutputBuffer) {
      float[] floatValArr6 = this.floatValueArray2;
      float[] floatValArr7 = this.floatValueArray3;
      byte byteData = 0;

      for (int idx = 0; idx < 32; idx++) {
         float[] floatValArr8 = floatValueArray7[idx];
         float amountF = (
               floatValArr6[4 + byteData] * floatValArr8[0]
                  + floatValArr6[3 + byteData] * floatValArr8[1]
                  + floatValArr6[2 + byteData] * floatValArr8[2]
                  + floatValArr6[1 + byteData] * floatValArr8[3]
                  + floatValArr6[0 + byteData] * floatValArr8[4]
                  + floatValArr6[15 + byteData] * floatValArr8[5]
                  + floatValArr6[14 + byteData] * floatValArr8[6]
                  + floatValArr6[13 + byteData] * floatValArr8[7]
                  + floatValArr6[12 + byteData] * floatValArr8[8]
                  + floatValArr6[11 + byteData] * floatValArr8[9]
                  + floatValArr6[10 + byteData] * floatValArr8[10]
                  + floatValArr6[9 + byteData] * floatValArr8[11]
                  + floatValArr6[8 + byteData] * floatValArr8[12]
                  + floatValArr6[7 + byteData] * floatValArr8[13]
                  + floatValArr6[6 + byteData] * floatValArr8[14]
                  + floatValArr6[5 + byteData] * floatValArr8[15]
            )
            * this.factor12;
         floatValArr7[idx] = amountF;
         byteData += 16;
      }
   }

   public void resetState2() {
      for (int idx = 0; idx < 512; idx++) {
         this.floatValueArray6[idx] = this.floatValueArray4[idx] = 0.0F;
      }

      for (int idx2 = 0; idx2 < 32; idx2++) {
         this.floatValueArray8[idx2] = 0.0F;
      }

      this.floatValueArray2 = this.floatValueArray6;
      this.count2 = 15;
   }

   private void updateMp3OutputBuffer2(Mp3OutputBuffer mp3OutputBuffer) {
      float[] floatValArr9 = this.floatValueArray2;
      float[] floatValArr10 = this.floatValueArray3;
      byte byteData = 0;

      for (int idx = 0; idx < 32; idx++) {
         float[] floatValArr11 = floatValueArray7[idx];
         float amountF = (
               floatValArr9[2 + byteData] * floatValArr11[0]
                  + floatValArr9[1 + byteData] * floatValArr11[1]
                  + floatValArr9[0 + byteData] * floatValArr11[2]
                  + floatValArr9[15 + byteData] * floatValArr11[3]
                  + floatValArr9[14 + byteData] * floatValArr11[4]
                  + floatValArr9[13 + byteData] * floatValArr11[5]
                  + floatValArr9[12 + byteData] * floatValArr11[6]
                  + floatValArr9[11 + byteData] * floatValArr11[7]
                  + floatValArr9[10 + byteData] * floatValArr11[8]
                  + floatValArr9[9 + byteData] * floatValArr11[9]
                  + floatValArr9[8 + byteData] * floatValArr11[10]
                  + floatValArr9[7 + byteData] * floatValArr11[11]
                  + floatValArr9[6 + byteData] * floatValArr11[12]
                  + floatValArr9[5 + byteData] * floatValArr11[13]
                  + floatValArr9[4 + byteData] * floatValArr11[14]
                  + floatValArr9[3 + byteData] * floatValArr11[15]
            )
            * this.factor12;
         floatValArr10[idx] = amountF;
         byteData += 16;
      }
   }

   public void handleAngle(float amountF, int value) {
      this.floatValueArray8[value] = this.floatValueArray[value] * amountF;
   }

   private static final float[] transformAngleArray(float[] floatValArr12, int value, int value2) {
      if (value + value2 > floatValArr12.length) {
         value2 = floatValArr12.length - value;
      }

      if (value2 < 0) {
         value2 = 0;
      }

      float[] floatValArr13 = new float[value2];

      for (int idx = 0; idx < value2; idx++) {
         floatValArr13[idx] = floatValArr12[value + idx];
      }

      return floatValArr13;
   }

   private void updateMp3OutputBuffer3(Mp3OutputBuffer mp3OutputBuffer) {
      float[] floatValArr14 = this.floatValueArray2;
      float[] floatValArr15 = this.floatValueArray3;
      byte byteData = 0;

      for (int idx = 0; idx < 32; idx++) {
         float[] floatValArr16 = floatValueArray7[idx];
         float amountF = (
               floatValArr14[10 + byteData] * floatValArr16[0]
                  + floatValArr14[9 + byteData] * floatValArr16[1]
                  + floatValArr14[8 + byteData] * floatValArr16[2]
                  + floatValArr14[7 + byteData] * floatValArr16[3]
                  + floatValArr14[6 + byteData] * floatValArr16[4]
                  + floatValArr14[5 + byteData] * floatValArr16[5]
                  + floatValArr14[4 + byteData] * floatValArr16[6]
                  + floatValArr14[3 + byteData] * floatValArr16[7]
                  + floatValArr14[2 + byteData] * floatValArr16[8]
                  + floatValArr14[1 + byteData] * floatValArr16[9]
                  + floatValArr14[0 + byteData] * floatValArr16[10]
                  + floatValArr14[15 + byteData] * floatValArr16[11]
                  + floatValArr14[14 + byteData] * floatValArr16[12]
                  + floatValArr14[13 + byteData] * floatValArr16[13]
                  + floatValArr14[12 + byteData] * floatValArr16[14]
                  + floatValArr14[11 + byteData] * floatValArr16[15]
            )
            * this.factor12;
         floatValArr15[idx] = amountF;
         byteData += 16;
      }
   }

   public void updateMp3OutputBuffer4(Mp3OutputBuffer mp3OutputBuffer) {
      this.resetState();
      this.updateMp3OutputBuffer18(mp3OutputBuffer);
      this.count2 = this.count2 + 1 & 15;
      this.floatValueArray2 = this.floatValueArray2 == this.floatValueArray6 ? this.floatValueArray4 : this.floatValueArray6;

      for (int idx = 0; idx < 32; idx++) {
         this.floatValueArray8[idx] = 0.0F;
      }
   }

   private static final float[][] transformAngleArray2(float[] floatValArr17, int value) {
      int value2 = floatValArr17.length / value;
      float[][] floatValArr18 = new float[value2][];

      for (int idx = 0; idx < value2; idx++) {
         floatValArr18[idx] = transformAngleArray(floatValArr17, idx * value, value);
      }

      return floatValArr18;
   }

   public void updateAngleArray(float[] floatValArr19) {
      
      this.floatValueArray = floatValArr19;
      if (this.floatValueArray == null) {
         this.floatValueArray = new float[32];

         for (int idx = 0; idx < 32; idx++) {
            this.floatValueArray[idx] = 1.0F;
         }
      }

      if (this.floatValueArray.length < 32) {
         throw new IllegalArgumentException("eq0");
      }
   }

   

   private void updateMp3OutputBuffer5(Mp3OutputBuffer mp3OutputBuffer) {
      float[] floatValArr20 = this.floatValueArray2;
      float[] floatValArr21 = this.floatValueArray3;
      byte byteData = 0;

      for (int idx = 0; idx < 32; idx++) {
         float[] floatValArr22 = floatValueArray7[idx];
         float amountF = (
               floatValArr20[15 + byteData] * floatValArr22[0]
                  + floatValArr20[14 + byteData] * floatValArr22[1]
                  + floatValArr20[13 + byteData] * floatValArr22[2]
                  + floatValArr20[12 + byteData] * floatValArr22[3]
                  + floatValArr20[11 + byteData] * floatValArr22[4]
                  + floatValArr20[10 + byteData] * floatValArr22[5]
                  + floatValArr20[9 + byteData] * floatValArr22[6]
                  + floatValArr20[8 + byteData] * floatValArr22[7]
                  + floatValArr20[7 + byteData] * floatValArr22[8]
                  + floatValArr20[6 + byteData] * floatValArr22[9]
                  + floatValArr20[5 + byteData] * floatValArr22[10]
                  + floatValArr20[4 + byteData] * floatValArr22[11]
                  + floatValArr20[3 + byteData] * floatValArr22[12]
                  + floatValArr20[2 + byteData] * floatValArr22[13]
                  + floatValArr20[1 + byteData] * floatValArr22[14]
                  + floatValArr20[0 + byteData] * floatValArr22[15]
            )
            * this.factor12;
         floatValArr21[idx] = amountF;
         byteData += 16;
      }
   }

   private void updateMp3OutputBuffer6(Mp3OutputBuffer mp3OutputBuffer) {
      float[] floatValArr23 = this.floatValueArray2;
      float[] floatValArr24 = this.floatValueArray3;
      byte byteData = 0;

      for (int idx = 0; idx < 32; idx++) {
         float[] floatValArr25 = floatValueArray7[idx];
         float amountF = (
               floatValArr23[5 + byteData] * floatValArr25[0]
                  + floatValArr23[4 + byteData] * floatValArr25[1]
                  + floatValArr23[3 + byteData] * floatValArr25[2]
                  + floatValArr23[2 + byteData] * floatValArr25[3]
                  + floatValArr23[1 + byteData] * floatValArr25[4]
                  + floatValArr23[0 + byteData] * floatValArr25[5]
                  + floatValArr23[15 + byteData] * floatValArr25[6]
                  + floatValArr23[14 + byteData] * floatValArr25[7]
                  + floatValArr23[13 + byteData] * floatValArr25[8]
                  + floatValArr23[12 + byteData] * floatValArr25[9]
                  + floatValArr23[11 + byteData] * floatValArr25[10]
                  + floatValArr23[10 + byteData] * floatValArr25[11]
                  + floatValArr23[9 + byteData] * floatValArr25[12]
                  + floatValArr23[8 + byteData] * floatValArr25[13]
                  + floatValArr23[7 + byteData] * floatValArr25[14]
                  + floatValArr23[6 + byteData] * floatValArr25[15]
            )
            * this.factor12;
         floatValArr24[idx] = amountF;
         byteData += 16;
      }
   }

   private void updateMp3OutputBuffer7(Mp3OutputBuffer mp3OutputBuffer) {
      float[] floatValArr26 = this.floatValueArray2;
      float[] floatValArr27 = this.floatValueArray3;
      byte byteData = 0;

      for (int idx = 0; idx < 32; idx++) {
         float[] floatValArr28 = floatValueArray7[idx];
         float amountF = (
               floatValArr26[0 + byteData] * floatValArr28[0]
                  + floatValArr26[15 + byteData] * floatValArr28[1]
                  + floatValArr26[14 + byteData] * floatValArr28[2]
                  + floatValArr26[13 + byteData] * floatValArr28[3]
                  + floatValArr26[12 + byteData] * floatValArr28[4]
                  + floatValArr26[11 + byteData] * floatValArr28[5]
                  + floatValArr26[10 + byteData] * floatValArr28[6]
                  + floatValArr26[9 + byteData] * floatValArr28[7]
                  + floatValArr26[8 + byteData] * floatValArr28[8]
                  + floatValArr26[7 + byteData] * floatValArr28[9]
                  + floatValArr26[6 + byteData] * floatValArr28[10]
                  + floatValArr26[5 + byteData] * floatValArr28[11]
                  + floatValArr26[4 + byteData] * floatValArr28[12]
                  + floatValArr26[3 + byteData] * floatValArr28[13]
                  + floatValArr26[2 + byteData] * floatValArr28[14]
                  + floatValArr26[1 + byteData] * floatValArr28[15]
            )
            * this.factor12;
         floatValArr27[idx] = amountF;
         byteData += 16;
      }
   }

   private static final float[] getAngleArray() {
      
      String str = "0,-0.000442504999227821826934814453125,0.0032501220703125,-0.0070037841796875,0.0310821533203125,-0.0786285400390625,0.100311279296875,-0.5720367431640625,1.144989013671875,0.5720367431640625,0.100311279296875,0.0786285400390625,0.0310821533203125,0.0070037841796875,0.0032501220703125,0.000442504999227821826934814453125,-0.0000152590000652708113193511962890625,-0.0004730219952762126922607421875,0.003326416015625,-0.007919312454760074615478515625,0.030517578125,-0.0841827392578125,0.0909271240234375,-0.6002197265625,1.144287109375,0.5438232421875,0.108856201171875,0.07305908203125,0.0314788818359375,0.0061187739484012126922607421875,0.00317382789216935634613037109375,0.00039672901039011776447296142578125,-0.0000152590000652708113193511962890625,-0.0005340580246411263942718505859375,0.00338745093904435634613037109375,-0.0088653564453125,0.02978515625,-0.0897064208984375,0.0806884765625,-0.6282958984375,1.1422119140625,0.5156097412109375,0.1165771484375,0.0675201416015625,0.03173828125,0.0052947998046875,0.0030822749249637126922607421875,0.0003662109957076609134674072265625,-0.0000152590000652708113193511962890625,-0.000579833984375,0.0034332280047237873077392578125,-0.0098419189453125,0.0288848876953125,-0.0951690673828125,0.0695953369140625,-0.656219482421875,1.138763427734375,0.4874725341796875,0.12347412109375,0.0619964599609375,0.0318450927734375,0.004486083984375,0.00299072288908064365386962890625,0.00032043500686995685100555419921875,-0.0000152590000652708113193511962890625,-0.000625610002316534519195556640625,0.00346374488435685634613037109375,-0.0108489990234375,0.027801513671875,-0.1005401611328125,0.0576171875,-0.6839141845703125,1.1339263916015625,0.45947265625,0.12957763671875,0.0565338134765625,0.0318145751953125,0.0037231449969112873077392578125,0.002899169921875,0.0002899169921875,-0.0000152590000652708113193511962890625,-0.0006866459734737873077392578125,0.00347900390625,-0.0118865966796875,0.0265350341796875,-0.1058197021484375,0.0447845458984375,-0.7113189697265625,1.12774658203125,0.4316558837890625,0.1348876953125,0.0511322021484375,0.0316619873046875,0.0030059809796512126922607421875,0.0027923579327762126922607421875,0.0002593990066088736057281494140625,-0.0000152590000652708113193511962890625,-0.000747681013308465480804443359375,0.00347900390625,-0.012939453125,0.02508544921875,-0.1109466552734375,0.0310821533203125,-0.738372802734375,1.1202239990234375,0.404083251953125,0.1394500732421875,0.04583740234375,0.0313873291015625,0.00233459495939314365386962890625,0.00268554710783064365386962890625,0.00024414100334979593753814697265625,-0.000030518000130541622638702392578125,-0.0008087159949354827404022216796875,0.00346374488435685634613037109375,-0.0140228271484375,0.0234222412109375,-0.1159210205078125,0.016510009765625,-0.7650299072265625,1.1113739013671875,0.376800537109375,0.1432647705078125,0.0406341552734375,0.031005859375,0.0016937260515987873077392578125,0.0025787348859012126922607421875,0.000213623003219254314899444580078125,-0.000030518000130541622638702392578125,-0.00088500999845564365386962890625,0.00341796898283064365386962890625,-0.0151214599609375,0.021575927734375,-0.120697021484375,0.00106811500154435634613037109375,-0.7912139892578125,1.1012115478515625,0.3498687744140625,0.1463623046875,0.035552978515625,0.0305328369140625,0.00109863304533064365386962890625,0.0024566650390625,0.00019836399587802588939666748046875,-0.000030518000130541622638702392578125,-0.0009613040019758045673370361328125,0.0033721919171512126922607421875,-0.0162353515625,0.01953125,-0.1252593994140625,-0.015228270553052425384521484375,-0.816864013671875,1.08978271484375,0.3233184814453125,0.148773193359375,0.030609130859375,0.029937744140625,0.0005493159987963736057281494140625,0.0023498539812862873077392578125,0.00016784699982963502407073974609375,-0.000030518000130541622638702392578125,-0.001037598005495965480804443359375,0.0032806401140987873077392578125,-0.0173492431640625,0.0172576904296875,-0.1295623779296875,-0.032379150390625,-0.841949462890625,1.077117919921875,0.297210693359375,0.1504974365234375,0.02581787109375,0.0292816162109375,0.000030518000130541622638702392578125,0.0022430419921875,0.000152588007040321826934814453125,-0.00004577599975164048373699188232421875,-0.001113891950808465480804443359375,0.00317382789216935634613037109375,-0.018463134765625,0.014801025390625,-0.1335906982421875,-0.05035400390625,-0.866363525390625,1.0632171630859375,0.2715911865234375,0.1515960693359375,0.02117919921875,0.028533935546875,-0.000442504999227821826934814453125,0.00212097191251814365386962890625,0.000137328999699093401432037353515625,-0.00004577599975164048373699188232421875,-0.001205443986691534519195556640625,0.00305175804533064365386962890625,-0.0195770263671875,0.012115479446947574615478515625,-0.137298583984375,-0.0691680908203125,-0.8900909423828125,1.04815673828125,0.2465057373046875,0.152069091796875,0.0167083740234375,0.0277252197265625,-0.0008697509765625,0.00201415992341935634613037109375,0.0001220699996338225901126861572265625,-0.00006103499981691129505634307861328125,-0.001296996953897178173065185546875,0.00288391089998185634613037109375,-0.02069091796875,0.0092315673828125,-0.1406707763671875,-0.088775634765625,-0.913055419921875,1.0319366455078125,0.22198486328125,0.1519622802734375,0.012420654296875,0.0268402099609375,-0.0012664790265262126922607421875,0.001907348982058465480804443359375,0.0001068119963747449219226837158203125,-0.00006103499981691129505634307861328125,-0.00138855003751814365386962890625,0.00270080589689314365386962890625,-0.02178955078125,0.006134033203125,-0.1436767578125,-0.109161376953125,-0.9351959228515625,1.014617919921875,0.19805908203125,0.15130615234375,0.0083160400390625,0.025909423828125,-0.001617431989870965480804443359375,0.001785277971066534519195556640625,0.0001068119963747449219226837158203125,-0.0000762940035201609134674072265625,-0.0014801030047237873077392578125,0.0024871830828487873077392578125,-0.022857666015625,0.0028228759765625,-0.1462554931640625,-0.13031005859375,-0.95648193359375,0.996246337890625,0.1747894287109375,0.150115966796875,0.0043945307843387126922607421875,0.024932861328125,-0.00193786597810685634613037109375,0.0016937260515987873077392578125,0.0000915530035854317247867584228515625,-0.0000762940035201609134674072265625,-0.001586913946084678173065185546875,0.00222778297029435634613037109375,-0.0239105224609375,-0.0006866459734737873077392578125,-0.1484222412109375,-0.1522064208984375,-0.9768524169921875,0.9768524169921875,0.1522064208984375,0.1484222412109375,0.0006866459734737873077392578125,0.0239105224609375,-0.00222778297029435634613037109375,0.001586913946084678173065185546875,0.0000762940035201609134674072265625,-0.0000915530035854317247867584228515625,-0.0016937260515987873077392578125,0.00193786597810685634613037109375,-0.024932861328125,-0.0043945307843387126922607421875,-0.150115966796875,-0.1747894287109375,-0.996246337890625,0.95648193359375,0.13031005859375,0.1462554931640625,-0.0028228759765625,0.022857666015625,-0.0024871830828487873077392578125,0.0014801030047237873077392578125,0.0000762940035201609134674072265625,-0.0001068119963747449219226837158203125,-0.001785277971066534519195556640625,0.001617431989870965480804443359375,-0.025909423828125,-0.0083160400390625,-0.15130615234375,-0.19805908203125,-1.014617919921875,0.9351959228515625,0.109161376953125,0.1436767578125,-0.006134033203125,0.02178955078125,-0.00270080589689314365386962890625,0.00138855003751814365386962890625,0.00006103499981691129505634307861328125,-0.0001068119963747449219226837158203125,-0.001907348982058465480804443359375,0.0012664790265262126922607421875,-0.0268402099609375,-0.012420654296875,-0.1519622802734375,-0.22198486328125,-1.0319366455078125,0.913055419921875,0.088775634765625,0.1406707763671875,-0.0092315673828125,0.02069091796875,-0.00288391089998185634613037109375,0.001296996953897178173065185546875,0.00006103499981691129505634307861328125,-0.0001220699996338225901126861572265625,-0.00201415992341935634613037109375,0.0008697509765625,-0.0277252197265625,-0.0167083740234375,-0.152069091796875,-0.2465057373046875,-1.04815673828125,0.8900909423828125,0.0691680908203125,0.137298583984375,-0.012115479446947574615478515625,0.0195770263671875,-0.00305175804533064365386962890625,0.001205443986691534519195556640625,0.00004577599975164048373699188232421875,-0.000137328999699093401432037353515625,-0.00212097191251814365386962890625,0.000442504999227821826934814453125,-0.028533935546875,-0.02117919921875,-0.1515960693359375,-0.2715911865234375,-1.0632171630859375,0.866363525390625,0.05035400390625,0.1335906982421875,-0.014801025390625,0.018463134765625,-0.00317382789216935634613037109375,0.001113891950808465480804443359375,0.00004577599975164048373699188232421875,-0.000152588007040321826934814453125,-0.0022430419921875,-0.000030518000130541622638702392578125,-0.0292816162109375,-0.02581787109375,-0.1504974365234375,-0.297210693359375,-1.077117919921875,0.841949462890625,0.032379150390625,0.1295623779296875,-0.0172576904296875,0.0173492431640625,-0.0032806401140987873077392578125,0.001037598005495965480804443359375,0.000030518000130541622638702392578125,-0.00016784699982963502407073974609375,-0.0023498539812862873077392578125,-0.0005493159987963736057281494140625,-0.029937744140625,-0.030609130859375,-0.148773193359375,-0.3233184814453125,-1.08978271484375,0.816864013671875,0.015228270553052425384521484375,0.1252593994140625,-0.01953125,0.0162353515625,-0.0033721919171512126922607421875,0.0009613040019758045673370361328125,0.000030518000130541622638702392578125,-0.00019836399587802588939666748046875,-0.0024566650390625,-0.00109863304533064365386962890625,-0.0305328369140625,-0.035552978515625,-0.1463623046875,-0.3498687744140625,-1.1012115478515625,0.7912139892578125,-0.00106811500154435634613037109375,0.120697021484375,-0.021575927734375,0.0151214599609375,-0.00341796898283064365386962890625,0.00088500999845564365386962890625,0.000030518000130541622638702392578125,-0.000213623003219254314899444580078125,-0.0025787348859012126922607421875,-0.0016937260515987873077392578125,-0.031005859375,-0.0406341552734375,-0.1432647705078125,-0.376800537109375,-1.1113739013671875,0.7650299072265625,-0.016510009765625,0.1159210205078125,-0.0234222412109375,0.0140228271484375,-0.00346374488435685634613037109375,0.0008087159949354827404022216796875,0.000030518000130541622638702392578125,-0.00024414100334979593753814697265625,-0.00268554710783064365386962890625,-0.00233459495939314365386962890625,-0.0313873291015625,-0.04583740234375,-0.1394500732421875,-0.404083251953125,-1.1202239990234375,0.738372802734375,-0.0310821533203125,0.1109466552734375,-0.02508544921875,0.012939453125,-0.00347900390625,0.000747681013308465480804443359375,0.0000152590000652708113193511962890625,-0.0002593990066088736057281494140625,-0.0027923579327762126922607421875,-0.0030059809796512126922607421875,-0.0316619873046875,-0.0511322021484375,-0.1348876953125,-0.4316558837890625,-1.12774658203125,0.7113189697265625,-0.0447845458984375,0.1058197021484375,-0.0265350341796875,0.0118865966796875,-0.00347900390625,0.0006866459734737873077392578125,0.0000152590000652708113193511962890625,-0.0002899169921875,-0.002899169921875,-0.0037231449969112873077392578125,-0.0318145751953125,-0.0565338134765625,-0.12957763671875,-0.45947265625,-1.1339263916015625,0.6839141845703125,-0.0576171875,0.1005401611328125,-0.027801513671875,0.0108489990234375,-0.00346374488435685634613037109375,0.000625610002316534519195556640625,0.0000152590000652708113193511962890625,-0.00032043500686995685100555419921875,-0.00299072288908064365386962890625,-0.004486083984375,-0.0318450927734375,-0.0619964599609375,-0.12347412109375,-0.4874725341796875,-1.138763427734375,0.656219482421875,-0.0695953369140625,0.0951690673828125,-0.0288848876953125,0.0098419189453125,-0.0034332280047237873077392578125,0.000579833984375,0.0000152590000652708113193511962890625,-0.0003662109957076609134674072265625,-0.0030822749249637126922607421875,-0.0052947998046875,-0.03173828125,-0.0675201416015625,-0.1165771484375,-0.5156097412109375,-1.1422119140625,0.6282958984375,-0.0806884765625,0.0897064208984375,-0.02978515625,0.0088653564453125,-0.00338745093904435634613037109375,0.0005340580246411263942718505859375,0.0000152590000652708113193511962890625,-0.00039672901039011776447296142578125,-0.00317382789216935634613037109375,-0.0061187739484012126922607421875,-0.0314788818359375,-0.07305908203125,-0.108856201171875,-0.5438232421875,-1.144287109375,0.6002197265625,-0.0909271240234375,0.0841827392578125,-0.030517578125,0.007919312454760074615478515625,-0.003326416015625,0.0004730219952762126922607421875,0.0000152590000652708113193511962890625";
      String[] textArr = str.split(",");
      float[] floatValArr29 = new float[textArr.length];

      for (int idx = 0; idx < floatValArr29.length; idx++) {
         floatValArr29[idx] = new BigDecimal(textArr[idx]).floatValue();
      }

      return floatValArr29;
   }

   private void updateMp3OutputBuffer8(Mp3OutputBuffer mp3OutputBuffer) {
      float[] floatValArr30 = this.floatValueArray2;
      float[] floatValArr31 = this.floatValueArray3;
      byte byteData = 0;

      for (int idx = 0; idx < 32; idx++) {
         float[] floatValArr32 = floatValueArray7[idx];
         float amountF = (
               floatValArr30[11 + byteData] * floatValArr32[0]
                  + floatValArr30[10 + byteData] * floatValArr32[1]
                  + floatValArr30[9 + byteData] * floatValArr32[2]
                  + floatValArr30[8 + byteData] * floatValArr32[3]
                  + floatValArr30[7 + byteData] * floatValArr32[4]
                  + floatValArr30[6 + byteData] * floatValArr32[5]
                  + floatValArr30[5 + byteData] * floatValArr32[6]
                  + floatValArr30[4 + byteData] * floatValArr32[7]
                  + floatValArr30[3 + byteData] * floatValArr32[8]
                  + floatValArr30[2 + byteData] * floatValArr32[9]
                  + floatValArr30[1 + byteData] * floatValArr32[10]
                  + floatValArr30[0 + byteData] * floatValArr32[11]
                  + floatValArr30[15 + byteData] * floatValArr32[12]
                  + floatValArr30[14 + byteData] * floatValArr32[13]
                  + floatValArr30[13 + byteData] * floatValArr32[14]
                  + floatValArr30[12 + byteData] * floatValArr32[15]
            )
            * this.factor12;
         floatValArr31[idx] = amountF;
         byteData += 16;
      }
   }

   private void updateMp3OutputBuffer9(Mp3OutputBuffer mp3OutputBuffer) {
      float[] floatValArr33 = this.floatValueArray2;
      float[] floatValArr34 = this.floatValueArray3;
      byte byteData = 0;

      for (int idx = 0; idx < 32; idx++) {
         float[] floatValArr35 = floatValueArray7[idx];
         float amountF = (
               floatValArr33[9 + byteData] * floatValArr35[0]
                  + floatValArr33[8 + byteData] * floatValArr35[1]
                  + floatValArr33[7 + byteData] * floatValArr35[2]
                  + floatValArr33[6 + byteData] * floatValArr35[3]
                  + floatValArr33[5 + byteData] * floatValArr35[4]
                  + floatValArr33[4 + byteData] * floatValArr35[5]
                  + floatValArr33[3 + byteData] * floatValArr35[6]
                  + floatValArr33[2 + byteData] * floatValArr35[7]
                  + floatValArr33[1 + byteData] * floatValArr35[8]
                  + floatValArr33[0 + byteData] * floatValArr35[9]
                  + floatValArr33[15 + byteData] * floatValArr35[10]
                  + floatValArr33[14 + byteData] * floatValArr35[11]
                  + floatValArr33[13 + byteData] * floatValArr35[12]
                  + floatValArr33[12 + byteData] * floatValArr35[13]
                  + floatValArr33[11 + byteData] * floatValArr35[14]
                  + floatValArr33[10 + byteData] * floatValArr35[15]
            )
            * this.factor12;
         floatValArr34[idx] = amountF;
         byteData += 16;
      }
   }

   private void updateMp3OutputBuffer10(Mp3OutputBuffer mp3OutputBuffer) {
      float[] floatValArr36 = this.floatValueArray2;
      float[] floatValArr37 = this.floatValueArray3;
      byte byteData = 0;

      for (int idx = 0; idx < 32; idx++) {
         float[] floatValArr38 = floatValueArray7[idx];
         float amountF = (
               floatValArr36[1 + byteData] * floatValArr38[0]
                  + floatValArr36[0 + byteData] * floatValArr38[1]
                  + floatValArr36[15 + byteData] * floatValArr38[2]
                  + floatValArr36[14 + byteData] * floatValArr38[3]
                  + floatValArr36[13 + byteData] * floatValArr38[4]
                  + floatValArr36[12 + byteData] * floatValArr38[5]
                  + floatValArr36[11 + byteData] * floatValArr38[6]
                  + floatValArr36[10 + byteData] * floatValArr38[7]
                  + floatValArr36[9 + byteData] * floatValArr38[8]
                  + floatValArr36[8 + byteData] * floatValArr38[9]
                  + floatValArr36[7 + byteData] * floatValArr38[10]
                  + floatValArr36[6 + byteData] * floatValArr38[11]
                  + floatValArr36[5 + byteData] * floatValArr38[12]
                  + floatValArr36[4 + byteData] * floatValArr38[13]
                  + floatValArr36[3 + byteData] * floatValArr38[14]
                  + floatValArr36[2 + byteData] * floatValArr38[15]
            )
            * this.factor12;
         floatValArr37[idx] = amountF;
         byteData += 16;
      }
   }

   private void updateMp3OutputBuffer11(Mp3OutputBuffer mp3OutputBuffer) {
      float[] floatValArr39 = this.floatValueArray2;
      float[] floatValArr40 = this.floatValueArray3;
      byte byteData = 0;

      for (int idx = 0; idx < 32; idx++) {
         float[] floatValArr41 = floatValueArray7[idx];
         float amountF = (
               floatValArr39[7 + byteData] * floatValArr41[0]
                  + floatValArr39[6 + byteData] * floatValArr41[1]
                  + floatValArr39[5 + byteData] * floatValArr41[2]
                  + floatValArr39[4 + byteData] * floatValArr41[3]
                  + floatValArr39[3 + byteData] * floatValArr41[4]
                  + floatValArr39[2 + byteData] * floatValArr41[5]
                  + floatValArr39[1 + byteData] * floatValArr41[6]
                  + floatValArr39[0 + byteData] * floatValArr41[7]
                  + floatValArr39[15 + byteData] * floatValArr41[8]
                  + floatValArr39[14 + byteData] * floatValArr41[9]
                  + floatValArr39[13 + byteData] * floatValArr41[10]
                  + floatValArr39[12 + byteData] * floatValArr41[11]
                  + floatValArr39[11 + byteData] * floatValArr41[12]
                  + floatValArr39[10 + byteData] * floatValArr41[13]
                  + floatValArr39[9 + byteData] * floatValArr41[14]
                  + floatValArr39[8 + byteData] * floatValArr41[15]
            )
            * this.factor12;
         floatValArr40[idx] = amountF;
         byteData += 16;
      }
   }

   private void updateMp3OutputBuffer12(Mp3OutputBuffer mp3OutputBuffer) {
      float[] floatValArr42 = this.floatValueArray2;
      float[] floatValArr43 = this.floatValueArray3;
      byte byteData = 0;

      for (int idx = 0; idx < 32; idx++) {
         float[] floatValArr44 = floatValueArray7[idx];
         float amountF = (
               floatValArr42[6 + byteData] * floatValArr44[0]
                  + floatValArr42[5 + byteData] * floatValArr44[1]
                  + floatValArr42[4 + byteData] * floatValArr44[2]
                  + floatValArr42[3 + byteData] * floatValArr44[3]
                  + floatValArr42[2 + byteData] * floatValArr44[4]
                  + floatValArr42[1 + byteData] * floatValArr44[5]
                  + floatValArr42[0 + byteData] * floatValArr44[6]
                  + floatValArr42[15 + byteData] * floatValArr44[7]
                  + floatValArr42[14 + byteData] * floatValArr44[8]
                  + floatValArr42[13 + byteData] * floatValArr44[9]
                  + floatValArr42[12 + byteData] * floatValArr44[10]
                  + floatValArr42[11 + byteData] * floatValArr44[11]
                  + floatValArr42[10 + byteData] * floatValArr44[12]
                  + floatValArr42[9 + byteData] * floatValArr44[13]
                  + floatValArr42[8 + byteData] * floatValArr44[14]
                  + floatValArr42[7 + byteData] * floatValArr44[15]
            )
            * this.factor12;
         floatValArr43[idx] = amountF;
         byteData += 16;
      }
   }

   private void updateMp3OutputBuffer13(Mp3OutputBuffer mp3OutputBuffer) {
      float[] floatValArr45 = this.floatValueArray2;
      float[] floatValArr46 = this.floatValueArray3;
      byte byteData = 0;

      for (int idx = 0; idx < 32; idx++) {
         float[] floatValArr47 = floatValueArray7[idx];
         float amountF = (
               floatValArr45[14 + byteData] * floatValArr47[0]
                  + floatValArr45[13 + byteData] * floatValArr47[1]
                  + floatValArr45[12 + byteData] * floatValArr47[2]
                  + floatValArr45[11 + byteData] * floatValArr47[3]
                  + floatValArr45[10 + byteData] * floatValArr47[4]
                  + floatValArr45[9 + byteData] * floatValArr47[5]
                  + floatValArr45[8 + byteData] * floatValArr47[6]
                  + floatValArr45[7 + byteData] * floatValArr47[7]
                  + floatValArr45[6 + byteData] * floatValArr47[8]
                  + floatValArr45[5 + byteData] * floatValArr47[9]
                  + floatValArr45[4 + byteData] * floatValArr47[10]
                  + floatValArr45[3 + byteData] * floatValArr47[11]
                  + floatValArr45[2 + byteData] * floatValArr47[12]
                  + floatValArr45[1 + byteData] * floatValArr47[13]
                  + floatValArr45[0 + byteData] * floatValArr47[14]
                  + floatValArr45[15 + byteData] * floatValArr47[15]
            )
            * this.factor12;
         floatValArr46[idx] = amountF;
         byteData += 16;
      }
   }

   private void updateMp3OutputBuffer14(Mp3OutputBuffer mp3OutputBuffer) {
      float[] floatValArr48 = this.floatValueArray2;
      float[] floatValArr49 = this.floatValueArray3;
      byte byteData = 0;

      for (int idx = 0; idx < 32; idx++) {
         float[] floatValArr50 = floatValueArray7[idx];
         float amountF = (
               floatValArr48[12 + byteData] * floatValArr50[0]
                  + floatValArr48[11 + byteData] * floatValArr50[1]
                  + floatValArr48[10 + byteData] * floatValArr50[2]
                  + floatValArr48[9 + byteData] * floatValArr50[3]
                  + floatValArr48[8 + byteData] * floatValArr50[4]
                  + floatValArr48[7 + byteData] * floatValArr50[5]
                  + floatValArr48[6 + byteData] * floatValArr50[6]
                  + floatValArr48[5 + byteData] * floatValArr50[7]
                  + floatValArr48[4 + byteData] * floatValArr50[8]
                  + floatValArr48[3 + byteData] * floatValArr50[9]
                  + floatValArr48[2 + byteData] * floatValArr50[10]
                  + floatValArr48[1 + byteData] * floatValArr50[11]
                  + floatValArr48[0 + byteData] * floatValArr50[12]
                  + floatValArr48[15 + byteData] * floatValArr50[13]
                  + floatValArr48[14 + byteData] * floatValArr50[14]
                  + floatValArr48[13 + byteData] * floatValArr50[15]
            )
            * this.factor12;
         floatValArr49[idx] = amountF;
         byteData += 16;
      }
   }

   private void updateMp3OutputBuffer15(Mp3OutputBuffer mp3OutputBuffer) {
      float[] floatValArr51 = this.floatValueArray2;
      float[] floatValArr52 = this.floatValueArray3;
      byte byteData = 0;

      for (int idx = 0; idx < 32; idx++) {
         float[] floatValArr53 = floatValueArray7[idx];
         float amountF = (
               floatValArr51[3 + byteData] * floatValArr53[0]
                  + floatValArr51[2 + byteData] * floatValArr53[1]
                  + floatValArr51[1 + byteData] * floatValArr53[2]
                  + floatValArr51[0 + byteData] * floatValArr53[3]
                  + floatValArr51[15 + byteData] * floatValArr53[4]
                  + floatValArr51[14 + byteData] * floatValArr53[5]
                  + floatValArr51[13 + byteData] * floatValArr53[6]
                  + floatValArr51[12 + byteData] * floatValArr53[7]
                  + floatValArr51[11 + byteData] * floatValArr53[8]
                  + floatValArr51[10 + byteData] * floatValArr53[9]
                  + floatValArr51[9 + byteData] * floatValArr53[10]
                  + floatValArr51[8 + byteData] * floatValArr53[11]
                  + floatValArr51[7 + byteData] * floatValArr53[12]
                  + floatValArr51[6 + byteData] * floatValArr53[13]
                  + floatValArr51[5 + byteData] * floatValArr53[14]
                  + floatValArr51[4 + byteData] * floatValArr53[15]
            )
            * this.factor12;
         floatValArr52[idx] = amountF;
         byteData += 16;
      }
   }

   private void updateMp3OutputBuffer16(Mp3OutputBuffer mp3OutputBuffer) {
      float[] floatValArr54 = this.floatValueArray2;
      float[] floatValArr55 = this.floatValueArray3;
      byte byteData = 0;

      for (int idx = 0; idx < 32; idx++) {
         float[] floatValArr56 = floatValueArray7[idx];
         float amountF = (
               floatValArr54[8 + byteData] * floatValArr56[0]
                  + floatValArr54[7 + byteData] * floatValArr56[1]
                  + floatValArr54[6 + byteData] * floatValArr56[2]
                  + floatValArr54[5 + byteData] * floatValArr56[3]
                  + floatValArr54[4 + byteData] * floatValArr56[4]
                  + floatValArr54[3 + byteData] * floatValArr56[5]
                  + floatValArr54[2 + byteData] * floatValArr56[6]
                  + floatValArr54[1 + byteData] * floatValArr56[7]
                  + floatValArr54[0 + byteData] * floatValArr56[8]
                  + floatValArr54[15 + byteData] * floatValArr56[9]
                  + floatValArr54[14 + byteData] * floatValArr56[10]
                  + floatValArr54[13 + byteData] * floatValArr56[11]
                  + floatValArr54[12 + byteData] * floatValArr56[12]
                  + floatValArr54[11 + byteData] * floatValArr56[13]
                  + floatValArr54[10 + byteData] * floatValArr56[14]
                  + floatValArr54[9 + byteData] * floatValArr56[15]
            )
            * this.factor12;
         floatValArr55[idx] = amountF;
         byteData += 16;
      }
   }

   public void updateAngleArray2(float[] floatValArr57) {
      for (int idx = 31; idx >= 0; idx--) {
         this.floatValueArray8[idx] = floatValArr57[idx] * this.floatValueArray[idx];
      }
   }

   private void updateMp3OutputBuffer17(Mp3OutputBuffer mp3OutputBuffer) {
      float[] floatValArr58 = this.floatValueArray2;
      float[] floatValArr59 = this.floatValueArray3;
      byte byteData = 0;

      for (int idx = 0; idx < 32; idx++) {
         float[] floatValArr60 = floatValueArray7[idx];
         float amountF = (
               floatValArr58[13 + byteData] * floatValArr60[0]
                  + floatValArr58[12 + byteData] * floatValArr60[1]
                  + floatValArr58[11 + byteData] * floatValArr60[2]
                  + floatValArr58[10 + byteData] * floatValArr60[3]
                  + floatValArr58[9 + byteData] * floatValArr60[4]
                  + floatValArr58[8 + byteData] * floatValArr60[5]
                  + floatValArr58[7 + byteData] * floatValArr60[6]
                  + floatValArr58[6 + byteData] * floatValArr60[7]
                  + floatValArr58[5 + byteData] * floatValArr60[8]
                  + floatValArr58[4 + byteData] * floatValArr60[9]
                  + floatValArr58[3 + byteData] * floatValArr60[10]
                  + floatValArr58[2 + byteData] * floatValArr60[11]
                  + floatValArr58[1 + byteData] * floatValArr60[12]
                  + floatValArr58[0 + byteData] * floatValArr60[13]
                  + floatValArr58[15 + byteData] * floatValArr60[14]
                  + floatValArr58[14 + byteData] * floatValArr60[15]
            )
            * this.factor12;
         floatValArr59[idx] = amountF;
         byteData += 16;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void resetState3() {
      float[] floatValArr61 = new float[32];
      
      float[] floatValArr62 = new float[16];
      
      float[] floatValArr63 = new float[16];
      int value = 31;
      

      while (true) {
         float[] floatValArr64;
         if (value < 0) {
            floatValArr64 = this.floatValueArray8;
            float[] floatValArr65 = this.floatValueArray8;
               floatValArr62[0] = floatValArr65[0] + floatValArr65[31];
               floatValArr62[1] = floatValArr65[1] + floatValArr65[30];
               floatValArr62[2] = floatValArr65[2] + floatValArr65[29];
               floatValArr62[3] = floatValArr65[3] + floatValArr65[28];
               floatValArr62[4] = floatValArr65[4] + floatValArr65[27];
               floatValArr62[5] = floatValArr65[5] + floatValArr65[26];
               floatValArr62[6] = floatValArr65[6] + floatValArr65[25];
               floatValArr62[7] = floatValArr65[7] + floatValArr65[24];
               floatValArr62[8] = floatValArr65[8] + floatValArr65[23];
               floatValArr62[9] = floatValArr65[9] + floatValArr65[22];
               floatValArr62[10] = floatValArr65[10] + floatValArr65[21];
               floatValArr62[11] = floatValArr65[11] + floatValArr65[20];
               floatValArr62[12] = floatValArr65[12] + floatValArr65[19];
               floatValArr62[13] = floatValArr65[13] + floatValArr65[18];
               floatValArr62[14] = floatValArr65[14] + floatValArr65[17];
               floatValArr62[15] = floatValArr65[15] + floatValArr65[16];
               floatValArr63[0] = floatValArr62[0] + floatValArr62[15];
               floatValArr63[1] = floatValArr62[1] + floatValArr62[14];
               floatValArr63[2] = floatValArr62[2] + floatValArr62[13];
               floatValArr63[3] = floatValArr62[3] + floatValArr62[12];
               floatValArr63[4] = floatValArr62[4] + floatValArr62[11];
               floatValArr63[5] = floatValArr62[5] + floatValArr62[10];
               floatValArr63[6] = floatValArr62[6] + floatValArr62[9];
               floatValArr63[7] = floatValArr62[7] + floatValArr62[8];
               floatValArr63[8] = (floatValArr62[0] - floatValArr62[15]) * factor13;
               floatValArr63[9] = (floatValArr62[1] - floatValArr62[14]) * factor7;
               floatValArr63[10] = (floatValArr62[2] - floatValArr62[13]) * factor14;
               floatValArr63[11] = (floatValArr62[3] - floatValArr62[12]) * factor6;
               floatValArr63[12] = (floatValArr62[4] - floatValArr62[11]) * factor26;
               floatValArr63[13] = (floatValArr62[5] - floatValArr62[10]) * factor2;
               floatValArr63[14] = (floatValArr62[6] - floatValArr62[9]) * factor19;
               floatValArr63[15] = (floatValArr62[7] - floatValArr62[8]) * factor32;
               floatValArr62[0] = floatValArr63[0] + floatValArr63[7];
               floatValArr62[1] = floatValArr63[1] + floatValArr63[6];
               floatValArr62[2] = floatValArr63[2] + floatValArr63[5];
               floatValArr62[3] = floatValArr63[3] + floatValArr63[4];
               floatValArr62[4] = (floatValArr63[0] - floatValArr63[7]) * factor22;
               floatValArr62[5] = (floatValArr63[1] - floatValArr63[6]) * factor8;
               floatValArr62[6] = (floatValArr63[2] - floatValArr63[5]) * factor25;
               floatValArr62[7] = (floatValArr63[3] - floatValArr63[4]) * factor29;
               floatValArr62[8] = floatValArr63[8] + floatValArr63[15];
               floatValArr62[9] = floatValArr63[9] + floatValArr63[14];
               floatValArr62[10] = floatValArr63[10] + floatValArr63[13];
               floatValArr62[11] = floatValArr63[11] + floatValArr63[12];
               floatValArr62[12] = (floatValArr63[8] - floatValArr63[15]) * factor22;
               floatValArr62[13] = (floatValArr63[9] - floatValArr63[14]) * factor8;
               floatValArr62[14] = (floatValArr63[10] - floatValArr63[13]) * factor25;
               floatValArr62[15] = (floatValArr63[11] - floatValArr63[12]) * factor29;
               floatValArr63[0] = floatValArr62[0] + floatValArr62[3];
               floatValArr63[1] = floatValArr62[1] + floatValArr62[2];
               floatValArr63[2] = (floatValArr62[0] - floatValArr62[3]) * factor21;
               floatValArr63[3] = (floatValArr62[1] - floatValArr62[2]) * factor28;
               floatValArr63[4] = floatValArr62[4] + floatValArr62[7];
               floatValArr63[5] = floatValArr62[5] + floatValArr62[6];
               floatValArr63[6] = (floatValArr62[4] - floatValArr62[7]) * factor21;
               floatValArr63[7] = (floatValArr62[5] - floatValArr62[6]) * factor28;
               floatValArr63[8] = floatValArr62[8] + floatValArr62[11];
               floatValArr63[9] = floatValArr62[9] + floatValArr62[10];
               floatValArr63[10] = (floatValArr62[8] - floatValArr62[11]) * factor21;
               floatValArr63[11] = (floatValArr62[9] - floatValArr62[10]) * factor28;
               floatValArr63[12] = floatValArr62[12] + floatValArr62[15];
               floatValArr63[13] = floatValArr62[13] + floatValArr62[14];
               floatValArr63[14] = (floatValArr62[12] - floatValArr62[15]) * factor21;
               floatValArr63[15] = (floatValArr62[13] - floatValArr62[14]) * factor28;
               floatValArr62[0] = floatValArr63[0] + floatValArr63[1];
               floatValArr62[1] = (floatValArr63[0] - floatValArr63[1]) * factor15;
               floatValArr62[2] = floatValArr63[2] + floatValArr63[3];
               floatValArr62[3] = (floatValArr63[2] - floatValArr63[3]) * factor15;
               floatValArr62[4] = floatValArr63[4] + floatValArr63[5];
               floatValArr62[5] = (floatValArr63[4] - floatValArr63[5]) * factor15;
               floatValArr62[6] = floatValArr63[6] + floatValArr63[7];
               floatValArr62[7] = (floatValArr63[6] - floatValArr63[7]) * factor15;
               floatValArr62[8] = floatValArr63[8] + floatValArr63[9];
               floatValArr62[9] = (floatValArr63[8] - floatValArr63[9]) * factor15;
               floatValArr62[10] = floatValArr63[10] + floatValArr63[11];
               floatValArr62[11] = (floatValArr63[10] - floatValArr63[11]) * factor15;
               floatValArr62[12] = floatValArr63[12] + floatValArr63[13];
               floatValArr62[13] = (floatValArr63[12] - floatValArr63[13]) * factor15;
               floatValArr62[14] = floatValArr63[14] + floatValArr63[15];
               floatValArr62[15] = (floatValArr63[14] - floatValArr63[15]) * factor15;
               floatValArr61[19] = -(floatValArr61[4] = (floatValArr61[12] = floatValArr62[7]) + floatValArr62[5]) - floatValArr62[6];
               floatValArr61[27] = -floatValArr62[6] - floatValArr62[7] - floatValArr62[4];
               floatValArr61[6] = (floatValArr61[10] = (floatValArr61[14] = floatValArr62[15]) + floatValArr62[11]) + floatValArr62[13];
               floatValArr61[17] = -(floatValArr61[2] = floatValArr62[15] + floatValArr62[13] + floatValArr62[9]) - floatValArr62[14];
               float amountF;
               floatValArr61[21] = (amountF = -floatValArr62[14] - floatValArr62[15] - floatValArr62[10] - floatValArr62[11]) - floatValArr62[13];
               floatValArr61[29] = -floatValArr62[14] - floatValArr62[15] - floatValArr62[12] - floatValArr62[8];
               floatValArr61[25] = amountF - floatValArr62[12];
               floatValArr61[31] = -floatValArr62[0];
               floatValArr61[0] = floatValArr62[1];
               floatValArr61[23] = -(floatValArr61[8] = floatValArr62[3]) - floatValArr62[2];
               floatValArr62[0] = (floatValArr65[0] - floatValArr65[31]) * factor30;
               floatValArr62[1] = (floatValArr65[1] - floatValArr65[30]) * factor23;
               floatValArr62[2] = (floatValArr65[2] - floatValArr65[29]) * factor18;
               floatValArr62[3] = (floatValArr65[3] - floatValArr65[28]) * factor9;
               floatValArr62[4] = (floatValArr65[4] - floatValArr65[27]) * factor17;
               floatValArr62[5] = (floatValArr65[5] - floatValArr65[26]) * factor11;
               floatValArr62[6] = (floatValArr65[6] - floatValArr65[25]) * factor3;
               floatValArr62[7] = (floatValArr65[7] - floatValArr65[24]) * factor31;
               floatValArr62[8] = (floatValArr65[8] - floatValArr65[23]) * factor5;
               floatValArr62[9] = (floatValArr65[9] - floatValArr65[22]) * factor;
               floatValArr62[10] = (floatValArr65[10] - floatValArr65[21]) * factor16;
               floatValArr62[11] = (floatValArr65[11] - floatValArr65[20]) * factor20;
               floatValArr62[12] = (floatValArr65[12] - floatValArr65[19]) * factor27;
               floatValArr62[13] = (floatValArr65[13] - floatValArr65[18]) * factor4;
               floatValArr62[14] = (floatValArr65[14] - floatValArr65[17]) * factor10;
               floatValArr62[15] = (floatValArr65[15] - floatValArr65[16]) * factor24;
               floatValArr63[0] = floatValArr62[0] + floatValArr62[15];
               floatValArr63[1] = floatValArr62[1] + floatValArr62[14];
               floatValArr63[2] = floatValArr62[2] + floatValArr62[13];
               floatValArr63[3] = floatValArr62[3] + floatValArr62[12];
               floatValArr63[4] = floatValArr62[4] + floatValArr62[11];
               floatValArr63[5] = floatValArr62[5] + floatValArr62[10];
               floatValArr63[6] = floatValArr62[6] + floatValArr62[9];
               floatValArr63[7] = floatValArr62[7] + floatValArr62[8];
               floatValArr63[8] = (floatValArr62[0] - floatValArr62[15]) * factor13;
               floatValArr63[9] = (floatValArr62[1] - floatValArr62[14]) * factor7;
               floatValArr63[10] = (floatValArr62[2] - floatValArr62[13]) * factor14;
               floatValArr63[11] = (floatValArr62[3] - floatValArr62[12]) * factor6;
               floatValArr63[12] = (floatValArr62[4] - floatValArr62[11]) * factor26;
               floatValArr63[13] = (floatValArr62[5] - floatValArr62[10]) * factor2;
               floatValArr63[14] = (floatValArr62[6] - floatValArr62[9]) * factor19;
               floatValArr63[15] = (floatValArr62[7] - floatValArr62[8]) * factor32;
               floatValArr62[0] = floatValArr63[0] + floatValArr63[7];
               floatValArr62[1] = floatValArr63[1] + floatValArr63[6];
               floatValArr62[2] = floatValArr63[2] + floatValArr63[5];
               floatValArr62[3] = floatValArr63[3] + floatValArr63[4];
               floatValArr62[4] = (floatValArr63[0] - floatValArr63[7]) * factor22;
               floatValArr62[5] = (floatValArr63[1] - floatValArr63[6]) * factor8;
               floatValArr62[6] = (floatValArr63[2] - floatValArr63[5]) * factor25;
               floatValArr62[7] = (floatValArr63[3] - floatValArr63[4]) * factor29;
               floatValArr62[8] = floatValArr63[8] + floatValArr63[15];
               floatValArr62[9] = floatValArr63[9] + floatValArr63[14];
               floatValArr62[10] = floatValArr63[10] + floatValArr63[13];
               floatValArr62[11] = floatValArr63[11] + floatValArr63[12];
               floatValArr62[12] = (floatValArr63[8] - floatValArr63[15]) * factor22;
               floatValArr62[13] = (floatValArr63[9] - floatValArr63[14]) * factor8;
               floatValArr62[14] = (floatValArr63[10] - floatValArr63[13]) * factor25;
               floatValArr62[15] = (floatValArr63[11] - floatValArr63[12]) * factor29;
               floatValArr63[0] = floatValArr62[0] + floatValArr62[3];
               floatValArr63[1] = floatValArr62[1] + floatValArr62[2];
               floatValArr63[2] = (floatValArr62[0] - floatValArr62[3]) * factor21;
               floatValArr63[3] = (floatValArr62[1] - floatValArr62[2]) * factor28;
               floatValArr63[4] = floatValArr62[4] + floatValArr62[7];
               floatValArr63[5] = floatValArr62[5] + floatValArr62[6];
               floatValArr63[6] = (floatValArr62[4] - floatValArr62[7]) * factor21;
               floatValArr63[7] = (floatValArr62[5] - floatValArr62[6]) * factor28;
               floatValArr63[8] = floatValArr62[8] + floatValArr62[11];
               floatValArr63[9] = floatValArr62[9] + floatValArr62[10];
               floatValArr63[10] = (floatValArr62[8] - floatValArr62[11]) * factor21;
               floatValArr63[11] = (floatValArr62[9] - floatValArr62[10]) * factor28;
               floatValArr63[12] = floatValArr62[12] + floatValArr62[15];
               floatValArr63[13] = floatValArr62[13] + floatValArr62[14];
               floatValArr63[14] = (floatValArr62[12] - floatValArr62[15]) * factor21;
               floatValArr63[15] = (floatValArr62[13] - floatValArr62[14]) * factor28;
               floatValArr62[0] = floatValArr63[0] + floatValArr63[1];
               floatValArr62[1] = (floatValArr63[0] - floatValArr63[1]) * factor15;
               floatValArr62[2] = floatValArr63[2] + floatValArr63[3];
               floatValArr62[3] = (floatValArr63[2] - floatValArr63[3]) * factor15;
               floatValArr62[4] = floatValArr63[4] + floatValArr63[5];
               floatValArr62[5] = (floatValArr63[4] - floatValArr63[5]) * factor15;
               floatValArr62[6] = floatValArr63[6] + floatValArr63[7];
               floatValArr62[7] = (floatValArr63[6] - floatValArr63[7]) * factor15;
               floatValArr62[8] = floatValArr63[8] + floatValArr63[9];
               floatValArr62[9] = (floatValArr63[8] - floatValArr63[9]) * factor15;
               floatValArr62[10] = floatValArr63[10] + floatValArr63[11];
               floatValArr62[11] = (floatValArr63[10] - floatValArr63[11]) * factor15;
               floatValArr62[12] = floatValArr63[12] + floatValArr63[13];
               floatValArr62[13] = (floatValArr63[12] - floatValArr63[13]) * factor15;
               floatValArr62[14] = floatValArr63[14] + floatValArr63[15];
               floatValArr62[15] = (floatValArr63[14] - floatValArr63[15]) * factor15;
               floatValArr61[5] = (floatValArr61[11] = (floatValArr61[13] = (floatValArr61[15] = floatValArr62[15]) + floatValArr62[7]) + floatValArr62[11]) + floatValArr62[5] + floatValArr62[13];
               floatValArr61[7] = (floatValArr61[9] = floatValArr62[15] + floatValArr62[11] + floatValArr62[3]) + floatValArr62[13];
               floatValArr61[16] = -(floatValArr61[1] = (amountF = floatValArr62[13] + floatValArr62[15] + floatValArr62[9]) + floatValArr62[1]) - floatValArr62[14];
               floatValArr61[18] = -(floatValArr61[3] = amountF + floatValArr62[5] + floatValArr62[7]) - floatValArr62[6] - floatValArr62[14];
               floatValArr61[22] = (amountF = -floatValArr62[10] - floatValArr62[11] - floatValArr62[14] - floatValArr62[15]) - floatValArr62[13] - floatValArr62[2] - floatValArr62[3];
               floatValArr61[20] = amountF - floatValArr62[13] - floatValArr62[5] - floatValArr62[6] - floatValArr62[7];
               floatValArr61[24] = amountF - floatValArr62[12] - floatValArr62[2] - floatValArr62[3];
               float amountF2;
               floatValArr61[26] = amountF - floatValArr62[12] - (amountF2 = floatValArr62[4] + floatValArr62[6] + floatValArr62[7]);
               floatValArr61[30] = (amountF = -floatValArr62[8] - floatValArr62[12] - floatValArr62[14] - floatValArr62[15]) - floatValArr62[0];
               floatValArr61[28] = amountF - amountF2;
               float[] floatValArr66 = floatValArr61;
               float[] floatValArr67 = this.floatValueArray2;
               floatValArr67[0 + this.count2] = floatValArr66[0];
               floatValArr67[16 + this.count2] = floatValArr66[1];
               floatValArr67[32 + this.count2] = floatValArr66[2];
               floatValArr67[48 + this.count2] = floatValArr66[3];
               floatValArr67[64 + this.count2] = floatValArr66[4];
               floatValArr67[80 + this.count2] = floatValArr66[5];
               floatValArr67[96 + this.count2] = floatValArr66[6];
               floatValArr67[112 + this.count2] = floatValArr66[7];
               floatValArr67[128 + this.count2] = floatValArr66[8];
               floatValArr67[144 + this.count2] = floatValArr66[9];
               floatValArr67[160 + this.count2] = floatValArr66[10];
               floatValArr67[176 + this.count2] = floatValArr66[11];
               floatValArr67[192 + this.count2] = floatValArr66[12];
               floatValArr67[208 + this.count2] = floatValArr66[13];
               floatValArr67[224 + this.count2] = floatValArr66[14];
               floatValArr67[240 + this.count2] = floatValArr66[15];
               floatValArr67[256 + this.count2] = 0.0F;
               floatValArr67[272 + this.count2] = -floatValArr66[15];
               floatValArr67[288 + this.count2] = -floatValArr66[14];
               floatValArr67[304 + this.count2] = -floatValArr66[13];
               floatValArr67[320 + this.count2] = -floatValArr66[12];
               floatValArr67[336 + this.count2] = -floatValArr66[11];
               floatValArr67[352 + this.count2] = -floatValArr66[10];
               floatValArr67[368 + this.count2] = -floatValArr66[9];
               floatValArr67[384 + this.count2] = -floatValArr66[8];
               floatValArr67[400 + this.count2] = -floatValArr66[7];
               floatValArr67[416 + this.count2] = -floatValArr66[6];
               floatValArr67[432 + this.count2] = -floatValArr66[5];
               floatValArr67[448 + this.count2] = -floatValArr66[4];
               floatValArr67[464 + this.count2] = -floatValArr66[3];
               floatValArr67[480 + this.count2] = -floatValArr66[2];
               floatValArr67[496 + this.count2] = -floatValArr66[1];
               return;
         } else {
            floatValArr64 = floatValArr61;
         }

         floatValArr64[value] = 0.0F;
         value--;
      }
   }

   private void updateMp3OutputBuffer18(Mp3OutputBuffer mp3OutputBuffer) {
      switch (this.count2) {
         case 0:
            this.updateMp3OutputBuffer7(mp3OutputBuffer);
            break;
         case 1:
            this.updateMp3OutputBuffer10(mp3OutputBuffer);
            break;
         case 2:
            this.updateMp3OutputBuffer2(mp3OutputBuffer);
            break;
         case 3:
            this.updateMp3OutputBuffer15(mp3OutputBuffer);
            break;
         case 4:
            this.updateMp3OutputBuffer(mp3OutputBuffer);
            break;
         case 5:
            this.updateMp3OutputBuffer6(mp3OutputBuffer);
            break;
         case 6:
            this.updateMp3OutputBuffer12(mp3OutputBuffer);
            break;
         case 7:
            this.updateMp3OutputBuffer11(mp3OutputBuffer);
            break;
         case 8:
            this.updateMp3OutputBuffer16(mp3OutputBuffer);
            break;
         case 9:
            this.updateMp3OutputBuffer9(mp3OutputBuffer);
            break;
         case 10:
            this.updateMp3OutputBuffer3(mp3OutputBuffer);
            break;
         case 11:
            this.updateMp3OutputBuffer8(mp3OutputBuffer);
            break;
         case 12:
            this.updateMp3OutputBuffer14(mp3OutputBuffer);
            break;
         case 13:
            this.updateMp3OutputBuffer17(mp3OutputBuffer);
            break;
         case 14:
            this.updateMp3OutputBuffer13(mp3OutputBuffer);
            break;
         case 15:
            this.updateMp3OutputBuffer5(mp3OutputBuffer);
      }

      if (mp3OutputBuffer != null) {
         mp3OutputBuffer.handleIndex(this.count, this.floatValueArray3);
      }
   }
}
