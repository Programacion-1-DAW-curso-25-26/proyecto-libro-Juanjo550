package Condicionales_Bucles;

import java.util.Scanner;

public class CalcularPromedio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Cuantos alumnos hay en la clase?");
        int numAlumnos = sc.nextInt();

        double sumaNotas = 0;

        for (int i = 1; i <= numAlumnos; i++) {
            System.out.println("Ingrese la nota del alumno " + i + ":");
            double nota = sc.nextDouble();
            sumaNotas += nota;
        }

        double media = sumaNotas / numAlumnos;
        System.out.println("La nota media de la clase es: " + media);

        sc.close();
    }
}
