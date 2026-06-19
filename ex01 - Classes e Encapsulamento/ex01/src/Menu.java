import java.util.Scanner;

public class Menu {
    private Scanner scanner = new Scanner(System.in);

    public void executar() {
        int opcao;

        do {
            exibirOpcoes();
            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    System.out.println("Opção criar conta selecionada.");
                    System.out.println("Informe o nome do titular da conta: ");
                    Cliente cliente = new Cliente(scanner.nextLine());
                    System.out.println("Informe o banco onde essa conta será criada: ");
                    Banco banco = new Banco(scanner.nextLine());
                    System.out.println("Qual é o valor do depósito inicial?");
                    double valorDepositoInicial = scanner.nextDouble();
                    System.out.println("Deseja usar cheque especial? (s/n)");
                    boolean desejaChequeEspecial = scanner.nextBoolean();
                    Conta conta = new Conta(cliente, banco, valorDepositoInicial, desejaChequeEspecial);
                    System.out.println("Conta criada com sucesso!");
                    break;
                case 2:
                    System.out.println("Opção consultar saldo selecionada.");
                    break;
                case 3:
                    System.out.println("Opção consultar cheque especial selecionada.");
                    break;
                case 4:
                    System.out.println("Opção depositar selecionada.");
                    break;
                case 5:
                    System.out.println("Opção sacar selecionada.");
                    break;
                case 6:
                    System.out.println("Opção pagar boleto selecionada.");
                    break;
                case 7:
                    System.out.println("Opção verificar uso do cheque especial selecionada.");
                    break;
                case 0:
                    System.out.println("Encerrando o programa ...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    private void exibirOpcoes() {
        System.out.println("\n=== MENU ===");
        System.out.println("1 - Criar conta");
        System.out.println("2 - Consultar saldo");
        System.out.println("3 - Consultar cheque especial");
        System.out.println("4 - Depositar dinheiro");
        System.out.println("5 - Sacar dinheiro");
        System.out.println("6 - Pagar boleto");
        System.out.println("7 - Verificar se está usando cheque especial");
        System.out.println("0 - Sair");
    }

    private int lerOpcao() {
        while (true) {
            try {
                System.out.print("Escolha uma opção: ");
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }
}