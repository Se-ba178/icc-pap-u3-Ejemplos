package sincronizacion;

public class ReservaMonitor extends Reserva {

    // obj privado utilizado `para monitore
    private final Object monitor;

    public ReservaMonitor(int disponibles) {
        super(disponibles);
        monitor = new Object();
    }

    @Override
    public boolean reservar() {
        String nombre = Thread.currentThread().getName();

        // Esta linea de codigo no necesita exclusion mutua
        System.out.println(nombre + " -> Solicita una reserva ");

        // El hilo uno (juan) va aintentar adquirir el monitor (obj)
        synchronized (monitor) {

            // inicio d ela seccion critica
            if (disponibles > 0) {
                System.out.println(nombre + " -> encuentra " + disponibles + "plazas");
                // tiempo de simulacion de espera de la reserva
                simularProceso();

                disponibles--;
                System.out.println(nombre + " -> realizo la reserva");
                return true;
            }

            // fin de la seccion critica
            System.out.println(nombre + " -> no encontro plazas ");
            return false;

        }
    }

    @Override
    public int getDisponibles() {
        synchronized(monitor){
            return disponibles;
        }
    }

}
