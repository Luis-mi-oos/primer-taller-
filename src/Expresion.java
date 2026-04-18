import java.util.Scanner;
public class Expresion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese x: ");
        double x = sc.nextDouble();
        System.out.print("Ingrese y: ");
        double y = sc.nextDouble();
        System.out.print("Ingrese z: ");
        double z = sc.nextDouble();
        double resultado = Math.sqrt((Math.pow(x, 2) + y) / 3)
                - z * (5.0 / 20.0)
                + 2;
        System.out.println("Resultado: " + resultado);
    }
}