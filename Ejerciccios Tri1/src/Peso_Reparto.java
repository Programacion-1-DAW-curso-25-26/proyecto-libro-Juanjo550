import java.util.Scanner;

public class Peso_Reparto {

    public static void main(String[] args) {
        double base = 5.0;
        presentacion();

        Scanner sc = new Scanner(System.in);
        double peso = solicitarPeso(sc);
        String destino = solicitudDestino(sc);

        double sp = suplementoPeso(peso);
        double sd = suplementoDestino(destino);
        double pvp = precioFinal(base, sp, sd);

        informeFinal(base, peso, destino, sp, sd, pvp);
        sc.close();
    }

    public static void presentacion() {
        System.out.println("Bienvenido al programa de Peso_Reparto");
        System.out.println("-------------------------------------");
        System.out.println("Le iremos pidiendo los datos para calcular el precio del envio.");
    }

    public static double solicitarPeso(Scanner sc) {
        System.out.print("Introduzca el peso del paquete (kg): ");
        double peso = sc.nextDouble();
        return peso;
    }

    public static String solicitudDestino(Scanner sc) {
        System.out.println("Elija entre los siguientes destinos:");
        System.out.println("-------------------");
        System.out.println("nacional / europa / internacional");
        String destino = sc.next();
        return destino.toLowerCase();
    }

    public static double suplementoPeso(double peso) {
        double sp = 0;

        if (peso >= 0 && peso <= 2) {
            System.out.println("Al precio base se le anade 0 € por peso.");
            sp = 0;
        } else if (peso <= 5) {
            System.out.println("Al precio base se le anade 3 € por peso.");
            sp = 3.0;
        } else {
            System.out.println("Al precio base se le anade 5 € por peso.");
            sp = 5.0;
        }

        return sp;
    }

    public static double suplementoDestino(String destino) {
        double sd;
        switch (destino) {
            case "nacional":
                System.out.println("Destino nacional, se le añadirá 0€ por el destino seleccionado.");
                sd = 0;
                break;
            case "europa":
                System.out.println("Destino Europa, se le añadirá 7€ por el destino seleccionado.");
                sd = 7.0;
                break;
            case "internacional":
                System.out.println("Destino internacional, se le añadirá 15€ por el destino seleccionado.");
                sd = 15.0;
                break;
            default:
                sd = 0.0;
                System.out.println("Destino no reconocido, se aplica suplemento 0 €.");
        }
        return sd;
    }


    public static double precioFinal(double base, double sp, double sd) {
        return base + sp + sd;
    }

    public static void informeFinal(double base, double peso, String destino, double sp, double sd, double pvp) {
        System.out.println("\nDesglose del precio del envio:");
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Destino: " + destino);
        System.out.println("Precio base: " + base + " €");
        System.out.println("Suplemento peso: " + sp + " €");
        System.out.println("Suplemento destino: " + sd + " €");
        System.out.println("Precio total: " + pvp + " €");
    }
}
