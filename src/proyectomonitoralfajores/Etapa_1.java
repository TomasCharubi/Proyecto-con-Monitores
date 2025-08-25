package proyectomonitoralfajores;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author tomas
 */
public class Etapa_1 implements Runnable {

    Monitor etapa;

    public Etapa_1(Monitor etapa) {
        this.etapa = etapa;
    }

    @Override
    public void run() {
        //SOLO QUIERO 3 ALFAJORES
        for (int i = 0; i < 3; i++) {
            try {
                etapa.hornearAlfajor();
                etapa.bañarAlfajores();
            } catch (InterruptedException ex) {
                Logger.getLogger(Etapa_1.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

}
