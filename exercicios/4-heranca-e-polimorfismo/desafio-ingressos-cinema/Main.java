import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static IngressoFamilia fml = new IngressoFamilia();
    static Ingresso meia = new IngressoMeiaEntrada();

    public static void main(String[] args) {
        int option;

        do {
            System.out.println("==== MENU DE CINEMA ====");
            System.out.println("1 - Escolha o Filme");
            System.out.println("0 - Sair");

            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 0:
                    System.out.println("Encerrando...");
                    break;
                case 1:
                    listaFilmes();
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente");
                    break;
            }
        } while (option != 0);

        sc.close();
    }

    static void listaFilmes() {
        String[] filmes = new String[]{"Filme 1", "Filme 2", "Filme 3"};
        int tipoAudio;
        int opcaofilme;
        int opcaoIngresso;

        System.out.println("Selecione um filme");

        for(int i=0; i<3; i++) {
            System.out.println( (i+1) + " - " + filmes[i]);
        }

        opcaofilme = sc.nextInt() - 1;

        System.out.println("Selecione o tipo de áudio");

        System.out.println("1 - legendado");
        System.out.println("2 - dublado");

        tipoAudio = sc.nextInt();

        boolean opcaoAudio = tipoAudio == 1;

        System.out.println("Escolha o tipo de ingresso:");

        System.out.println("1 - Ingresso Família");
        System.out.println("2 - Ingresso Meia");
        System.out.println("0 - Encerrar");

        opcaoIngresso = sc.nextInt();

        if(opcaoIngresso == 1) {
            System.out.println("Digite a quantidade de pessoas:");
            fml.setQtdPessoas(sc.nextInt());
        }

        switch (opcaoIngresso) {
            case 0:
                System.exit(0);
                break;
            case 1:
                fml.setNomeDoFilme(filmes[opcaofilme]);
                fml.setTipoDeAudio(opcaoAudio);
                fml.setValor(29.00);
                System.out.println("Sua compra final:");
                System.out.println(fml.getNomeDoFilme());
                System.out.println(fml.getValor());
                break;
            case 2:
                meia.setNomeDoFilme(filmes[opcaofilme]);
                meia.setTipoDeAudio(opcaoAudio);
                meia.setValor(29.00);
                System.out.println("Sua compra final:");
                System.out.println(meia.getNomeDoFilme());
                System.out.println(meia.getValor());
                break;
            default:
                System.out.println("Opção inválida. Tente novamente");
        }
    }
}
