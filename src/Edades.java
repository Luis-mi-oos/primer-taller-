import java.util.Scanner;
public class Edades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la edad de Pedro: ");
        double pedro = sc.nextDouble();
        double alberto = (2.0 / 3.0) * pedro;
        double ana = (4.0 / 3.0) * pedro;
        double mama = pedro + alberto + ana;
        System.out.println("Pedro: " + pedro);
        System.out.println("Alberto: " + alberto);
        System.out.println("Ana: " + ana);
        System.out.println("Mamá: " + mama);
    }
}
