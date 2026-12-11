package sincronizacion;

public class AppS {
    public static void main(String[] args)throws Exception{
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();


    }

/*
*Acceso sin sincronizacion
 */
    private static void runEjemplo1() throws InterruptedException {
        //Recurso compartido
        System.out.println(" \nE1 -> Sin sincronizacion");
        Reserva reserva = new Reserva(1);
        HiloReserva hiloReserva = new HiloReserva("Juan", reserva);
        HiloReserva hiloReserva2 = new HiloReserva("Pepe", reserva);

        hiloReserva.start();
        hiloReserva2.start();

        hiloReserva.join();
        hiloReserva2.join();

        System.out.println("Plazas disponibles : " + reserva.getDisponibles());

        
    }
    private static void runEjemplo2() throws InterruptedException {
        //Recurso compartido
        System.out.println(" \nE2 -> Con sincronizacion");
        ReservaSincronizada reserva = new ReservaSincronizada(1);
        HiloReserva hiloReserva = new HiloReserva("Juan", reserva);
        HiloReserva hiloReserva2 = new HiloReserva("Pepe", reserva);

        hiloReserva.start();
        hiloReserva2.start();

        hiloReserva.join();
        hiloReserva2.join();

        System.out.println("Plazas disponibles : " + reserva.getDisponibles());

        
    }
     // Acceso con sincronizacion pero no a todo el bloque del meotodo solo protege lo necesario  Ambos hilos pueden ejecutar parte del metodo de manera paralela y parte del metodo de manera concurrente 
     private static void runEjemplo3() throws InterruptedException {
        //Recurso compartido
        System.out.println(" \nE3 -> Con sincronizacion especifica ");
        ReservaMonitor reserva = new ReservaMonitor(1);
        HiloReserva hiloReserva = new HiloReserva("Juan", reserva);
        HiloReserva hiloReserva2 = new HiloReserva("Pepe", reserva);

        hiloReserva.start();
        hiloReserva2.start();

        hiloReserva.join();
        hiloReserva2.join();

        System.out.println("Plazas disponibles : " + reserva.getDisponibles());

        
    }
}
