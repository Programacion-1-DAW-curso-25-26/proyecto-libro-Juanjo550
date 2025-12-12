import java.util.HashMap;
import java.util.Map;

public class BDEdades {
    public static void main(String[] args) {
        HashMap<String,Integer>nombreEdad=new HashMap<>();

        nombreEdad.put("Eustaquio",15);
        nombreEdad.put("Eduardo",12);
        nombreEdad.put("Ernesto",22);
        nombreEdad.put("Enrique",32);

        int acu=0;
        int menor=Integer.MAX_VALUE;
        String nombreMenor="";
        for (Map.Entry<String, Integer> pareja:nombreEdad.entrySet()) {
            System.out.println(pareja.getKey());
            System.out.println(""+pareja.getValue());
            acu+=pareja.getValue();
            if(pareja.getValue()<menor){
                menor=pareja.getValue();
                nombreMenor=pareja.getKey();
            }
        }
        System.out.println("La media es "+ acu/ nombreEdad.size());
        System.out.println("El menor es "+ nombreMenor);

        //
    }
}
