package Condicionales_Bucles;

import java.util.Scanner;

public class ControlDeEdad {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dígame su edad por favor:");
        int edad = sc.nextInt();
        sc.nextLine();

        if (edad >= 18) {
            System.out.println("Puede pasar");
        } else if (edad >= 16 && edad <= 17) {
            System.out.println("Puede entrar solo a la fiesta light");
        }else if (edad<=15){
            System.out.println("No puede pasar");
        }


        sc.close();
    }
}
