import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("--- Calculadora Ponto Flutuante IEEE 754 ---");

        System.out.print("Digite o primeiro numero: ");
        float n1 = entrada.nextFloat();

        System.out.print("Digite o segundo numero: ");
        float n2 = entrada.nextFloat();

        // Mostra os resultados individuais usando a classe Calculadora
        System.out.println("\nNumero " + n1 + " em IEEE 754:");
        System.out.println(Calculadora.converter(n1));

        System.out.println("\nNumero " + n2 + " em IEEE 754:");
        System.out.println(Calculadora.converter(n2));

        // Faz a soma e mostra o resultado
        float soma = n1 + n2;
        System.out.println("\nResultado da soma: " + soma);
        System.out.println("Soma em IEEE 754: " + Calculadora.converter(soma));

        entrada.close();
    }
}
