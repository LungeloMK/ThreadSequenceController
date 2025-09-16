
package za.ac.tut.up;

import loe_pt2.LOE_Pt2;

public class WakeUpThread implements Runnable {

    @Override
    public void run() {
     
     // 2 ways to tell that you are still buzy  1. LOCK
     
     //stop the thread from erasing against each other on the object
        synchronized (LOE_Pt2.class) {
            try {
                 System.out.println("A person is now awake");
            Thread.sleep(1000);
            
            LOE_Pt2.isAwake = true;
            System.out.println("Awaken!");
            
            LOE_Pt2.class.notifyAll();
            } catch (InterruptedException e) {
            }
           
        }
    }
    
}
