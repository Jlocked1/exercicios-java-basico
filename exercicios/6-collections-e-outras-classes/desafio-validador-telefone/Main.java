import formatter.Formatador;

import java.util.Scanner;

public class Main {

     public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
         Formatador format = new Formatador();

         System.out.println("Informe o número:");
         String numero = scanner.nextLine();

         System.out.println("Tentando formatar número...");
         format.formatar(numero);

         if(format.getTipo() == null) {
             System.out.println("Número Inválido");
             scanner.close();
             return;
         }

         System.out.printf("Número formatado: %s, Tipo de Número: %s", format.getNumero(), format.getTipo());

         scanner.close();
     }
}
