package banco.model;

public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimentoMensal;

    public ContaPoupanca(String numeroConta, Cliente titular, double saldoInicial, double taxaRendimentoMensal) {
        super(numeroConta, titular, saldoInicial);
        this.taxaRendimentoMensal = Math.max(0, taxaRendimentoMensal);
    }

    public double calcularRendimento() {
        return getSaldo() * (taxaRendimentoMensal / 100);
    }

    public String aplicarRendimento() {
        double rendimento = calcularRendimento();
        saldo += rendimento;
        String mensagem = String.format("Rendimento aplicado: R$ %.2f", rendimento);
        registrarTransacao(mensagem);
        return mensagem;
    }


    public String gerarExtrato() {
        return "===== EXTRATO CONTA POUPANCA =====\n"
                + "Numero: " + getNumeroConta() + "\n"
                + getTitular() + "\n"
                + String.format("Saldo: R$ %.2f\nTaxa rendimento mensal: %.2f%%\n", getSaldo(), taxaRendimentoMensal)
                + "Historico:\n" + exibirHistorico();
    }

    public double getTaxaRendimentoMensal() {
        return taxaRendimentoMensal;
    }

    public void setTaxaRendimentoMensal(double taxaRendimentoMensal) {
        this.taxaRendimentoMensal = Math.max(0, taxaRendimentoMensal);
    }
}
