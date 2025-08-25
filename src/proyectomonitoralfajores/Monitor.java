package proyectomonitoralfajores;

import java.util.concurrent.locks.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author tomas
 */
public class Monitor {

    Lock llave;
    Condition A, B, C, D;
    private int ba, bh, bu, be;

    public Monitor() {
        llave = new ReentrantLock();
        A = llave.newCondition();
        B = llave.newCondition();
        C = llave.newCondition();
        D = llave.newCondition();
        ba = 0;
        bh = 0;
        bu = 0;
        be = 1;
    }

    public void hornearAlfajor() throws InterruptedException {
        llave.lock();
        try {
            if (be == 0) {
                try {
                    //Se estara ejecutando otra cosa.
                    A.await();
                } catch (InterruptedException ex) {
                    Logger.getLogger(Monitor.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            System.out.println("RECOJO EL ALFAJOR Y HORNEO");
            Thread.sleep(1300);
            //ACTUALIZO LAS BANDERAS Y BE EN CERO PARA QUE NO SE VUELVA EJECUTAR
            bh = 1;
            be = 0;
            B.signal();
        } finally {
            llave.unlock();
        }
    }

    public void unirAlfajores() throws InterruptedException {
        llave.lock();
        try {
            if (bh == 0) {
                try {
                    B.await();
                } catch (InterruptedException ex) {
                    Logger.getLogger(Monitor.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            System.out.println("UNIENDO LAS TAPAS DEL ALFAJOR");
            Thread.sleep(1300);
            //ACTUALIZO LAS BANDERAS Y BH EN CERO PARA QUE NO SE VUELVA A EJECUTAR
            bh = 0;
            bu = 1;
            C.signal();
        } finally {
            llave.unlock();
        }
    }

    public void bañarAlfajores() throws InterruptedException {
        llave.lock();
        try {
            if (bu == 0) {
                try {
                    C.await();
                } catch (InterruptedException ex) {
                    Logger.getLogger(Monitor.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            System.out.println("BAÑANDO EL ALFAJOR");
            Thread.sleep(1300);
            //ACTUALIZO LAS BANDERAS Y BU EN CERO PARA QUE NO SE VUELVA A EJECUTAR
            bu = 0;
            ba = 1;
            D.signal();
        } finally {
            llave.unlock();
        }
    }

    public void envolverAlfajor() throws InterruptedException {
        llave.lock();
        try {
            if (ba == 0) {
                try {
                    D.await();
                } catch (InterruptedException ex) {
                    Logger.getLogger(Monitor.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            System.out.println("---------------------");
            System.out.println("ENVOLVIENDO EL ALFAJOR");
            System.out.println("---------------------");
            Thread.sleep(1300);
            //ACTUALIZO LAS BANDERAS Y BA EN CERO PARA QUE NO SE VUELVA A EJECUTAR
            ba = 0;
            be = 1;
            A.signal();
        } finally {
            llave.unlock();
        }
    }
}
