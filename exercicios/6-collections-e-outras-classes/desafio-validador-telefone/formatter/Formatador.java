package formatter;

public class Formatador {

    private String numero;

    private TipoNumero tipo;

    public TipoNumero getTipo() {
        return tipo;
    }

    public String limparNumero() {
        return numero.replaceAll("\\D", "");
    }

    public void formatar(String numero) {

        this.numero = numero;
        String numeroLimpo = limparNumero();
        this.tipo = null;

        if(numeroLimpo.length() == 8) {
            tipo = TipoNumero.FIXO;
            this.numero = numeroLimpo.substring(0, 4).concat("-").concat(numeroLimpo.substring(4, 8));
        } else if (numeroLimpo.length() == 9) {
            tipo = TipoNumero.CELULAR;
            this.numero = numeroLimpo.substring(0, 5).concat("-").concat(numeroLimpo.substring(5, 9));
        } else if (numeroLimpo.length() == 10) {
            tipo = TipoNumero.FIXO;
            String prefix = numeroLimpo.substring(0, 2);
            String middle = numeroLimpo.substring(2, 6);
            String posfix = numeroLimpo.substring(6, 10);
            this.numero = String.format("(%s)%s-%s", prefix, middle, posfix);
        } else if (numeroLimpo.length() == 11) {
            tipo = TipoNumero.CELULAR;
            this.numero = String.format("(%s)%s-%s", numeroLimpo.substring(0, 2), numeroLimpo.substring(2, 7), numeroLimpo.substring(7, 11));
        }
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }
}
