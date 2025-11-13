package alber;

class Contador1 {
    private int contador = 0;
    private final Object monitor = new Object();

    public Contador1(int contador) {
        this.contador = contador;
    }

    public void incrementar() {
        synchronized (monitor) { // Bloque sincronizado
            contador++;
        }
    }
    public void decrementar(){
        /*synchronized lo que hace es lo que vimos en clase, basicamente utiliza un objeto monitor para manejar las acciones del contador,
        * y que no se solapen entre ellas en caso de haber varios hilos
        * es lo del banco, si hay varias transacciones a la vez y no estan sincronizadas, es posible que el programa mezcle contadores
        * y restrinja diferentes acciones o de un mal resultado cuando no deben */
        synchronized (monitor){
            contador--;
        }

    }

    public int getContador() {
        return contador;
    }
}//

class Hilo1 extends Thread {
    private Contador1 contador;

    public Hilo1(String n, Contador1 c) {
        setName(n);
        contador = c;
    }

    public void run() {
        for (int j = 0; j < 3; j++) {
            contador.incrementar();
        }
        System.out.println(getName() + " contador: " + contador.getContador());
    }
}// FIN HILO1

class Hilo2 extends Thread{
    private Contador1 contador;

    public Hilo2(String nombre, Contador1 contador){
        setName(nombre);
        this.contador = contador;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            contador.decrementar();
        }
        System.out.println(getName() + " contador: " + contador.getContador());
    }
} //FIN HILO2

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Contador1 contador = new Contador1(17);

        Hilo1 hilo1 = new Hilo1("HILO1", contador);
        Hilo2 hilo2 = new Hilo2("HILO2", contador);

        hilo1.start();
        hilo2.start();

        hilo1.join();
        hilo2.join();

        System.out.println("Valor final: " + contador.getContador());
    }
}


