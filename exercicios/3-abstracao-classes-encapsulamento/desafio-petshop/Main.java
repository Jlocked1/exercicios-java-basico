import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final PetWasher petMachine = new PetWasher();

    public static void main(String[] args) {
        var option = -1;

        do {
            System.out.printf(" === Escolha uma das opções ===\n");
            System.out.printf("1 - Dar banho no pet\n");
            System.out.printf("2 - Abastecer máquina (água)\n");
            System.out.printf("3 - Abastecer máquina (shampoo)\n");
            System.out.printf("4 - Verificar água da máquina\n");
            System.out.printf("5 - Verificar shampoo da máquina\n");
            System.out.printf("6 - Verificar se há pet na máquina\n");
            System.out.printf("7 - Colocar pet na máquina\n");
            System.out.printf("8 - Retirar pet da máquina\n");
            System.out.printf("9 - Limpar máquina\n");
            System.out.printf("0 - Sair\n");
            option = scanner.nextInt();

            switch (option) {
                case 1 -> petMachine.takeAShower();
                case 2 -> putWater();
                case 3 -> putShampoo();
                case 4 -> verifyWater();
                case 5 -> verifyShampoo();
                case 6 -> printIfHasPet(); // Extract Method
                case 7 -> putPetInPetMachine();
                case 8 -> petMachine.removePet();
                case 9 -> petMachine.wash();
                case 0 -> System.exit(0);
                default -> System.out.printf("Opção inválida, tente novamente\n");
            }

        } while(option != 0);

        scanner.close();
    }

    private static void putShampoo() {
        System.out.printf("Tentando colocar shampoo na máquina\n");
        petMachine.addShampoo();
    }

    private static void putWater() {
        System.out.printf("Tentando colocar água na máquina\n");
        petMachine.addWater();
    }

    private static void verifyShampoo() {
        var amount = petMachine.getShampoo();
        System.out.printf("A máquina está no momento com %s litro(s) de shampoo\n", amount);
    }

    private static void verifyWater() {
        var amount = petMachine.getWater();
        System.out.printf("A máquina está no momento com %s litro(s) de água\n", amount);
    }

    private static void printIfHasPet() {
        var hasPet = petMachine.hasPet();
        System.out.printf("%s\n", hasPet ? "O pet está na máquina neste momento\n" : "Não há pet na máquina");
    }

    public static void putPetInPetMachine() {
        var name = "";
        // enquanto o usuário não digita um nome válido
        // travamos ele até digitar o nome válido
        while(name == null || name.isEmpty()) {
            System.out.printf("Informe o nome do pet:\n");
            scanner.next(); // Para ignorar o \n
            name = scanner.nextLine();
        }
        var pet = new Pet(name);
        petMachine.setPet(pet);
        System.out.printf("O pet %s foi colocado na máquina\n", pet.getName());
    }
}
