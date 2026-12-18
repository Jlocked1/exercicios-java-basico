
/*
 Escreva um código onde o usuário informa um número inicial, posteriormente irá informar outros N números,
 a execução do código irá continuar até que o número informado dividido pelo primeiro número
 tenha resto diferente de 0 na divisão,
 números menores que o primeiro número devem ser ignorados
*/

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número inteiro, diferente de 1: ");
        int primeiroNumero = scanner.nextInt();

        while(true) {
            // Não existe x pertencente aos naturais não nulos maiores que 1,
            // que satisfaça a condição x % 1 != 0
            if(primeiroNumero == 1) {
                System.out.println("Digite um número DIFERENTE DE 1!");
                primeiroNumero = scanner.nextInt();
                continue;
            }

            System.out.println("Digite outro número inteiro: ");
            int nNumeros = scanner.nextInt();

            if(nNumeros < primeiroNumero) {
                System.out.println("Número inteiro menor que o primeiro, ignorando...");
                continue;
            }

            if(nNumeros%primeiroNumero!=0) break;
        }

        scanner.close();
    }
}
