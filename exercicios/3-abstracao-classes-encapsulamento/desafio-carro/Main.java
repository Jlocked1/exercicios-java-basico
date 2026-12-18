import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final Carro carro = new Carro();

    static void main() {
        int option;

        do {
            System.out.println("=== MENU DE AÇÕES ===");
            System.out.println("1 - Ligar o Carro");
            System.out.println("2 - Desligar o Carro");
            System.out.println("3 - Acelerar o Carro");
            System.out.println("4 - Diminuir velocidade do Carro");
            System.out.println("5 - Direcionar para a esquerda");
            System.out.println("6 - Direcionar para a direita");
            System.out.println("7 - Verificar velocidade");
            System.out.println("8 - Trocar marcha do Carro");
            System.out.println("0 - Sair");

            option = sc.nextInt();

            switch (option) {
                case 0 -> System.exit(0);
                case 1 -> ligarCarro();
                case 2 -> desligarCarro();
                case 3 -> acelerarVelocidade();
                case 4 -> diminuirVelocidade();
                case 5 -> virarEsquerda();
                case 6 -> virarDireita();
                case 7 -> verificarVelocidade();
                case 8 -> mudarMarcha();
                default -> System.out.println("Opção inválida, tente novamente");
            }
        } while (option != 0);

        sc.close();
    }

    public static void ligarCarro() {
        carro.setLigarDesligar(true);
        System.out.println("Carro ligado");
    }

    public static void desligarCarro() {
        if(carro.getMarchas() != 0 || carro.getVelocidade() != 0) {
            System.out.println("O carro só pode desligar quando estiver no ponto morto e com velocidade 0");
            return;
        }

        carro.setLigarDesligar(false);
        System.out.println("Carro desligado");
    }

    public static void verificarVelocidade() {
        if(!isLigado()) {
            System.out.println("Carro desligado, ligue-o primeiro");
            return;
        }
        System.out.println("Velocidade atual: " + carro.getVelocidade());
    }

    public static void acelerarVelocidade() {
        if(!isLigado()) {
            System.out.println("Carro desligado, ligue-o primeiro");
            return;
        }

        var velocidadeAtual = carro.getVelocidade();

        switch (carro.getMarchas()) {
            case 0 -> System.out.println("Carro no ponto morto, aumente o valor da marcha");
            case 1 -> { if (velocidadeAtual < 20) carro.setVelocidade(++velocidadeAtual); }
            case 2 -> { if (velocidadeAtual >= 21 && velocidadeAtual < 40) carro.setVelocidade(++velocidadeAtual); }
            case 3 -> { if (velocidadeAtual >= 41 && velocidadeAtual < 60) carro.setVelocidade(++velocidadeAtual); }
            case 4 -> { if (velocidadeAtual >= 61 && velocidadeAtual < 80) carro.setVelocidade(++velocidadeAtual); }
            case 5 -> { if (velocidadeAtual >= 81 && velocidadeAtual < 100) carro.setVelocidade(++velocidadeAtual); }
            case 6 -> { if (velocidadeAtual >= 101 && velocidadeAtual < 120) carro.setVelocidade(++velocidadeAtual); }
            default -> System.out.println("Valor inválido");
        }
    }

    public static void diminuirVelocidade() {
        if(!isLigado()) {
            System.out.println("Carro desligado, ligue-o primeiro");
            return;
        }

        var velocidadeAtual = carro.getVelocidade();

        switch (carro.getMarchas()) {
            case 0 -> System.out.println("Carro no ponto morto, não há mais como diminuir");
            case 1 -> { if (velocidadeAtual > 0) carro.setVelocidade(--velocidadeAtual); }
            case 2 -> { if (velocidadeAtual > 21) carro.setVelocidade(--velocidadeAtual); }
            case 3 -> { if (velocidadeAtual > 41) carro.setVelocidade(--velocidadeAtual); }
            case 4 -> { if (velocidadeAtual > 61) carro.setVelocidade(--velocidadeAtual); }
            case 5 -> { if (velocidadeAtual > 81) carro.setVelocidade(--velocidadeAtual); }
            case 6 -> { if (velocidadeAtual > 101) carro.setVelocidade(--velocidadeAtual); }
            default -> System.out.println("Valor inválido");
        }
    }

    public static void mudarMarcha() {
        if(!isLigado()) {
            System.out.println("Carro desligado, ligue-o primeiro");
            return;
        }

        if(carro.getMarchas() == 6) {
            var marchaDiminui = carro.getMarchas();
            carro.setMarchas(--marchaDiminui);
            System.out.println("Valor máximo atingido, dimiuindo...");
            return;
        }

        int marchaValor = carro.getMarchas();
        marchaValor++;
        carro.setMarchas(marchaValor);
        System.out.println("Aumentando a marcha... Macha atual: " + carro.getMarchas());
    }

    public static void virarEsquerda() {
        if(!isLigado()) {
            System.out.println("Carro desligado, ligue-o primeiro");
            return;
        }

        if(carro.getVelocidade() > 40 || carro.getVelocidade() < 1) {
            System.out.println("O carro está com velocidade superior a 40km ou inferior que 1km");
            System.out.println("Tente novamente com uma velocidade nestes intervalos");
            return;
        }

        System.out.println("Carro virando para a esquerda...");
    }

    public static void virarDireita() {
        if(!isLigado()) {
            System.out.println("Carro desligado, ligue-o primeiro");
            return;
        }

        if(carro.getVelocidade() > 40 || carro.getVelocidade() < 1) {
            System.out.println("O carro está com velocidade superior a 40km ou inferior que 1km");
            System.out.println("Tente novamente com uma velocidade nestes intervalos");
            return;
        }

        System.out.println("Carro virando para a direita...");
    }

    public static boolean isLigado() {
        return carro.getLigarDesligar();
    }
}