package Condicionales_Bucles;

import java.util.Scanner;

public class JugarOtraVez {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String respuesta;

        do {
            System.out.println("Ingrese el primer numero:");
            int num1 = sc.nextInt();
            System.out.println("Ingrese el segundo numero:");
            int num2 = sc.nextInt();

            int suma = num1 + num2;
            System.out.println("La suma es: " + suma);

            System.out.println("Deseas realizar otra suma? (s/n)");
            sc.nextLine();
            respuesta = sc.nextLine();

        } while (respuesta.equalsIgnoreCase("s"));

        sc.close();
    }
}
