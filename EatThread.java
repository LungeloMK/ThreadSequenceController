
package za.ac.tut.eat;

import java.util.logging.Level;
import java.util.logging.Logger;
import loe_pt2.LOE_Pt2;
import za.ac.tut.bath.BathThread;


public class EatThread implements Runnable{

    @Override
    public void run() {
   
        
         synchronized (LOE_Pt2.class) {

            try {
                // Wait until bathing is finished
                while (!LOE_Pt2.isBathed) {
                    LOE_Pt2.class.wait();
                }

                // Now continue with eating
                System.out.println("Start eating");
                Thread.sleep(1000);
                System.out.println("Done eating");
            } catch (InterruptedException ex) {
                Logger.getLogger(EatThread.class.getName()).log(Level.SEVERE, null, ex);
            }
            }
    }
    
    }}

