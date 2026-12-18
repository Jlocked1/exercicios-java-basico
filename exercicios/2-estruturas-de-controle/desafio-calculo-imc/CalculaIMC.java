
import java.util.Scanner;

public class CalculaIMC {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        /*
         OBS: Use vírgula se o seu SO for em ptbr ou PONTO se for US
        */

        System.out.printf("Digite seu peso:\n");
        var peso = scanner.nextDouble();

        System.out.printf("Digite sua altura:\n");
        var altura = scanner.nextDouble();

        var imc = peso / (Math.pow(altura, 2));

        if(imc <= 18.5) {
            System.out.printf("Abaixo do peso\n");
        } else if (imc >= 18.6 && imc <= 24.9) {
            System.out.printf("Peso ideal\n");
        } else if (imc >= 25.0 && imc <= 29.9) {
            System.out.printf("Levemente acima do peso\n");
        } else if (imc >= 30 && imc <= 34.9) {
            System.out.printf("Obesidade Grau I\n");
        } else if (imc >= 35.0 && imc <= 39.9) {
            System.out.printf("Obesidade Grau II (Severa)\n");
        } else {
            System.out.printf("Obesidade Grau III (Mórbida)\n");
        }

        scanner.close();
    }
}
