import java.util.Scanner;
public class Ej5 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        System.out.print("Ingrese su peso: ");
        double peso = leer.nextDouble();

        System.out.print("Ingrese su altura: ");
        double altura = leer.nextDouble();

        double IMC = peso / (altura * altura);

        if (IMC < 18.5) {
            System.out.println("Bajo peso");
        } else if (IMC >= 18.5 && IMC < 25) {
            System.out.println("Estado: Normal");
        } else if (IMC >= 25 && IMC < 30) {
            System.out.println("Sobrepeso");
        } else if (IMC > 30 ){
            System.out.println("Obesidad");  }

        System.out.println("Tu IMC es: " + IMC);
    }
}