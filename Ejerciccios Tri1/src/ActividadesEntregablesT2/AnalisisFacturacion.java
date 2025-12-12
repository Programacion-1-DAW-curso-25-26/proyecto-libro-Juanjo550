package ActividadesEntregablesT2;

import java.util.Scanner;

public class AnalisisFacturacion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double facturacionTotal = 0;
        double litrosArticulo1 = 0;
        int facturasMayores200=0;


        for (int i = 0; i < 5; i++) {
            //Para factura
            System.out.println("Codigo de articulo: " );
            int codigoArticulo = sc.nextInt();

            System.out.println("Cantidad vendida (litros)");
            double litrosVendidos = sc.nextDouble();

            System.out.println("Precio por litro (€): ");
            double precioLitro = sc.nextDouble();

            double importe = litrosVendidos * precioLitro;
            System.out.println("Importe: " + importe);


            if (codigoArticulo >= 1) {
                litrosArticulo1 += litrosVendidos;
            }

            if (importe > 200){
                facturasMayores200++;
            }
        }
        // Mostrar resumen
        System.out.println("\n--- RESUMEN DE VENTAS ---");
        System.out.printf("* Facturacion total: %.2f €%n", facturacionTotal);
        System.out.printf("* Cantidad de litros vendidos del articulo #1: %.2f%n", litrosArticulo1);
        System.out.printf("* Numero de facturas de mas de 200 €: %d%n", facturasMayores200);

        sc.close();
    }
}
