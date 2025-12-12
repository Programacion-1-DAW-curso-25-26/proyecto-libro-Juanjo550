import java.util.HashMap;
import java.util.Map;

public class Fruteria {
//    Crea un HashMap<String, Double> (Fruta -> Precio/kg).
//    Añade: "Manzana" (1.5), "Pera" (1.8), "Plátano" (2.1).
//    Recorre el mapa usando entrySet() y un bucle for-each.
//    Muestra por pantalla cada fruta y su precio con el formato:
//    Producto: Manzana - Precio: 1.5 €.

    public static void main(String[] args) {

        HashMap<String, Double> fruta=new HashMap<>();
        fruta.put("Manzana",1.5);
        fruta.put("Pera",1.8);
        fruta.put("Platano", 2.1);

        for (Map.Entry<String, Double> recorrer : fruta.entrySet()) {
            System.out.println("Nombre del producto: "+ recorrer.getKey() + " Con valor de: " + recorrer.getValue() +"€");
        }
    }
}
