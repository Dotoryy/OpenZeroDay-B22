package intent.zeroday.util.module;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class HypixelLvlN5zigCape {
   @SerializedName("hypixel.lvl")
   @Expose
   private int hypixelLvl;
   @Expose
   @SerializedName("5zig.cape")
   private boolean v5zigCape;
   
   @Expose
   @SerializedName("mineplex.rank")
   private String mineplexRank;
   @SerializedName("labymod.cape")
   @Expose
   private boolean labymodCape;
   @Expose
   @SerializedName("mineplex.lvl")
   private int mineplexLvl;
   @SerializedName("hypixel.rank")
   @Expose
   private String hypixelRank;

   public int getHypixelLvl() {
      return this.hypixelLvl;
   }

   @Override
   public String toString() {
      return String.format(
         "AccountDetails[%s:%s:%s:%s:%s:%s]", this.hypixelLvl, this.hypixelRank, this.mineplexLvl, this.mineplexRank, this.labymodCape, this.v5zigCape
      );
   }

   public boolean isV5zigCape() {
      return this.v5zigCape;
   }

   public String getMineplexRank() {
      return this.mineplexRank;
   }

   

   public boolean isLabymodCape() {
      return this.labymodCape;
   }

   public int getMineplexLvl() {
      return this.mineplexLvl;
   }

   

   public String getHypixelRank() {
      return this.hypixelRank;
   }
}
