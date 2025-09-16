
package loe_pt2;

import za.ac.tut.bath.BathThread;
import za.ac.tut.eat.EatThread;
import za.ac.tut.up.WakeUpThread;

public class LOE_Pt2 {
     // wake up 
      // bath
      //eat
    //Resource
   public static boolean isAwake = false;
    public static boolean hasBathed = false;
    
    public static void main(String[] args) {
        
        Thread t1 = new Thread(new WakeUpThread());
        Thread t2 = new Thread(new BathThread());
        Thread t3 = new Thread(new EatThread());
     
         t1.setPriority(Thread.MAX_PRIORITY);
         t2.setPriority(Thread.NORM_PRIORITY);
         t3.setPriority(Thread.MIN_PRIORITY);
         
         wake.start();
      
    }
    
}
