
import java.util.Scanner;

public class DiferencaIdades {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Digite a idade de uma pessoa:\n");
        var idade1 = scanner.nextInt();

        System.out.printf("Digite a idade de uma segunda pessoa:\n");
        var idade2 = scanner.nextInt();

        var diferenca = 0;

        if(idade1 > idade2) {
            diferenca = idade1 - idade2;
        } else {
            diferenca = idade2 - idade1;
        }

        System.out.printf("A diferença entre as idades é %s\n", diferenca);

        scanner.close();
    }
}
