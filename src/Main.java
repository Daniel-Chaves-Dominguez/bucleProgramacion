import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bucleejercicio6();
    }

    public static void Bucleejercicio6() {
        // ----- Sexto Ejercicio -----
        int aleatorio = new Random().nextInt(10) + 1;
        Scanner lector = new Scanner(System.in);
        int i = 0;
        while (i != aleatorio) {
            System.out.println("Introduce un número: ");
            i = lector.nextInt();
            if (i == aleatorio) {
                System.out.println("¡Enhorabuena, acertaste el número!");
            } else {
                System.out.println("Error. Inténtalo de nuevo");
            }
        }
    }

    public static void Bucleejercicio7() {
        // ----- Séptimo Ejercicio -----
        int i = 1;
        while (i <= 50) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
            i++;
        }
    }
}