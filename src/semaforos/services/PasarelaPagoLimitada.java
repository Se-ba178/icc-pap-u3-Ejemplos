package semaforos.services;

import java.util.concurrent.Semaphore;

import semaforos.models.Pedido;

public class PasarelaPagoLimitada extends PasarelaPago {

    private final Semaphore semaforo ;

    public PasarelaPagoLimitada(int capacidad
    ){
        semaforo = new Semaphore(capacidad);
    }

    @Override
    public boolean procesar(Pedido pedido) throws InterruptedException {
        System.out.println(pedido + " -> Solicitar permiso");
        //adquirir un permiso de uso 
        // si no existe le tocara esperar
        semaforo.acquire();

        try {
            System.out.println(pedido + " -> Permiso adquirido ");
            //reutilizar el proceso del PADRE
            return super.procesar(pedido);
        } finally {
            semaforo.release();
            System.out.println(pedido + " -> Permiso devuelto ");
        }
    }

    public  int getPermisosDisponibles(){
        return semaforo.availablePermits();
    }
    
}
