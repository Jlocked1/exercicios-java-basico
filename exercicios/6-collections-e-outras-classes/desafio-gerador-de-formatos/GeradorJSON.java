import java.util.List;

public class GeradorJSON {

    public String gerar(List<Campo> campos) {
        StringBuilder json = new StringBuilder();
        json.append("[\n");

        for(int i=0; i<campos.size(); i++) {
            Campo campo = campos.get(i);

            boolean semAspas;

            switch (campo.getTipo()) {
                case INTEIRO, DECIMAL, BOOLEANO -> semAspas = true;
                default -> semAspas = false;
            }

            json.append("  {\n")
                    .append("    \"nome\": \"").append(campo.getNome()).append("\",\n")
                    .append("    \"valor\": ");

                    if(semAspas) {
                        json.append(campo.getValor());
                    } else {
                        json.append("\"").append(campo.getValor()).append("\"");
                    }

                    json.append(",\n")
                            .append("    \"tipo\": \"")
                            .append(campo.getTipo())
                            .append("\"\n")
                    .append("  }");

            if(i < campos.size() - 1) {
                json.append(",");
            }

            json.append("\n");
        }

        json.append("]");
        return json.toString();
    }
}
