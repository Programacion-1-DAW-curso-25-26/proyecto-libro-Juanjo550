import java.util.ArrayList;
import java.util.Scanner;

public class EJ1Avanzado {

    public static void imprimirMenu() {
        System.out.println("--- Menu ---");
        System.out.println("1. Añadir cliente(A)");
        System.out.println("2. ELiminar cliente(E)");
        System.out.println("3. Consultar listado(D)");
        System.out.println("4. Consultar saldo cliente(C)");
        System.out.println("5. Modificar deuda(M)");
        System.out.println("6. Salir(S)");
    }

    public static void anyadirCliente(Scanner teclado, ArrayList<String> cliente, ArrayList<Double> deuda) {
        System.out.println("Nombre del cliente");
        String nombre = teclado.next();
        System.out.println("De cuánto es su deuda");
        
    }

    public static void eliminarCliente(Scanner teclado, ArrayList<String> cliente, ArrayList<Double> deuda) {

    }

    public static void consultarListado(ArrayList<String> cliente, ArrayList<Double> deuda) {

    }

    public static void consultarSaldoCliente(Scanner teclado, ArrayList<String> cliente, ArrayList<Double> deuda) {

    }

    public static void modificarDeuda(Scanner teclado, ArrayList<String> cliente, ArrayList<Double> deuda) {

    }

    public static void main(String[] args) {

        ArrayList<String> clientes = new ArrayList<>();
        ArrayList<Double> deudas = new ArrayList<>();

        imprimirMenu();
    }
}
