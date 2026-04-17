import java.util.Scanner;
public class NúmeroNegativo {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Ingrese un número negativo: ");
        int num = sc.nextInt();
        System.out.println("Ingresado: "+ num+" Número positivo: "+ Math.abs(num));
    }
}
