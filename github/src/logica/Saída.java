package logica;
import java.util.Scanner;
public class Saída {
    static void main() {
        Scanner sc = new Scanner(System.in);

        IO.println("Digite o primeiro número: ");
        double n1 = sc.nextDouble();
        IO.println("Digite o segundo número: ");
        double n2 = sc.nextDouble();
        IO.println("Digite o terceiro número: ");
        double n3 = sc.nextDouble();
        IO.println("Digite o quarto número: ");
        double n4 = sc.nextDouble();

        IO.println("A soma de todos esses número é: " + (n1 + n2 + n3 + n4));
    }
}
