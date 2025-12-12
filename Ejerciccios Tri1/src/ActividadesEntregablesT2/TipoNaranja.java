package ActividadesEntregablesT2;

import java.util.Scanner;

public class TipoNaranja {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Valor del kilo de naranjas:");
        double KNaranja = sc.nextDouble();
        sc.nextLine(); // Consumir salto de linea

        System.out.println("Dime que tipo de naranja buscas:");
        System.out.println("Tipo A o Tipo B");
        String tipo = sc.nextLine().toUpperCase();

        switch (tipo) {
            case "A":
                System.out.println("Dime tipo de tamano:");
                System.out.println("Tamano 1 o Tamano 2");
                String tamanoA = sc.nextLine();

                switch (tamanoA) {
                    case "1":
                        System.out.println("Se le sumara 0.10€ al precio del kilo");
                        double precioA1 = KNaranja + 0.10;
                        System.out.println("Precio A1: " + precioA1 + "€");
                        break;
                    case "2":
                        System.out.println("Se le sumara 0.25€ al precio del kilo");
                        double precioA2 = KNaranja + 0.25;
                        System.out.println("Precio A2: " + precioA2 + "€");
                        break;
                    default:
                        System.out.println("Tamano no valido para tipo A.");
                }
                break;

            case "B":
                System.out.println("Dime tipo de tamano:");
                System.out.println("Tamano 1 o Tamano 2");
                String tamanoB = sc.nextLine();

                switch (tamanoB) {
                    case "1":
                        System.out.println("Se le sumara 0.05€ al precio del kilo");
                        double precioB1 = KNaranja + 0.05;
                        System.out.println("Precio B1: " + precioB1 + "€");
                        break;
                    case "2":
                        System.out.println("Se le sumara 0.10€ al precio del kilo");
                        double precioB2 = KNaranja + 0.10;
                        System.out.println("Precio B2: " + precioB2 + "€");
                        break;
                    default:
                        System.out.println("Tamano no valido para tipo B.");
                }
                break;

            default:
                System.out.println("Tipo de naranja no valido.");
        }

        sc.close();
    }
}
