package intent.zeroday.module.impl.movement;

import java.util.ArrayList;
import net.minecraft.util.Vec3;

// $VF: synthetic class
public final class Fly$Vec3Entry {
   public transient double yCoord;
   public transient Vec3 vec3;
   public transient double xCoord;
   public transient double zCoord;
   public transient Vec3 vec32;
   public transient Vec3 vec33;
   transient Fly fly;

   public Vec3 transformVec3(Vec3 vec, Vec3 vec2) {
      double amountD = (vec.xCoord + vec.yCoord) / (2.0);
      double amountD2 = (vec.yCoord + vec2.yCoord) / (2.0);
      double amountD3 = (vec.zCoord + vec2.zCoord) / (2.0);
      return new Vec3(amountD, amountD2, amountD3);
   }

   public Vec3 getVec33() {
      return this.vec33;
   }

   public double getXCoord() {
      return this.xCoord;
   }

   public ArrayList<Vec3> resolveArrayList(double amountD) {
      int value = (int)(this.getVec33().distanceTo(this.getVec32()) / amountD) + 1;
      return this.resolveArrayList2(value);
   }

   public double getYCoord() {
      return this.yCoord;
   }

   public double getZCoord() {
      return this.zCoord;
   }

   public Fly$Vec3Entry(Fly fly2, Vec3 vec4, float amountF, float amountF2, double amountD) {
      this.fly = fly2;
      
      this.vec33 = vec4;
      double amountD2 = Math.sin(Math.toRadians(amountF)) * Math.cos(Math.toRadians(amountF2));
      double sinVal = Math.sin(Math.toRadians(amountF2));
      double amountD3 = Math.cos(Math.toRadians(amountF)) * Math.cos(Math.toRadians(amountF2));
      double amountD4 = amountD2 * amountD + vec4.xCoord;
      double amountD5 = sinVal * amountD + vec4.yCoord;
      double amountD6 = amountD3 * amountD + vec4.zCoord;
      this.vec32 = new Vec3(amountD4, amountD5, amountD6);
      this.handleVec3(this.vec33, this.vec32);
   }

   public Vec3 getVec32() {
      return this.vec32;
   }

   public void handleVec3(Vec3 vec5, Vec3 vec6) {
      this.vec3 = this.transformVec3(vec5, vec6);
      this.xCoord = vec6.xCoord - vec5.xCoord;
      this.yCoord = vec6.yCoord - vec5.yCoord;
      this.zCoord = vec6.zCoord - vec5.zCoord;
   }

   public Fly$Vec3Entry(Fly fly3, Vec3 vec7, Vec3 vec8) {
      this.fly = fly3;
      
      this.vec33 = vec7;
      this.vec32 = vec8;
      this.handleVec3(vec7, vec8);
   }

   public double resolveDistance(Vec3 vec9, Vec3 vec10) {
      return vec9.distanceTo(vec10);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public ArrayList<Vec3> resolveArrayList2(int value) {
      
      ArrayList list = new ArrayList();
      double xCoord = this.getXCoord();
      value--;
      double amountD = xCoord / value;
      double amountD2 = this.getYCoord() / value;
      double amountD3 = this.getZCoord() / value;
      int value2 = 0;
      
      if ((value2 > value)) {
         return list;
      }

      do {
         double amountD4 = amountD * value2;
         double amountD5 = amountD2 * value2;
         double amountD6 = amountD3 * value2;
         list.add(new Vec3(this.getVec33().xCoord + amountD4, this.getVec33().yCoord + amountD5, this.getVec33().zCoord + amountD6));
      } while (++value2 <= value);

      return list;
   }
}
