package Condicionales_Bucles;

import java.util.Scanner;

public class ValidarContraseña {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String contra = "";

        // Mientras la contraseña no sea "programacion101"
        while (!contra.equals("programacion101")) {
            System.out.println("Ingrese la contraseña:");
            contra = sc.nextLine();

            if (!contra.equals("programacion101")) {
                System.out.println("Intentelo de nuevo.");
            }
        }

        System.out.println("Contraseña correcta.");
        sc.close();
    }
}
