package baritone.api.event;

public enum PathCalcEvent {
   @com.google.gson.annotations.SerializedName("wY1IDyjPF62jednNIZZa") DISCARD_NEXT,
   @com.google.gson.annotations.SerializedName("AMwtKGfvzgdobtjmjc") NEXT_SEGMENT_CALC_STARTED,
   @com.google.gson.annotations.SerializedName("wY1IDyjPF") NEXT_CALC_FAILED,
   @com.google.gson.annotations.SerializedName("AMwtKG") CALC_FAILED,
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") CALC_FINISHED_NOW_EXECUTING,
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jguzpujkrqgvzajwxtd") CONTINUING_ONTO_PLANNED_NEXT,
   @com.google.gson.annotations.SerializedName("jwvoxjbsxaajht") CANCELED,
   @com.google.gson.annotations.SerializedName("PJBpSG3xmzdDO2") AT_GOAL,
   @com.google.gson.annotations.SerializedName("hrmikrlnmnhyj") SPLICING_ONTO_NEXT_EARLY,
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jg") NEXT_SEGMENT_CALC_FINISHED,
   @com.google.gson.annotations.SerializedName("PJBpSG3xmzdDO25134669") PATH_FINISHED_NEXT_STILL_CALCULATING,
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") CALC_STARTED;

   static {
      String[] textArr = new String[]{
         "NEXT_SEGMENT_CALC_STARTED",
         "DISCARD_NEXT",
         "CALC_STARTED",
         "SPLICING_ONTO_NEXT_EARLY",
         "PATH_FINISHED_NEXT_STILL_CALCULATING",
         "NEXT_CALC_FAILED",
         "CALC_FAILED",
         "AT_GOAL",
         "CANCELED",
         "NEXT_SEGMENT_CALC_FINISHED",
         "CONTINUING_ONTO_PLANNED_NEXT",
         "CALC_FINISHED_NOW_EXECUTING"
      };
   }
}
