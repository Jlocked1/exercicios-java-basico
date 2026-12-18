
import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Digite um número:\n");

        var numeroRecebido = scanner.nextInt();

        for(var i = 1; i<=10; i++) {
            System.out.printf("%s * %s = %s\n", i, numeroRecebido, i*numeroRecebido);
        }

        scanner.close();
    }
}
