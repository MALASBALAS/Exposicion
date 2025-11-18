package es.etg.psp;


public class Alfarero extends Thread {
    
    private static final int MAX_VENTAS = 10;

    private final Exposicion exposicion;
    private int vasijas = 0;

    public Alfarero(Exposicion e){
        exposicion = e;

    }
    
    @Override
    public void run(){
        while (vasijas < MAX_VENTAS) {
            try {
                exposicion.colocarVasija(vasijas);

                vasijas++;

                Thread.sleep(100); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }


}
