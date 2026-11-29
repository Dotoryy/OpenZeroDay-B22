package baritone.api.utils;
import baritone.api.event.BaritoneEventState;
import baritone.api.event.PlayerUpdateEvent;
import baritone.api.event.RotationMovePhase;
import baritone.api.event.RotationMoveStateEvent;
import baritone.api.movement.ILookBehavior;


import baritone.pathing.BaritoneCore;

public final class BaritonePitchHelperHelper extends BaritoneBaritoneApiUtil implements ILookBehavior {
   private static int[] intValueArray;
   private transient float targetYaw;
   private transient PlayerRotation playerRotation;
   private transient boolean hasValue;

   public void updateState2() {
      if (this.playerRotation != null) {
         this.playerContext.player().rotationYaw = this.playerRotation.getYaw();
      }
   }

   public BaritonePitchHelperHelper(BaritoneCore baritone) {
      super(baritone);
   }

   @Override
   public void onRotationMoveState(RotationMoveStateEvent rotationMoveStateEvent) {
      if (this.playerRotation != null) {
         rotationMoveStateEvent.setFactor(this.playerRotation.getYaw());
         if (!BaritoneCore.getBaritoneSettings().antiCheatCompatibility.value
            && rotationMoveStateEvent.getRotationMovePhase() == RotationMovePhase.MOTION_UPDATE
            && !this.hasValue) {
            this.playerRotation = null;
         }
      }
   }

   private void updateState3() {
      if (this.playerContext.player().rotationPitch < -20.0F) {
         this.playerContext.player().rotationPitch++;
      } else if (this.playerContext.player().rotationPitch > 10.0F) {
         this.playerContext.player().rotationPitch--;
      }
   }

   @Override
   public void onPlayerUpdate(PlayerUpdateEvent playerUpdateEvent) {
      
      if (this.playerRotation != null) {
         if (BaritoneCore.getBaritoneSettings().antiCheatCompatibility.value && !this.hasValue) {
            switch (getIndexArray()[playerUpdateEvent.getBaritoneEventState().ordinal()]) {
               case 1:
                  if (this.hasValue) {
                     this.playerContext.player().rotationYaw = this.playerRotation.getYaw();
                     float pitch = this.playerContext.player().rotationPitch;
                     float pitch2 = this.playerRotation.getPitch();
                     this.playerContext.player().rotationPitch = pitch2;
                     if (pitch2 == pitch && !BaritoneCore.getBaritoneSettings().freeLook.value) {
                        this.updateState3();
                     }

                     this.playerRotation = null;
                  } else {
                     this.updateState3();
                  }

                  this.targetYaw = this.playerContext.player().rotationYaw;
                  this.playerContext.player().rotationYaw = this.playerRotation.getYaw();
                  break;
               case 2:
                  this.playerContext.player().rotationYaw = this.targetYaw;
                  this.playerRotation = null;
            }
         } else {
            switch (getIndexArray()[playerUpdateEvent.getBaritoneEventState().ordinal()]) {
               case 1:
                  if (this.hasValue) {
                     this.playerContext.player().rotationYaw = this.playerRotation.getYaw();
                     float pitch3 = this.playerContext.player().rotationPitch;
                     float pitch4 = this.playerRotation.getPitch();
                     this.playerContext.player().rotationPitch = pitch4;
                     if (pitch4 == pitch3 && !BaritoneCore.getBaritoneSettings().freeLook.value) {
                        this.updateState3();
                     }

                     this.playerRotation = null;
                  } else {
                     this.updateState3();
                  }
               case 2:
            }
         }
      }
   }

   public static final int[] getIndexArray() {
      if (intValueArray != null) {
         return intValueArray;
      }

      int[] intValArr = new int[BaritoneEventState.values().length];

      try {
         intValArr[BaritoneEventState.POST.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         intValArr[BaritoneEventState.PRE.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      intValueArray = intValArr;
      return intValArr;
   }

   @Override
   public void handlePlayerRotation(PlayerRotation playerRotation, boolean enabled) {
      this.playerRotation = playerRotation;
      this.hasValue = enabled || !BaritoneCore.getBaritoneSettings().freeLook.value;
   }
}
