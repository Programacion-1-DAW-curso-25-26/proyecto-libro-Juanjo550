package EntregarT3_Funciones_Procedimiento;

public class EjerciciosUnidad3 {

    // 1. Area o volumen de un cilindro
    public static void cilindro(char tipo, double r, double h) {
        if (tipo == 'a') {
            double area = 2 * Math.PI * r * (r + h);
            System.out.println("Area del cilindro: " + area);
        } else if (tipo == 'v') {
            double volumen = Math.PI * r * r * h;
            System.out.println("Volumen del cilindro: " + volumen);
        }
    }


    // 2. Numero capicua SIN reverse()
    public static boolean esCapicua(int n) {
        String s = String.valueOf(n);
        int i = 0, j = s.length() - 1;

        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }


    // Primo
    public static boolean esPrimo(int n) {
        if (n < 2) return false;

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }

        return true;
    }


    // 3. Devuelve un array con los primos
    public static int[] filtraPrimos(int[] x) {
        int cont = 0;

        for (int n : x) {
            if (esPrimo(n)) cont++;
        }

        int[] primos = new int[cont];
        int j = 0;

        for (int n : x) {
            if (esPrimo(n)) {
                primos[j] = n;
                j++;
            }
        }

        return primos;
    }


    // 4. Muestra y dice si es primo y/o capicua
    public static void filtrar() {
        int[] array = new int[10];

        for (int i = 0; i < array.length; i++) {
            array[i] = (int)(Math.random() * 99) + 2;
        }

        System.out.println("Array generado:");
        for (int n : array) System.out.print(n + " ");
        System.out.println("\n");

        for (int n : array) {
            System.out.print("El " + n + " ");

            if (esPrimo(n)) System.out.print("es primo");
            else System.out.print("no es primo");

            System.out.print(" y ");

            if (esCapicua(n)) System.out.println("es capicua.");
            else System.out.println("no es capicua.");
        }
    }


    // 5. Ocurrencias de un digito en un numero
    public static int ocurrencias(int digito, int n) {
        int cont = 0;
        char d = (char) ('0' + digito);

        for (char c : String.valueOf(n).toCharArray()) {
            if (c == d) cont++;
        }

        return cont;
    }

    // 5. Ocurrencias de un digito en todos los numeros de un array
    public static int ocurrencias(int digito, int[] a) {
        int cont = 0;

        for (int n : a) {
            cont += ocurrencias(digito, n);
        }

        return cont;
    }

}


