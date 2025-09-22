import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bem-vindo ao Banco XYZ!");

        System.out.print("Por favor, insira seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Por favor, informe o seu tipo de conta: ");
        String tipoDeConta = scanner.nextLine();

        System.out.print("Por favor, informe o saldo inicial: ");
        double saldoInicial = scanner.nextDouble();

        int opcaoEscolhida = exibirMenu(scanner);
        
        Conta conta = new Conta(nome, tipoDeConta, saldoInicial);

        switch (opcaoEscolhida) {
            case 1:
                System.out.println("Consultar Saldo");
                conta.Consultar();
                break;
            
            case 2:
                System.out.println("Depositar");
                System.out.print("Informe o valor a ser depositado: ");
                double valorDeposito = scanner.nextDouble();
                String mensagemDeposito = conta.Depositar(valorDeposito);
                System.out.println(mensagemDeposito);
                break;

            case 3:
                System.out.println("Sacar");
                System.out.println("Informe o valor a ser sacado: ");
                double valorSaque = scanner.nextDouble();
                String mensagemSaque = conta.Sacar(valorSaque);
                System.out.println(mensagemSaque);
                break;
            
            case 4:
                System.out.println("Saindo do sistema. Obrigado por usar o Banco XYZ!");
                break;
                
            default:
                System.out.println("Opção inválida. Encerrando o programa.");
                break;
        }
        
        scanner.close();
    }

    public static int exibirMenu(Scanner scanner) {
        System.out.println("\nMenu de Operações:");
        System.out.println("1. Consultar Saldo");
        System.out.println("2. Depositar");
        System.out.println("3. Sacar");
        System.out.println("4. Sair");
        System.out.print("Escolha uma opção: ");

        return scanner.nextInt();
    }
}
