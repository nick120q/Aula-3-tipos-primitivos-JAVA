package logica;
import java.util.Scanner;
public class Entrada {
    static void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("Qual seu nome?");
        String nome = sc.next();
        IO.println("Qual sua idade?");
        int idade = sc.nextInt();
        IO.println("Olá " + nome + ", você tem " + idade + " anos.");
    }
}
