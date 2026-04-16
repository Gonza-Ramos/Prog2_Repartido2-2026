import java.util.Scanner;

public class Ej1 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        int num = leer.nextInt();

        if (num > 0) {
            System.out.println("el numero es positivo");
        } else if (num == 0) {
            System.out.println("El numero es 0"); }
            else if (num <0 ) {
            System.out. println("El numero es negativo"); }
    }
}