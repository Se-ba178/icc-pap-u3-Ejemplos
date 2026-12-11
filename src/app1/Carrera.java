package app1;

public class Carrera {
    public static void main(String[] args) {
        Pista  p = new Pista(20);

        Thread corredorA = new Corredor("A", p);
        Thread corredorB = new Corredor("B", p);

        System.out.println("Carrera de hilos");

        corredorA.start();
        corredorB.start();

    }
    
}
