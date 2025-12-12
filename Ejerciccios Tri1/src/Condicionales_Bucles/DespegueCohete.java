package Condicionales_Bucles;

public class DespegueCohete {

    public static void main(String[] args) {
        //Cuenta atras
        int i;
        for (i = 10; i > 0; i--) {

            System.out.println("Cuenta atras: " + i);
        }
        if (i == 0) {
            System.out.println("DESPEGUE del cohete");
        }
    }
}
