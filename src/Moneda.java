import java.util.Scanner;
public class Moneda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Cantidad de monedas de 2: ");
        int cantidad2 = sc.nextInt();
        System.out.print("Cantidad de monedas de 5: ");
        int cantidad5 = sc.nextInt();
        System.out.print("Cantidad de monedas de 10: ");
        int cantidad10 = sc.nextInt();
        System.out.print("Cantidad de monedas de 20: ");
        int cantidad20 = sc.nextInt();
        System.out.print("Cantidad de monedas de 50: ");
        int cantidad50 = sc.nextInt();
        System.out.print("Cantidad de monedas de 100: ");
        int cantidad100 = sc.nextInt();
        int total = (cantidad2 * 2) +
                (cantidad5 * 5) +
                (cantidad10 * 10) +
                (cantidad20 * 20) +
                (cantidad50 * 50) +
                (cantidad100 * 100);
        System.out.println("Total de dinero: " + total);
    }
}
