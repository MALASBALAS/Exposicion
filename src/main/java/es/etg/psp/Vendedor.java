package es.etg.psp;

public class Vendedor extends Thread{
    private static final int MAX_VENTAS = 10;

    private int ventasHechas = 0;
    private Exposicion exposicion;


    public Vendedor(Exposicion e){
        exposicion = e;
    }

    @Override
    public void run(){
        while (ventasHechas < MAX_VENTAS) {
            try {
                exposicion.venderVasija(ventasHechas);
                ventasHechas++;
                Thread.sleep(100); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
