public class PruebaDeEscritorio {
    public static void main(String[] args) {
        double suma, x, y;
        suma = 0;
        System.out.println("suma = " + suma);
        x = 20;
        System.out.println("x = " + x);
        suma = suma + x;
        System.out.println("suma = suma + x → " + suma);
        y = 40;
        System.out.println("y = " + y);
        x = x + Math.pow(y, 2);
        System.out.println("x = x + y^2 → " + x);
        suma = suma + x / y;
        System.out.println("suma = suma + x/y → " + suma);
        System.out.println("El valor de la suma es: " + suma);
    }
}
