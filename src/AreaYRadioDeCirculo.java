import java.util.Scanner;

public class AreaYRadioDeCirculo {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Ingrese el radio: ");
        double R =sc.nextDouble();
        System.out.println(" El area es: " + (Math.PI*Math.pow(R,2)));//R**2, R**10
        System.out.println(" La longitud es: "+ (2*Math.PI*R));
    }
}
