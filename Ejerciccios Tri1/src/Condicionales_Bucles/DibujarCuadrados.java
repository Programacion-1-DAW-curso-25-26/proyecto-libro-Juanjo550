package Condicionales_Bucles;

import java.util.Scanner;

public class DibujarCuadrados {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese un numero entero:");
        int tamaño = sc.nextInt();

        for (int i = 1; i <= tamaño; i++) {
            for (int j = 1; j <= tamaño; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        sc.close();
    }
}
