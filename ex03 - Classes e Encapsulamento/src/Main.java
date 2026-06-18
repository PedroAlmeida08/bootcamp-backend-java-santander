import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opt = -1;

        PetMachine maquina = new PetMachine();

        do {
            System.out.println("\n=== Escolha uma opção ===");
            System.out.println("1 - Verificar se tem pet na máquina");
            System.out.println("2 - Colocar pet na máquina");
            System.out.println("3 - Dar banho em pet");
            System.out.println("4 - Retirar pet da máquina");
            System.out.println("5 - Verificar estado da máquina");
            System.out.println("6 - Limpar máquina");
            System.out.println("7 - Verificar suprimentos da máquina");
            System.out.println("8 - Abastecer água");
            System.out.println("9 - Abastecer shampoo");
            System.out.println("0 - Sair");

            opt = scanner.nextInt();
            scanner.nextLine();

            switch (opt){
                case 1:
                    System.out.println(maquina.hasPet()
                            ? "Pet " + maquina.getPet().getName() + " está na máquina!"
                            : "A máquina está vazia!");
                    break;
                case 2:
                    System.out.print("Informe o nome do pet: ");
                    String petName = scanner.nextLine();

                    if (petName.isBlank()) {
                        System.out.println("Nome inválido!");
                        break;
                    }

                    Pet pet = new Pet(petName);
                    if (maquina.setPet(pet)) {
                        System.out.println("O pet " + petName + " agora está na máquina!");
                    }
                    break;
                case 3:
                    maquina.showerPet();
                    break;
                case 4:
                    maquina.removePet();
                    break;
                case 5:
                    System.out.println("Máquina está " + (maquina.isClean() ? "limpa" : "suja"));
                    break;
                case 6:
                    maquina.setClean(true);
                    System.out.println("Máquina foi limpa!");
                    break;
                case 7:
                    System.out.println(
                            "A máquina tem " + maquina.getWater() + "L de água " +
                            "e " + maquina.getShampoo() + "L de shampoo.");
                    break;
                case 8:
                    maquina.fillWater();
                    break;
                case 9:
                    maquina.fillShampoo();
                    break;
                case 0:
                    System.out.println("Obrigado por usar nosso sistema!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opt != 0);

        scanner.close();
    }
}