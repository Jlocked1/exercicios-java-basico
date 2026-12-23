import java.util.List;

public class GeradorYAML {

    public String gerar(List<Campo> campos) {
        StringBuilder yaml = new StringBuilder();

        yaml.append("\n");

        for(Campo campo : campos) {
            yaml.append("nome: " + campo.getNome() + "\n")
                    .append("valor: " +campo.getValor() + "\n")
                    .append("tipo: "+campo.getTipo() + "\n\n");
        }

        yaml.append("\n");

        return yaml.toString();
    }
}
