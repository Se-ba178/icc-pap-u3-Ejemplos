package app1;

/**
 * Pista
 */
public class Pista {
    private final int meta;
    private int posA = 0;
    private int posB = 0;
    private String ganador;

    public Pista(int meta){
        this.meta = meta;
    }

    private void dibujarPista(){
        System.out.println("A | "+ carril(posA ) + "|META");
        System.out.println("B | "+ carril(posB) + "|META");
        System.out.println();
    }

    private String carril(int pos){
        StringBuilder pista = new StringBuilder();
        for(int i = 0; i < meta ;i++){
            pista.append( i == pos? ">" : "-");
        }
        return pista.toString();
    }

    public synchronized boolean avanzar(String nombre){
        if(ganador != null){
            return false;
        }
        if(nombre.equals("A")){
            posA++;
        }else{
            posB++;
        }
        dibujarPista();

        if(posA >= meta){
            ganador = "A";
        }else if (posB >= meta){
            ganador = "B";
        }

        if(ganador != null){
            System.out.println("Gnador es  "+ ganador );
            return false;

        }
        return true;



    }

}
