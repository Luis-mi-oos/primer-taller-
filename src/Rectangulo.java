import java.util.Scanner;
public class Rectangulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese lado a: ");
        double a = sc.nextDouble();
        System.out.print("Ingrese lado b: ");
        double b = sc.nextDouble();
        double perimetro = 2 * a + 2 * b;
        double area = a * b;
        System.out.println("Perímetro: " + perimetro);
        System.out.println("Área: " + area);
    }
}