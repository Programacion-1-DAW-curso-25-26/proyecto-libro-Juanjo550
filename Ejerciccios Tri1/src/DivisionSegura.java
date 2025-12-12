import java.util.Scanner;

public class DivisionSegura {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el primer numero: ");
        int num1 = sc.nextInt();


        System.out.println("Cual es el segundo numero:");
        int num2 = sc.nextInt();



        if (num1 <= 0) {
            System.out.println("El numero no puede ser menor o igual que 0");

        } else if (num2 <= 0) {
            System.out.println("El numero no puede ser menor o igual que 0");
        }else{
            int div=num1/num2;
            System.out.println("La division da: "+div);
        }
            sc.close();
    }

}
