import java.util.Scanner;
public class Ej4 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        int n1 = leer.nextInt();
        System.out.print("Ingrese otro numero: ");
        int n2 = leer.nextInt();
        System.out.print("Ingrese otro numero: ");
        int n3 = leer.nextInt();

        if (n1 > n2 && n1 > n3) {
            System.out.print("El mayor es: " + n1);
        } if (n2 > n1 && n2 > n3) {
                System.out.print("El mayor es: " + n2); }
        else {
                System.out.print("El mayor es: " + n3); }
            }
    }