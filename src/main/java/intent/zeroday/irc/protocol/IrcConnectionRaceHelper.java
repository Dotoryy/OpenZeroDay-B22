package intent.zeroday.irc.protocol;

import java.util.Vector;

public final class IrcConnectionRaceHelper {
   private transient Vector vector = new Vector();
   

   public void updateObject(Object target) {
      synchronized (this.vector) {
         this.vector.addElement(target);
         this.vector.notify();
      }
   }

   

   public boolean isActive() {
      
      int value = this.getIndex();
      if (value != 0) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public void updateObject2(Object target) {
      synchronized (this.vector) {
         this.vector.insertElementAt(target, 0);
         this.vector.notify();
      }
   }

   

   public void updateState() {
      synchronized (this.vector) {
         this.vector.removeAllElements();
      }
   }

   public Object getObject() {
        
        Object target = null;
        Vector vector = this.vector;
        synchronized (vector) {
            if (this.vector.size() == 0) {
                try {
                    this.vector.wait();
                }
                catch (InterruptedException interruptedException) {
                    return null;
                }
            }
            try {
                target = this.vector.firstElement();
                this.vector.removeElementAt(0);
            }
            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                throw new InternalError("Race hazard in Queue object.");
            }
            return target;
        }
    }

   public int getIndex() {
      return this.vector.size();
   }
}
