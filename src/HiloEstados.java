public class HiloEstados extends Thread  {

    public HiloEstados(String name){
        super(name);

    }

    @Override
    public void run() {
        System.out.println("Ejecutando en; " + Thread.currentThread().getClass());

        try {
            sleep(3000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    
}
