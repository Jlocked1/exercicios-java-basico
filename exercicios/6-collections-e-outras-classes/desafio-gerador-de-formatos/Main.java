import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        List<Campo> listUserInput = new ArrayList<>();
        TipoCampo tipo;
        Campo campos;
        String[] array;

        var userInput = scanner.nextLine();

        while(!userInput.isBlank()) {
            // System.out.println(userInput);

            array = userInput.split(";");

            if(array.length != 3) {
                System.out.println("Inválido, tente novamente.");
            } else {
                var tipoDigitado = array[2].replaceAll(" ", "").toUpperCase();
                var valorDigitado = true;
                // System.out.println(tipoDigitado);
                tipo = null;
                // Alternativa: percorrer TipoCampo.values() para localizar o tipo informado.
                switch (tipoDigitado) {
                    case "TEXTO" -> tipo = TipoCampo.TEXTO;
                    case "DATA" -> tipo = TipoCampo.DATA;
                    case "DATA_HORA" -> tipo = TipoCampo.DATA_HORA;
                    case "INTEIRO" -> {
                        tipo = TipoCampo.INTEIRO;
                        valorDigitado = array[1].matches("-?\\d+");
                    }
                    case "DECIMAL" -> {
                        tipo = TipoCampo.DECIMAL;
                        valorDigitado = array[1].matches("-?\\d+(\\.\\d+)?");
                    }
                    case "BOOLEANO" -> {
                        tipo = TipoCampo.BOOLEANO;
                        valorDigitado = array[1].equalsIgnoreCase("true") || array[1].equalsIgnoreCase("false");
                    }
                    default -> System.out.println("Tipo inválido");
                }

                if (tipo != null && valorDigitado) {
                    campos = new Campo(array[0], array[1], tipo);
                    listUserInput.add(campos);
                } else {
                    System.out.println("Tipo ou valor inválidos.");
                }

                // System.out.println(tipo);
            }

            // System.out.println(Arrays.toString(array));

            userInput = scanner.nextLine();
        }

        System.out.println();

        GeradorJSON geradorJson = new GeradorJSON();
        System.out.println(geradorJson.gerar(listUserInput));

        System.out.println();

        GeradorXML geradorXML = new GeradorXML();
        System.out.println(geradorXML.gerar(listUserInput));

        System.out.println();

        GeradorYAML geradorYAML = new GeradorYAML();
        System.out.println(geradorYAML.gerar(listUserInput));

        System.out.println();

        /*
        for(Campo c : listUserInput) {
            System.out.printf("%s;%s;%s\n", c.getNome(), c.getValor(), c.getTipo());
        }
        */

        scanner.close();
    }
}
