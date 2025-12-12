package Condicionales_Bucles;

import java.util.Scanner;

public class MenuGuerrero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Que desea hacer guerrero?");
        System.out.println("1. Atacar");
        System.out.println("2. Defender");
        System.out.println("3. Usar pocion");
        System.out.println("4. Salir del juego");

        String opcion = sc.nextLine();

        switch (opcion) {
            case "1":
                System.out.println("Su ataque ha sido muy efectivo");
                break;
            case "2":
                System.out.println("Has defendido el ataque correctamente");
                break;
            case "3":
                System.out.println("Has usado la pocion");
                break;
            default:
                System.out.println("Se saldra del juego");
        }

        sc.close();
    }
}
