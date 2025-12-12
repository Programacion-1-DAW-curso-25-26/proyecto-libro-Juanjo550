import java.util.Scanner;

public class Ej33 {
    public static void main(String[] args) {
        int num;
        long acuImpar = 0, acuPar = 0;
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce números (0 para salir):");

        do {
            System.out.print("Ingrese un número: ");
            num = sc.nextInt();

            if (num <= 0) break;

            if (num % 2 == 0) {
                acuPar += num;
            } else {
                acuImpar += num;
            }

        } while (true);

        sc.close();

        System.out.println("Suma de pares: " + acuPar);
        System.out.println("Suma de impares: " + acuImpar);
    }
}

