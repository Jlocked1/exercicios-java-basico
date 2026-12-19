import compute.Operation;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        var scanner = new Scanner(System.in);

        System.out.println("Digite a operação com base nas disponíveis: 1 - soma, 2 - subtração");

        int option = scanner.nextInt();

        while(option < 1 || option > 2) {

            System.out.println("Opção inválida, tente novamente.");
            option = scanner.nextInt();
        }

        Operation selectedOperation = Operation.values()[option - 1];

        System.out.println("Digite os números separados por vírgula (ex: 1,2,3,...)");

        String numbers = scanner.next();

        var numbersArray = Arrays.stream(numbers.split(","))
                                .mapToLong(s -> Long.parseLong(s))
                                .toArray();

        var results = selectedOperation.getCalculation().exec(numbersArray);

        System.out.println("Resultado da operação:");

        for(int i=0; i<numbersArray.length; i++) {
            System.out.printf("%d", numbersArray[i]);
            if(i<numbersArray.length-1) {
                System.out.print(selectedOperation.getSymbol());
            }
        }

        System.out.println("="+results);

        scanner.close();
    }
}
