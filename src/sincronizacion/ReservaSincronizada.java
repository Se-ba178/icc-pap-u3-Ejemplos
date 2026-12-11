package sincronizacion;

public class ReservaSincronizada extends Reserva {

    public ReservaSincronizada(int disponibilidad){
        super(disponibilidad);

    }

    @Override
    public synchronized  boolean reservar() {
        //El hilo adquiere automaticamente el monitor this
        //Ningun otro puede asquirirlo mientras el primero lo usa 
        //es decir mientras este metodo este en ejecucion 
        //se logra adicionando syncroniced al metodo 
        return super.reservar();

    }

    
}
