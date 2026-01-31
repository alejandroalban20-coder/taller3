import java.util.Scanner; //
public class sumatoria
 {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);

        System.out.print("Introduce el primer número: ");
        int num1 = lectura.nextInt();

        System.out.print("Introduce el segundo número: ");
        int num2 = lectura.nextInt();

        System.out.print("Introduce el tercer número: ");
        int num3 = lectura.nextInt();

        int resultado = num1 + num2 + num3;

        System.out.println("La suma es: " + resultado);
        
        lectura.close();
    }
}
