import java.util.Scanner;
public class Ganancia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese precio de compra: ");
        double precio = sc.nextDouble();
        double ganancia = precio * 0.30;
        double venta = precio + ganancia;
        System.out.println("Precio de venta: " + venta);
    }
}
