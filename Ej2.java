import java.util.Scanner;
public class Ej2 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int num = leer.nextInt();

        if (num %2 == 0) {
            System.out.println("El número es Par");
        }
        else {
            System.out.println("El número es Impar"); }
    }
}