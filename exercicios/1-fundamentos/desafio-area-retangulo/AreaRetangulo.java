
import java.util.Scanner;

public class AreaRetangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Digite o valor da base do retângulo:\n");
        var base = scanner.nextInt();

        System.out.printf("Digite o valor da altura do retângulo:\n");
        var altura = scanner.nextInt();

        var areaRetangulo = base*altura;

        System.out.printf("A área do retangulo é %s", areaRetangulo);

        scanner.close();
    }
}
