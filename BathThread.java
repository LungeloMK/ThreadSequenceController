
package za.ac.tut.bath;

import java.util.logging.Level;
import java.util.logging.Logger;
import loe_pt2.LOE_Pt2;

public class BathThread implements Runnable{

    @Override
    public void run() {
        
        synchronized (LOE_Pt2.class) {

 try {
                // Wait until the person is awake
                while (!LOE_Pt2.isWake) {
                    ThreadMainClass.class.wait();
                }

                // Now continue with bathing
                System.out.println("Start Bathing");
                Thread.sleep(1000);

                // Set flag that bathing is done
                LOE_Pt2.isBathed = true;
                System.out.println("Done Bathing");

                // Notify the next thread (EatThread)
                LOE_Pt2.class.notifyAll();
            } catch (InterruptedException ex) {
                Logger.getLogger(BathingThread.class.getName()).log(Level.SEVERE, null, ex);
            }
            }

        }
   
    }
    
}

