package es.etg.psp;

public class Tienda {

    public static final int TOTAL = 10;
    public static void main(String[] args) {

        Exposicion exposicion = new Exposicion();

        Alfarero alfarero = new Alfarero(exposicion);
        Vendedor vendedor = new Vendedor(exposicion);

        alfarero.start();
        vendedor.start();

    }
        
}
