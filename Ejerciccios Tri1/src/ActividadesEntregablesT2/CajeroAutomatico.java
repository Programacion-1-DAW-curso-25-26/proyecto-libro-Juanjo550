package ActividadesEntregablesT2;

import java.util.Scanner;

public class CajeroAutomatico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double saldo = 0; // Saldo inicial
        int[] billetes = {500, 200, 100, 50, 20, 10, 5};

        int opcion;
        do {
            System.out.println("\n---- MENU CAJERO AUTOMATICO ----");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Ingresar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    // Consultar saldo
                    System.out.printf("Tu saldo actual es: %.2f €%n", saldo);
                    break;

                case 2:
                    // Ingresar dinero
                    System.out.print("Cantidad a ingresar: ");
                    double ingreso = sc.nextDouble();
                    if (ingreso > 0) {
                        saldo += ingreso;
                        System.out.printf("Ingreso realizado. Nuevo saldo: %.2f €%n", saldo);
                    } else {
                        System.out.println("La cantidad debe ser positiva.");
                    }
                    break;

                case 3:
                    // Retirar dinero
                    System.out.print("Cantidad a retirar: ");
                    double retiro = sc.nextDouble();

                    if (retiro > saldo) {
                        System.out.println("Saldo insuficiente para realizar la operacion.");
                    } else if (retiro % 5 != 0) {
                        System.out.println("El cajero solo puede entregar multiplos de 5 euros.");
                    } else {
                        double restante = retiro;
                        System.out.println("Desglose de billetes entregados:");
                        for (int billete : billetes) {
                            int cantidadBilletes = (int)(restante / billete);
                            if (cantidadBilletes > 0) {
                                System.out.println("- " + cantidadBilletes + " billete(s) de " + billete + " euros");
                                restante -= cantidadBilletes * billete;
                            }
                        }
                        saldo -= retiro;
                        System.out.println("Operacion realizada con exito.");
                        System.out.printf("Saldo restante: %.2f €%n", saldo);
                    }
                    break;

                case 4:
                    System.out.println("Gracias por usar el cajero. Hasta pronto!");
                    break;

                default:
                    System.out.println("Opcion no valida. Intenta de nuevo.");
            }

        } while (opcion != 4);

        sc.close();
    }
}