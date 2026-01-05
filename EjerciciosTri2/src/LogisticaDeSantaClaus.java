import java.util.*;

public class LogisticaDeSantaClaus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> tiempos = new HashMap<>();
        HashSet<String> visitadas = new HashSet<>();
        boolean salir = false;

        while (!salir) {
            System.out.println("Santa Claus Mapa");
            System.out.println("A) Nueva poblacion");
            System.out.println("B) Visitar poblacion");
            System.out.println("C) Calcular ruta");
            System.out.println("D) Resumen reparto");
            System.out.println("E) Salir");
            String opcion = sc.nextLine().toUpperCase();

            switch (opcion) {
                case "A":
                    System.out.println("Nueva poblacion");
                    System.out.print("Indica el nombre de la poblacion");
                    String nombre = sc.nextLine();
                    System.out.print("Indica el tiempo de reparto (ms)");
                    int tiempo = Integer.parseInt(sc.nextLine());
                    if (!tiempos.containsKey(nombre)) {
                        tiempos.put(nombre, tiempo);
                        System.out.println("Poblacion anadida con exito");
                    } else {
                        System.out.println("La poblacion ya existe");
                    }
                    break;
                case "B":
                    System.out.println("Visitar poblacion");
                    System.out.print("Indica la poblacion visitada");
                    String visitada = sc.nextLine();
                    if (tiempos.containsKey(visitada)) {
                        visitadas.add(visitada);
                        System.out.println("Poblacion visitada con exito");
                    } else {
                        System.out.println("La poblacion no existe");
                    }
                    break;
                case "C":
                    System.out.println("RUTA DE SANTA");
                    ArrayList<String> ruta = new ArrayList<>();
                    for (String poblacion : tiempos.keySet()) {
                        if (!visitadas.contains(poblacion)) {
                            ruta.add(poblacion);
                        }
                    }
                    Collections.sort(ruta, (ciudad1, ciudad2) -> {
                        int tiempo1 = tiempos.get(ciudad1);
                        int tiempo2 = tiempos.get(ciudad2);
                        return tiempo1 - tiempo2;
                    });
                    if (ruta.isEmpty()) {
                        System.out.println("No hay poblaciones pendientes");
                    } else {
                        System.out.print("[" + ruta.get(0) + "]");
                        for (int i = 1; i < ruta.size(); i++) {
                            System.out.print("a" + ruta.get(i));
                        }
                        System.out.println();
                        int tiempoTotal = 0;
                        for (String poblacion : ruta) {
                            tiempoTotal += tiempos.get(poblacion);
                        }
                        System.out.println("Tiempo estimado: " + tiempoTotal + " ms");
                    }
                    break;
                case "D":
                    System.out.println("Resumen reparto");
                    System.out.println("Poblaciones visitadas");
                    if (visitadas.isEmpty()) {
                        System.out.println("(Ninguna)");
                    } else {
                        for (String v : visitadas) {
                            System.out.println("(" + v + ")");
                        }
                    }
                    int tiempoEmpleado = 0;
                    for (String v : visitadas) {
                        tiempoEmpleado += tiempos.get(v);
                    }
                    System.out.println("Tiempo empleado: " + tiempoEmpleado + " ms");
                    break;
                case "E":
                    salir = true;
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        }
        sc.close();
    }
}
