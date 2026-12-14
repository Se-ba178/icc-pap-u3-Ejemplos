package semaforos;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import semaforos.models.Pedido;
import semaforos.services.PasarelaPago;
import semaforos.services.PasarelaPagoLimitada;

public class AppSemaforos {

    /**
     *  Garantizar el  acceso unico para que un hilo pueda usar una seccion critica en un momento determiando 
     * limitando la cantidad de hilos que puedan acceder a la seccion critica 
     * -Coordinar varios hilos para q comiencen de manera simulatanea 
     * -Actualizar componentes de operacionesa tomicas
     * -Combinar varios mecanismos de sincronizacion
     * @param args
     * @throws Exception
     */
    public static void main(String[] args) throws Exception{
        Pedido[] pedidos  = new Pedido[]{
            new Pedido(1, "Ana", 120.00),
            new Pedido(2, "Carlos", 85.50),
            new Pedido(3, "Maria", 210.00),
            new Pedido(4, "Pedro", 45.00),
        };
        runEjemplo1(pedidos);
        runEjemplo2(pedidos);
        runEjemplo3(pedidos);
        
    }


    /**Incorporar un rocesod e cierre por lotes ,Antes de enviar un lote de pedidos a procesamineto bancario , todos deben haber completado una pre etapa de validacion 
     * 
     * @param pedidos
     */
    private static void runEjemplo3(Pedido[] pedidos)throws InterruptedException {
        
        System.out.println("\n\nEjemplo 3 -Con ciclos de barrera ");
        PasarelaPago pasarela = new PasarelaPago();
        CyclicBarrier barrier = new CyclicBarrier(pedidos.length);
        Thread[] hilos = new Thread[pedidos.length];

        for (int i = 0; i < hilos.length; i++) {
            Pedido p = pedidos[i];
            hilos[i] = new HiloPedido("P-" + p.getId(), () ->{
                try {
                    //FASE 1 = VALIDAR CADA PEIDOD
                    p.validar();
                    System.out.println(p + " -> Esperando lote ");

                    //Esperar hasta q todos esten validados
                    barrier.await(1, TimeUnit.SECONDS);
                    //Fase dos = procesar un pago 
                    pasarela.procesar(p);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    
                }catch(BrokenBarrierException  | TimeoutException et){
                    System.out.println(p + " -> Lote Cancelado" );
                }
            });
            
        }
        initAll(hilos);
        joinAll(hilos);
        System.out.println("E3 - Finalizado");

        
        
    }
    private static void runEjemplo2(Pedido[] pedidos) throws InterruptedException {
        System.out.println("\n\nEjemplo 2 -Con restricciones ");
        PasarelaPagoLimitada pasarela = new PasarelaPagoLimitada(2);
        Thread[] hilos = new Thread[pedidos.length];

        for (int i = 0; i < hilos.length; i++) {
            Pedido p = pedidos[i];
            hilos[i] = new HiloPedido("P-" + p.getId(), () ->{
                try {
                    pasarela.procesar(p);
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                }
            });
            
        }
        initAll(hilos);
        joinAll(hilos);
        System.out.println("E2 - Finalizado");

        
    }
    /**
     * Un negocio recibe 4 pedidos simultaneamente ,Todos intentar usar la misma pasarela de pagos
     * Aunque el negocio tiene contratado la pasarela solo para dos ventas concurrentes
     */

    private static void runEjemplo1(Pedido[] pedidos) throws InterruptedException{
        System.out.println("\n\nEjemplo 1 -Sin restriccion");

        //Uncia pasarela de pago
        PasarelaPago pago = new PasarelaPago();
        Thread[] hilos = new Thread[pedidos.length];

        for (int i = 0; i < hilos.length; i++) {
            Pedido p = pedidos[i];
            hilos[i] = new HiloPedido("P-" + p.getId(), () ->{
                try {
                    pago.procesar(p);
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                }
            });
            
        }
        initAll(hilos);
        joinAll(hilos);
        System.out.println("E1 - Finalizado");

        
    }
    private static void initAll(Thread[] hilos){
        for(Thread thread : hilos){
            thread.start();

        }

    }

    private static void joinAll(Thread[] hilos)throws InterruptedException{
        for(Thread thread : hilos){
            thread.join();

        }

    }
    
}
