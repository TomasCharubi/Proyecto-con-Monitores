package proyectomonitoralfajores;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author tomas
 */
public class Etapa_2 implements Runnable {

    Monitor etapa;

    public Etapa_2(Monitor etapa) {
        this.etapa = etapa;
    }

    @Override
    public void run() {
        //SOLO QUIERO 3 ALFAJORES
        for (int i = 0; i < 3; i++) {
            try {
                etapa.unirAlfajores();
                etapa.envolverAlfajor();
            } catch (InterruptedException ex) {
                Logger.getLogger(Etapa_2.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

}
