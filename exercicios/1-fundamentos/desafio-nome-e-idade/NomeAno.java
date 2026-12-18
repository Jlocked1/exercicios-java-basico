
import java.time.LocalDate;
import java.util.Scanner;

public class NomeAno {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Digite seu primeiro nome:\n");
        var name = scanner.next();

        System.out.printf("Digite seu ano de nascimento:\n");
        var year = scanner.nextInt();
        // Instancia um objeto LocalDate, faz um casting do objeto pra int
        // E armazena na variavel como um tipo inteiro
        var actualYear = LocalDate.now().getYear();


        System.out.printf("Olá %s você tem %s", name, actualYear - year);
        scanner.close();
    }
}
