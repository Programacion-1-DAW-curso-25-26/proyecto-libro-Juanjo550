import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedir numero de estudiantes
        System.out.print("Introduce el numero de estudiantes: ");
        int numEstudiantes = sc.nextInt();

        // Pedir tamano de los equipos
        System.out.print("Introduce el tamano de cada equipo: ");
        int tamEquipo = sc.nextInt();

        // Calcular numero de equipos y estudiantes sobrantes
        int numEquipos = numEstudiantes / tamEquipo;
        int sobrantes = numEstudiantes % tamEquipo;

        // Mostrar resultados
        System.out.println("Numero de equipos formados: " + numEquipos);
        System.out.println("Estudiantes que quedan sin equipo: " + sobrantes);

        sc.close();
    }
}
