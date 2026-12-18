import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        do {
                System.out.println("=== Sistema de Impostos de Produtos ===");
            System.out.println("1 - Alimentação");
            System.out.println("2 - Saúde e bem estar");
            System.out.println("3 - Vestuário");
            System.out.println("4 - Cultura");
            System.out.println("0 - Encerrar programa");

            int option = sc.nextInt();

            switch (option) {
                case 1 -> {
                    Tributavel alimentoTaxado = new Alimento("Pizza", 10.29);
                    System.out.println("Imposto a pagar: "+alimentoTaxado.getImposto());
                }
                case 2 -> {
                    Tributavel consultasMedicasTaxado = new SaudeBemEstar("Consultas", 139.89);
                    System.out.println("Imposto a pagar: "+consultasMedicasTaxado.getImposto());
                }
                case 3 -> {
                    Tributavel vestuarioTaxado = new Vestuario("Roupas", 147.09);
                    System.out.println("Imposto a pagar: "+vestuarioTaxado.getImposto());
                }
                case 4 -> {
                    Tributavel culturaTaxada = new Cultura("Festividades", 1234.99);
                    System.out.println("Imposto a pagar: "+culturaTaxada.getImposto());
                }
                case 0 -> System.exit(0);
                default -> System.out.println("Opção inválida. tente novamente");
            }
        } while(true);
    }
}
