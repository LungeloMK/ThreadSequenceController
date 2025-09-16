
package za.ac.tut.bath;

import java.util.logging.Level;
import java.util.logging.Logger;
import loe_pt2.LOE_Pt2;

public class BathThread implements Runnable{

    @Override
    public void run() {
        
        synchronized (LOE_Pt2.class) {

            while (LOE_Pt2.isAwake== false) {                
                try {
                    LOE_Pt2.class.wait();
                    System.out.println("Start Bathing");
                    LOE_Pt2.hasBathed =true;
                    System.out.println("Done Bathing");
                    LOE_Pt2.class.notifyAll();
                } catch (InterruptedException ex) {
                    Logger.getLogger(BathThread.class.getName()).log(Level.SEVERE, null, ex);
                }
            }

        }
   
    }
    
}
