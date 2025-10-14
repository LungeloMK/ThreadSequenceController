
package loe_pt2;

import za.ac.tut.bath.BathThread;
import za.ac.tut.eat.EatThread;
import za.ac.tut.up.WakeUpThread;

public class LOE_Pt2 {
    
    // Shared flags to control the sequence of actions
    public static boolean isWake = false;
    public static boolean isBathed = false;

    public static void main(String[] args) {
        
        // Create threads for each activity
        Thread t1 = new Thread(new WakeUpThread());
        Thread t2 = new Thread(new BathingThread());
        Thread t3 = new Thread(new EatThread());

        // Assign priorities (optional, just to emphasize order)
        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MIN_PRIORITY);

        // Start all threads
        t1.start();
        t2.start();
        t3.start();
      
    }
    
}

