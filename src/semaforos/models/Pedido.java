package semaforos.models;

public class Pedido {
    private final int id;
    private final String cleinte;
    private final double total;
    public Pedido(int id, String cleinte, double total) {
        this.id = id;
        this.cleinte = cleinte;
        this.total = total;
    }
    

    public int getId() {
        return id;
    }


    public String getCleinte() {
        return cleinte;
    }


    public double getTotal() {
        return total;
    }

    public void validar() throws InterruptedException{
        System.out.println(this + " Validar datod");

        Thread.sleep(id * 500L);
        System.out.println(this + "->Valudado");
    }

    public void facturar() throws InterruptedException{
        System.out.println(this + " Generando factura");

        Thread.sleep(1000);
        System.out.println(this + "->Factura Generada ");
    }


    @Override
    public String toString() {
        return "Pedido [id->" + id + ", cleinte->" + cleinte ;
    }

    



    
    
}
