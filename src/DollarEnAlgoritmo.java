import java.util.Scanner;
public class DollarEnAlgoritmo {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println(" Ingrese peso ");
        double pesos = sc.nextDouble();
        System.out.print(" Ingrese tasa de cambio: ");
        double tasa = sc.nextDouble();
        double dolares = pesos / tasa;
        System.out.println("Dólares: " + dolares);

    }
}
