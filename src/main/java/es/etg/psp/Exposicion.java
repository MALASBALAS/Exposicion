package es.etg.psp;

public class Exposicion {
    private static final String HAY_VASIJA = " El alfarero ha dado una vasija ";
    private static final String SIN_VASIJA = " El vendedor ha vendido una vasija ";
    private static final int NUM_VASIJA = 10;

    private boolean vasijaExiste = false;
    private int numVasija = 0;


    public synchronized void colocarVasija(int vasija) throws InterruptedException{

        for (int i = 1; i < NUM_VASIJA; i++) { 
            if (vasijaExiste) {
                wait();
            }
            
        }

        numVasija = vasija;

        System.out.println(HAY_VASIJA + numVasija);
        vasijaExiste = true;

        notifyAll();
    }


    public synchronized void venderVasija(int vasija) throws InterruptedException{
        for (int i = 1; i < NUM_VASIJA; i++) { 
            if (!vasijaExiste) {
                wait();
            }
            
        }

        numVasija = vasija;

        System.out.println(SIN_VASIJA + numVasija);
        vasijaExiste = false;

        notifyAll(); 
    }



}
