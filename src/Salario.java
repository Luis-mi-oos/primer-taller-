import java.util.Scanner;
public class Salario {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print(" Ingrese salario: ");
        double salario = sc.nextDouble();
        System.out.print(" Ingrese porcentaje : ");
        double porcentaje = sc.nextDouble();
        double nuevo = salario * 1.25;
        System.out.println(" Nuevo salario: " + nuevo);



    }
}
