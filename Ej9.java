import java.util.Scanner;
public class Ej9 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        String Contraseña_correcta = "java123";
        String C_ingresada;

        do {
            System.out.println("Ingresa contraseña: ");
            C_ingresada = leer.nextLine();

            if (!C_ingresada.equals(Contraseña_correcta)) {
                System.out.println("Contraseña incorrecta");
            }
        }
        while (!C_ingresada.equals(Contraseña_correcta));

        System.out.println("Contraseña correcta");
    }
}