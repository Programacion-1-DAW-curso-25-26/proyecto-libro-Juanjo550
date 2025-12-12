import java.util.Scanner;

public class NombreEdad {
    public static void main(String[] args) {
        // Arrays de ejemplo
        String[] nombres = {"Ambrosio", "Luis", "Carlos", "Manuel", "Toto"};
        int[] edades = {20, 25, 22, 30, 27};

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un nombre: ");
        String nombreBuscado = sc.nextLine();

        boolean encontrado = false;

        // Buscar el nombre en el array
        for (int i = 0; i < nombres.length; i++) {
            if (nombres[i].equalsIgnoreCase(nombreBuscado)) {
                System.out.println("La edad de " + nombres[i] + " es " + edades[i] + " anos.");
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No esta \"" + nombreBuscado + "\" en la lista.");
        }

        sc.close();
    }
}

