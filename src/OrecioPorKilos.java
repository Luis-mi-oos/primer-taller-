import java.util.Scanner;
public class OrecioPorKilos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese precio por kilo: ");
        double precioKilo = sc.nextDouble();
        System.out.print("Ingrese kilos: ");
        double kilos = sc.nextDouble();
        double total = precioKilo * kilos;
        System.out.println("Total: " + total);
    }
}
