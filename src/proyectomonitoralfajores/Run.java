package proyectomonitoralfajores;

/**
 *
 * @author tomas
 */
public class Run {

    public static void main(String[] args) {
        //Creo la variable tipo monitor.
        Monitor m = new Monitor();
        //Mando 2 hilos a trabajar(si o si).
        Thread hilo1 = new Thread(new Etapa_1(m));
        Thread hilo2 = new Thread(new Etapa_2(m));
        //Los ejecuto
        hilo1.start();
        hilo2.start();
    }
}
