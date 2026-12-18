
import java.util.Scanner;

public class AreaQuadrado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Digite o valor do lado de um quadrado:\n");
        var lado = scanner.nextInt();

        var areaQuadrado = lado*lado;

        System.out.printf("A área do quadrado é %s", areaQuadrado);

        scanner.close();
    }
}
