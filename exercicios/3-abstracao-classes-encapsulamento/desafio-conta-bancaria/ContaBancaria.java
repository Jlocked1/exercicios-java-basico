public class ContaBancaria {

    private double saldo;
    private double cheque;
    private boolean usandoCheque;
    private final double limiteOriginalCheque;
    private double taxaPendente;

    public ContaBancaria(double saldo) {
        this.saldo = saldo;
        this.usandoCheque = false;

        if(saldo > 500.0) {
            this.cheque = saldo*0.5;
            limiteOriginalCheque = this.cheque;
        } else {
            this.cheque = 50;
            limiteOriginalCheque = this.cheque;
        }
    }

    public double consultarSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if(valor < 0) {
            System.out.println("Digite um número inteiro positivo");
            return;
        }

        var chequeRestante = limiteOriginalCheque - this.cheque;
        double valorDisponível;

        if(valor > this.taxaPendente) {
            valorDisponível = valor - this.taxaPendente;
            this.taxaPendente = 0;
        } else {
            this.taxaPendente = this.taxaPendente - valor;
            valorDisponível = 0;
        }

        if(valorDisponível > chequeRestante) {
            this.cheque = limiteOriginalCheque;
            this.saldo = valorDisponível - chequeRestante;
            this.usandoCheque = false;
        } else {
            this.cheque += valorDisponível;
            this.usandoCheque = true;
        }

        System.out.println("Depósito realizado com sucesso!");
    }

    public void sacar(double saque) {
        double restante;

        if(saque < 0) {
            System.out.println("Erro! Valor de saque inválido, tente novamente");
            return;
        }

        if(this.saldo+this.cheque < saque) {
            System.out.println("Valor muito alto para saque, saldo insuficiente");
            return;
        }

        if(this.saldo < saque) {
            this.usandoCheque = true;
            restante = saque - this.saldo;
            this.cheque -= restante;
            this.taxaPendente = restante*0.2;
            this.saldo -= this.saldo;
            System.out.println("Saque realizado com sucesso!");
            System.out.println("Você utilizou "+ restante +" do cheque especial");
            System.out.println("Uma taxa de "+ this.taxaPendente +" será cobrada na próxima fatura");
            return;
        }

        this.saldo -= saque;
        System.out.println("Saque realizado com sucesso!");
    }

    public double consultarChequeEspecial() {
        return cheque;
    }

    public void pagar(double pagamentoValor) {
        double restante;

        if(pagamentoValor < 0) {
            System.out.println("Erro! Valor de pagamento inválido, tente novamente");
            return;
        }

        if(this.saldo+this.cheque < pagamentoValor) {
            System.out.println("Valor muito alto, saldo insuficiente para pagamento");
            return;
        }

        if(this.saldo < pagamentoValor) {
            this.usandoCheque = true;
            restante = pagamentoValor - this.saldo;
            this.cheque -= restante;
            this.taxaPendente = restante * 0.2;
            this.saldo -= this.saldo;
            System.out.println("Pagamento realizado");
            System.out.println("Você utilizou "+ restante +" do cheque especial");
            System.out.println("Uma taxa de "+ this.taxaPendente +" será cobrada na próxima fatura");
            return;
        }

        this.saldo -= pagamentoValor;
    }

    public boolean isUsandoCheque() {
        return this.usandoCheque;
    }
}
