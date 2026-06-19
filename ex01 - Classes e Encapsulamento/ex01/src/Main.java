import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opt = -1;

        Conta conta = new Conta();
        Banco banco = new Banco();
        Cliente cliente = new Cliente();

        do {
            System.out.println("\n=== Escolha uma opção ===");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Consultar saldo");
            System.out.println("3 - Consultar cheque especial");
            System.out.println("4 - Depositar dinheiro");
            System.out.println("5 - Sacar dinheiro");
            System.out.println("6 - Pagar um boleto");
            System.out.println("7 - Verificar se uma conta está usando cheque especial");
            System.out.println("0 - Sair");

            opt = scanner.nextInt();
            scanner.nextLine();

            switch (opt) {
                case 1:
                    System.out.println("Em qual banco essa conta será criada?");
                    String nomeBanco = scanner.next();
                    banco.setNome(nomeBanco);
                    conta.setBanco(banco);
                    banco.setConta(conta);
                    System.out.println("A conta será criada no banco " + banco.getNome());
                    scanner.nextLine();
                    System.out.println("Quem será o titular da conta?");
                    String titular = scanner.next();
                    scanner.nextLine();
                    cliente.setNome(titular);
                    conta.setDono(cliente);
                    System.out.println("Uma conta foi criada no nome do Sr(a) " + cliente.getNome());
                    System.out.println("Digite um valor para depósito inicial nessa conta");
                    double saldo = scanner.nextDouble();
                    scanner.nextLine();
                    conta.setSaldo(saldo);
                    System.out.println("Feito depósito de R$" + conta.getSaldo());
                    System.out.println("Essa conta irá usar cheque especial? (s) ou (n)");
                    String hasCheque = scanner.next();
                    scanner.nextLine();
                    while(!hasCheque.equalsIgnoreCase("s") &&
                          !hasCheque.equalsIgnoreCase("n")){
                        System.out.println("Digite uma opção válida!");
                        System.out.println("Essa conta irá usar cheque especial? (s) ou (n)");
                        hasCheque = scanner.next();
                        scanner.nextLine();
                    }
                    if(hasCheque.equalsIgnoreCase("s")){
                        if(conta.getSaldo() <= 500){
                            conta.setChequeEspecial(50);
                        } else {
                            conta.setChequeEspecial(conta.getSaldo() * 0.5);
                        }
                    }
                    break;
                case 2:
                    System.out.println("Seu saldo em conta é R$" + conta.getSaldo() + ".");
                    break;
                case 3:
                    System.out.println("Você possui R$" + conta.getChequeEspecial() + " em cheque especial.");
                    break;
                case 4:
                    System.out.println("Quanto você deseja depositar?");
                    double valorDeposito = scanner.nextDouble();
                    scanner.nextLine();
                    conta.setSaldo(conta.getSaldo() + valorDeposito);
                    System.out.println("Seu saldo agora é de R$" + conta.getSaldo() + ".");
                    break;
                case 5:
                    System.out.println("Quanto você deseja sacar?");
                    double valorSaque = scanner.nextDouble();
                    scanner.nextLine();
                    if(valorSaque > (conta.getSaldo() + conta.getChequeEspecial())){
                        System.out.println("Você não tem saldo suficiente!");
                    } else {
                        if(valorSaque < conta.getSaldo()){
                            conta.setSaldo(conta.getSaldo()- valorSaque);
                        } else {
                            valorSaque -= conta.getSaldo();
                            conta.setSaldo(0);
                            conta.setChequeEspecial(conta.getChequeEspecial() - valorSaque);
                            System.out.println("Usando cheque especial");
                        }

                        System.out.println("Seu saldo agora é de R$" + conta.getSaldo() + ".");
                    }
                    break;
                case 6:
                    System.out.println("De quanto é o boleto que você deseja pagar?");
                    double valorBoleto = scanner.nextDouble();
                    scanner.nextLine();
                    if(valorBoleto > conta.getSaldo()){
                        System.out.println("Você não tem saldo suficiente!");
                    } else {
                        System.out.println("Deseja usar o cheque especial? (s) ou (n)");
                        String useCheque = scanner.next();
                        scanner.nextLine();
                        while(!useCheque.equalsIgnoreCase("s") &&
                              !useCheque.equalsIgnoreCase("n")){
                            System.out.println("Digite uma opção válida!");
                            System.out.println("Deseja usar o cheque especial? (s) ou (n)");
                            useCheque = scanner.next();
                            scanner.nextLine();
                        }
                        if(useCheque.equalsIgnoreCase("s")){
                            if(conta.getChequeEspecial() >= valorBoleto){
                                conta.setChequeEspecial(conta.getChequeEspecial() - valorBoleto);
                                conta.setSaldo(conta.getSaldo() - (0.2 * conta.getChequeEspecial()));
                                System.out.println("Foi descontado da sua conta um valor de 20% sobre o valor do boleto pelo uso do cheque especial");
                            } else {
                                valorBoleto -= conta.getChequeEspecial();
                                conta.setChequeEspecial(0);
                                conta.setSaldo(conta.getSaldo() - valorBoleto);
                            }
                        }
                        conta.setSaldo(conta.getSaldo()- valorBoleto);
                        System.out.println("Seu boleto foi pago e seu saldo agora é de R$" + conta.getSaldo() + ".");
                    }
                    break;
                case 7:
                    if(conta.getChequeEspecial() > 0) {
                        System.out.println("Essa conta usa cheque especial");
                    } else {
                        System.out.println("Essa conta não usa cheque especial");
                    }
            }
        } while (opt != 0);
    }
}