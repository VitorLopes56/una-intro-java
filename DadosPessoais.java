import java.util.Scanner;

public class DadosPessoais {
    public static void main(String[] args) {
        // Criação do scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Leitura do nome
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        // Leitura da idade
        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();

        // Leitura da altura
        System.out.print("Digite sua altura (em metros): ");
        double altura = scanner.nextDouble();

        // Imprimindo os dados
        System.out.println("Seu nome é: " + nome);
        System.out.println("Sua idade é: " + idade);
        System.out.println("Sua altura é: " + altura + " metros.");

        // Fechando o scanner
        scanner.close();
    }
}
