
package za.ac.tut.up;

import loe_pt2.LOE_Pt2;

public class WakeUpThread implements Runnable {

    @Override
    public void run() {
     

     //stop the thread from erasing against each other on the object
        synchronized (LOE_Pt2.class) {
          try {
                System.out.println("The person is awake");
                Thread.sleep(1000);

                // Set flag to indicate the person is awake
                LOE_Pt2.isWake = true;
                System.out.println("Is awake");

                // Notify all waiting threads (like BathingThread)
                LOE_Pt2.class.notifyAll();
            } catch (InterruptedException e) {
                System.err.println("WakeUpThread was interrupted: " + e.getMessage());
            }
           
        }
    }
    
}

