import java.util.Scanner;
public class Ej7 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int pares = 0;
        int contador = 0;

        while (contador < 25) {
            pares = pares + 2;
            contador++;
            System.out.println("Pares: " + pares);
        }
    }
}
