// Usar vírgula pra números com casas decimais no idioma do SO ptbr
// Se for no idioma do SO for inglês aí sim usamos ponto, para separar as casas decimais

import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int option = -1;
        double resultado;

        while(true) {
            System.out.println("Escolha uma forma geométrica para calcular sua área");
            System.out.println("1 - Calcular área do quadrado");
            System.out.println("2 - Calcular área do retângulo");
            System.out.println("3 - Calcular área do círculo");
            System.out.println("0 - Encerrar programa");

            option = scanner.nextInt();

            switch (option) {
                case 0:
                    System.exit(0);
                    break;
                case 1:
                    resultado = computarAreaQuadrado().getArea();
                    System.out.println("Resultado: "+resultado);
                    System.out.println("Aperte qualquer tecla para continuar...");
                    scanner.nextLine();
                    break;
                case 2:
                    resultado = computarAreaRetangulo().getArea();
                    System.out.println("Resultado: "+resultado);
                    System.out.println("Aperte qualquer tecla para continuar...");
                    scanner.nextLine();
                    break;
                case 3:
                    resultado = computarAreaCirculo().getArea();
                    System.out.println("Resultado: "+resultado);
                    System.out.println("Aperte qualquer tecla para continuar...");
                    scanner.nextLine();
                    break;
            }
        }
    }

    static FormaGeometrica computarAreaQuadrado() {
        System.out.println("Digite a medida do lado:");
        double lado = scanner.nextDouble();
        scanner.nextLine();
        return new Quadrado(lado);
    }

    static FormaGeometrica computarAreaRetangulo() {
        System.out.println("Digite a medida da base:");
        double base = scanner.nextDouble();
        System.out.println("Digite a medida da altura:");
        double altura = scanner.nextDouble();
        return new Retangulo(altura, base);
    }

    static FormaGeometrica computarAreaCirculo() {
        System.out.println("Digite a medida do raio:");
        double raio = scanner.nextDouble();
        return new Circulo(raio);
    }
}
