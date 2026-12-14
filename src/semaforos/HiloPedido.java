package semaforos;

public class HiloPedido extends  Thread{

    private final Runnable tarea;

    public HiloPedido (String name, Runnable tarea){
        super(name);
        this.tarea = tarea;
    }

    @Override
    public void run() {
        tarea.run();
    }
    
}
