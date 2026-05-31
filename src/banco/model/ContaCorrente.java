package banco.model;

public class ContaCorrente extends ContaBancaria {
    private double limiteChequeEspecial;

    public ContaCorrente(String numeroConta, Cliente titular, double saldoInicial, double limiteChequeEspecial) {
        super(numeroConta, titular, saldoInicial);
        this.limiteChequeEspecial = Math.max(0, limiteChequeEspecial);
    }

    public boolean sacar(double valor) {
        if (valor <= 0) {
            registrarTransacao(String.format("Tentativa de saque invalida: R$ %.2f", valor));
            return false;
        }

        double limiteTotal = getSaldo() + limiteChequeEspecial;
        if (valor > limiteTotal) {
            registrarTransacao(String.format("Saque recusado por exceder saldo e cheque especial: R$ %.2f", valor));
            return false;
        }

        saldo -= valor;
        if (saldo < 0) {
            usarChequeEspecial();
        }
        registrarTransacao(String.format("Saque realizado: R$ %.2f", valor));
        return true;
    }

    public String usarChequeEspecial() {
        double valorUtilizado = Math.abs(Math.min(0, getSaldo()));
        String mensagem = String.format("Cheque especial utilizado: R$ %.2f", valorUtilizado);
        registrarTransacao(mensagem);
        return mensagem;
    }


    public String exibirSaldo() {
        return String.format("Conta Corrente: %s\nTitular: %s\nSaldo: R$ %.2f\nLimite cheque especial: R$ %.2f\nTotal disponivel: R$ %.2f",
                getNumeroConta(), getTitular().getNome(), getSaldo(), limiteChequeEspecial, getSaldo() + limiteChequeEspecial);
    }


    public String gerarExtrato() {
        return "===== EXTRATO CONTA CORRENTE =====\n"
                + "Numero: " + getNumeroConta() + "\n"
                + getTitular() + "\n"
                + String.format("Saldo: R$ %.2f\nLimite cheque especial: R$ %.2f\n", getSaldo(), limiteChequeEspecial)
                + "Historico:\n" + exibirHistorico();
    }

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    public void setLimiteChequeEspecial(double limiteChequeEspecial) {
        this.limiteChequeEspecial = Math.max(0, limiteChequeEspecial);
    }
}
