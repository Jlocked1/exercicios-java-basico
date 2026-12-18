// TODO: Comunicação entre realizarVendas() -> Classe Vendedor com receberPagamentos() -> classe Atendente.

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static Gerente manager = new Gerente();
    static Vendedor seller = new Vendedor();
    static Atendente clerk = new Atendente();

    public static void main(String[] args) {
        int option;

        do {
            System.out.println("=== Menu de Usuarios ===");
            System.out.println("1 - Log In");
            System.out.println("0 - Sair");

            option = sc.nextInt();

            switch (option) {
                case 0:
                    System.out.println("Encerrando...");
                    System.exit(0);
                    break;
                case 1:
                    usuariosMenu();
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente");
                    break;
            }

        } while (true);
    }

    public static void usuariosMenu() {
        int option;

        System.out.println("=== Escolha o tipo de usuario ===");
        System.out.println("1 - Gerente");
        System.out.println("2 - Vendedor");
        System.out.println("3 - Atendente");
        System.out.println("0 - Voltar");

        option = sc.nextInt();

        switch (option) {
            case 0:
                break;
            case 1:
                managerLogin();
                break;
            case 2:
                sellerLogin();
                break;
            case 3:
                clerkLogin();
                break;

        }

    }

    private static void managerLogin() {
        int opcao;
        manager.realizarLogin();

        do {
            System.out.println("=== Dados do usuário: ===");
            System.out.println("Nome: "+manager.getNome());
            System.out.println("Email: "+manager.getEmail());
            System.out.println("Senha: "+manager.getSenha());

            System.out.println("=== Opções: ===");
            System.out.println("1 - Alterar dados");
            System.out.println("2 - Alterar senha");
            System.out.println("3 - Gerar relatório");
            System.out.println("4 - Consultar vendas");
            System.out.println("0 - Logoff");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 0:
                    return;
                case 1:
                    System.out.println("Digite o novo nome:");
                    String nome = sc.nextLine();
                    System.out.println("Digite o novo email:");
                    String email = sc.nextLine();
                    manager.alterarDados(nome, email);
                    System.out.println("Pressione uma tecla para continuar...");
                    sc.nextLine();
                    break;
                case 2:
                    System.out.println("Digite a nova senha:");
                    String newPassword = sc.next();
                    manager.alterarSenha(newPassword);
                    System.out.println("Pressione uma tecla para continuar...");
                    sc.nextLine();
                    break;
                case 3:
                    manager.gerarRelatorioFinanceiro();
                    System.out.println("Pressione uma tecla para continuar...");
                    sc.nextLine();
                    break;
                case 4:
                    manager.consultarVendas(seller.consultarVendas(), clerk.getValorEmCaixa());
                    System.out.println("Pressione uma tecla para continuar...");
                    sc.nextLine();
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente");
                    System.out.println("Pressione uma tecla para continuar...");
                    sc.nextLine();
                    break;
            }

        } while (true);
    }

    private static void sellerLogin() {
        seller.realizarLogin();

        do {
            System.out.println("=== Dados do usuário: ===");
            System.out.println("Nome: "+seller.getNome());
            System.out.println("Email: "+seller.getEmail());
            System.out.println("Senha: "+seller.getSenha());
            System.out.println("Vendas: "+seller.consultarVendas());

            System.out.println("=== Opções: ===");
            System.out.println("1 - Alterar dados");
            System.out.println("2 - Alterar senha");
            System.out.println("3 - Vender produto");
            System.out.println("0 - Logoff");

            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 0:
                    return;
                case 1:
                    System.out.println("Digite o novo nome:");
                    String nome = sc.nextLine();
                    System.out.println("Digite o novo email:");
                    String email = sc.nextLine();
                    seller.alterarDados(nome, email);
                    System.out.println("Pressione uma tecla para continuar...");
                    sc.nextLine();
                    break;
                case 2:
                    System.out.println("Digite a nova senha:");
                    String newPassword = sc.next();
                    seller.alterarSenha(newPassword);
                    System.out.println("Pressione uma tecla para continuar...");
                    sc.nextLine();
                    break;
                case 3:
                    seller.realizarVenda();
                    System.out.println("Pressione uma tecla para continuar...");
                    sc.nextLine();
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente");
                    System.out.println("Pressione uma tecla para continuar...");
                    sc.nextLine();
                    break;
            }

        } while (true);
    }

    private static void clerkLogin() {
        clerk.realizarLogin();

        do {
            System.out.println("=== Dados do usuário: ===");
            System.out.println("Nome: " + clerk.getNome());
            System.out.println("Email: " + clerk.getEmail());
            System.out.println("Senha: " + clerk.getSenha());

            System.out.println("=== Opções: ===");
            System.out.println("1 - Alterar dados");
            System.out.println("2 - Alterar senha");
            System.out.println("3 - Abrir caixa");
            System.out.println("4 - Fechar caixa");
            System.out.println("5 - Receber pagamento");
            System.out.println("0 - Logoff");

            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 0:
                    return;
                case 1:
                    System.out.println("Digite o novo nome:");
                    String nome = sc.nextLine();
                    System.out.println("Digite o novo email:");
                    String email = sc.nextLine();
                    clerk.alterarDados(nome, email);
                    System.out.println("Pressione uma tecla para continuar...");
                    sc.nextLine();
                    break;
                case 2:
                    System.out.println("Digite a nova senha:");
                    String newPassword = sc.next();
                    clerk.alterarSenha(newPassword);
                    System.out.println("Pressione uma tecla para continuar...");
                    sc.nextLine();
                    break;
                case 3:
                    System.out.println("Abrindo caixa...");
                    System.out.println("Valor disponível: " + clerk.getValorEmCaixa());
                    System.out.println("Pressione uma tecla para continuar...");
                    sc.nextLine();
                    break;
                case 4:
                    System.out.println("Fechando caixa...");
                    clerk.fecharCaixa();
                    System.out.println("Pressione uma tecla para continuar...");
                    sc.nextLine();
                    break;
                case 5:
                    System.out.println("Digite o valor do produto:");
                    double valorProduto = sc.nextDouble();
                    clerk.receberPagamentos(valorProduto);
                    System.out.println("Pressione uma tecla para continuar...");
                    sc.nextLine();
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente");
                    System.out.println("Pressione uma tecla para continuar...");
                    sc.nextLine();
                    break;
            }

        } while (true);
    }
}
