import java.util.Scanner;

public class Main {

    private static ContaBancaria contaBancaria = new ContaBancaria(2000);
    private static Scanner sc = new Scanner(System.in);

    static void main() {

        int option = -1;

        while(option != 0) {

            System.out.println(" ==== MENU DE AÇÕES DO BANCO ====");
            System.out.println("1 - Consultar Saldo");
            System.out.println("2 - Consultar Cheque Especial");
            System.out.println("3 - Depositar Saldo");
            System.out.println("4 - Sacar Dinheiro");
            System.out.println("5 - Pagar um Boleto");
            System.out.println("6 - Verificar uso do cheque especial");
            System.out.println("0 - Sair");

            option = sc.nextInt();

            switch (option) {
                case 0 -> System.out.println("Encerrando programa...");
                case 1 -> consultarSaldo();
                case 2 -> consultaChequeEspecial();
                case 3 -> depositarDinheiro();
                case 4 -> sacarDinheiro();
                case 5 -> pagarBoleto();
                case 6 -> isContaUsandoCheque();
                default -> System.out.println("Nenhuma opção válida, por favor, tente com uma opção válida");
            }
        }

        sc.close();
    }

    private static void isContaUsandoCheque() {
        System.out.println(contaBancaria.isUsandoCheque() ? "Usando cheque" : "Não está usando cheque");
    }

    private static void pagarBoleto() {
        System.out.println("Digite o valor do pagamento: ");
        double valor = sc.nextDouble();
        contaBancaria.pagar(valor);
    }

    private static void consultaChequeEspecial() {
        System.out.println("Limite de cheque especial: " + contaBancaria.consultarChequeEspecial());
    }

    private static void consultarSaldo() {
        System.out.println("Saldo atual: " + contaBancaria.consultarSaldo());
    }

    private static void sacarDinheiro() {
        System.out.println("Digite o valor para saque:");
        int valor = sc.nextInt();
        contaBancaria.sacar(valor);
    }

    private static void depositarDinheiro() {
        System.out.println("Digite o valor para depósito:");
        double valor = sc.nextDouble();

        contaBancaria.depositar(valor);
    }
}
