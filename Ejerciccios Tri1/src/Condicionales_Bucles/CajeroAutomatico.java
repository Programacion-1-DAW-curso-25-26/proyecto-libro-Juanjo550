package Condicionales_Bucles;

import java.util.Scanner;

public class CajeroAutomatico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldo = 1000;
        String opcion;

        do {
            System.out.println("Seleccione una opcion:");
            System.out.println("1. Ingresar dinero");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Consultar saldo");
            System.out.println("4. Salir");
            opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    System.out.println("Ingrese la cantidad a depositar:");
                    double ingreso = sc.nextDouble();
                    sc.nextLine();
                    saldo += ingreso;
                    System.out.println("Deposito realizado. Saldo actual: " + saldo);
                    break;
                case "2":
                    System.out.println("Ingrese la cantidad a retirar:");
                    double retiro = sc.nextDouble();
                    sc.nextLine();
                    if (retiro <= saldo) {
                        saldo -= retiro;
                        System.out.println("Retiro realizado. Saldo actual: " + saldo);
                    } else {
                        System.out.println("Saldo insuficiente. Saldo actual: " + saldo);
                    }
                    break;
                case "3":
                    System.out.println("Saldo actual: " + saldo);
                    break;
                case "4":
                    System.out.println("Saliendo del cajero...");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }

        } while (!opcion.equals("4"));

        sc.close();
    }
}
