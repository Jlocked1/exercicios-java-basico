
/*
 Escreva um código que o usuário entre com um primeiro número,
 um segundo número maior que o primeiro e escolhe entre a opção par e impar,
 com isso o código deve informar todos os
 números pares ou ímpares (de acordo com a seleção inicial)
 no intervalo de números informados,
 incluindo os números informados e em ordem decrescente;
*/

import java.util.Scanner;

public class ImparOuPar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Digite um número inteiro:\n");
        var primeiroNumero = scanner.nextInt();

        System.out.printf("Digite um segundo número inteiro:\n");
        var segundoNumero = scanner.nextInt();
        if(segundoNumero <= primeiroNumero) {
            System.out.printf("Número menor ou igual ao primeiro, tente novamente com um número maior");
            return;
        }

        System.out.printf("Digite 0 para par ou 1 para impar:\n");
        var opcao = scanner.nextInt();

        if(opcao != 1 && opcao != 0) {
            System.out.printf("Opção inválida!\n");
            return;
        }

        for(var i = segundoNumero; i>=primeiroNumero; i--) {
            if(i%2==opcao) {
                System.out.printf("%s ", i);
            }
        }

        scanner.close();
    }
}
