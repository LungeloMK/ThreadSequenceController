
package za.ac.tut.eat;

import java.util.logging.Level;
import java.util.logging.Logger;
import loe_pt2.LOE_Pt2;
import za.ac.tut.bath.BathThread;


public class EatThread implements Runnable{

    @Override
    public void run() {
   
        
         synchronized (LOE_Pt2.class) {

            while (LOE_Pt2.hasBathed== false) {                
                try {
                    LOE_Pt2.class.wait();
                    System.out.println("Started Eating");
                    LOE_Pt2.hasBathed =true;
                    Thread.sleep(1000);
                    System.out.println("Done Eating");
                   
                } catch (InterruptedException ex) {
                    Logger.getLogger(BathThread.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
    }
    
    }}
