public class Gerente extends Usuarios {

    // Construtor para settar a flag do objeto true
    public Gerente() {
        super(true);
    }

    public void gerarRelatorioFinanceiro() {
        System.out.println("planilha.xslx gerado com sucesso!");
    }

    public void consultarVendas(int qtdVendas, double valoresVendas) {
        System.out.println("Quantidade de vendas: "+ qtdVendas);
        System.out.println("Valor total das vendas: "+valoresVendas);
    }
}
