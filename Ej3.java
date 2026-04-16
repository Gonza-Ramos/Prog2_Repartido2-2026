import java.util.Scanner;
public class Ej3 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        System.out.print("Ingrese un número:  ");
        int num = leer.nextInt();

    if (num > 0 && num < 1000) {
        if (num < 9) {
            System.out.print("El numero es de una cifra");
        } else if (num > 9 && num < 100) {
            System.out.print("El numero es de dos cifras");
        }
        else {
            System.out.print("El numero es de tres cifras");
        }
    }

    }
}