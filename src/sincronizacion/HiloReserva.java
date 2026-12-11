package sincronizacion;

public class HiloReserva extends Thread{

    private  final Reserva reserva ;

    //La dependecnia del recurso compartido
    public HiloReserva(String nombre , Reserva reserva){
        super(nombre);
        this.reserva = reserva;
    }
    @Override
    public void run() {
        //todos los hilos utilizaran el mismo recurso compartido
        boolean resultado = reserva.reservar();
        System.out.println(getName() + " -> Resultado " + (resultado ? " Completado" : "sin completar "));
        
    }
    
}
