import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static RelogioBRL brl = new RelogioBRL();
    static RelogioUSA usa = new RelogioUSA();

    public static void main(String[] args) {

        do {
            System.out.println("=== CONVERSOR DE HORÁRIOS (BRASILEIRO E AMERICANO) ===");
            System.out.println("1 - Converter americano para brasileiro");
            System.out.println("2 - Converter brasileiro para americano");
            System.out.println("0 - Encerrar");

            int option = sc.nextInt();

            switch (option) {
                case 0:
                    System.exit(0);
                    break;
                case 1:
                    usaParaBrl();
                    break;
                case 2:
                    brlParaUsa();
                    break;
                default:
                    System.out.println("Opção inválida tente novamente.");
                    break;
            }
        } while (true);
    }

    private static void usaParaBrl() {
        System.out.println("Digite a hora (entre 00 e 12):");
        int hora = sc.nextInt();
        System.out.println("Digite o minuto (entre 00 e 59):");
        int minuto = sc.nextInt();
        System.out.println("Digite o segundo (entre 00 e 59):");
        int segundo = sc.nextInt();
        System.out.println("Digite o período (AM ou PM):");
        String periodo = sc.next();

        usa.setHora(hora);
        usa.setMinuto(minuto);
        usa.setSegundo(segundo);
        usa.setPeriod(periodo);

        brl.recebeRelogio(usa);

        System.out.println("O horário em padrão brasileiro eh:");
        System.out.println(brl.formatar());
        System.out.println("Aperte qualquer tecla para continuar...");
        sc.nextLine();
        sc.nextLine();
    }

    private static void brlParaUsa() {
        System.out.println("Digite a hora (entre 00 e 23):");
        int hora = sc.nextInt();
        System.out.println("Digite o minuto (entre 00 e 59):");
        int minuto = sc.nextInt();
        System.out.println("Digite o segundo (entre 00 e 59):");
        int segundo = sc.nextInt();

        brl.setHora(hora);
        brl.setMinuto(minuto);
        brl.setSegundo(segundo);

        usa.recebeRelogio(brl);

        System.out.println("O horário em padrão americano eh:");
        System.out.println(usa.formatar());
        System.out.println("Aperte qualquer tecla para continuar...");
        sc.nextLine();
        sc.nextLine();
    }
}
