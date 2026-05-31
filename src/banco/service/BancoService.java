package banco.service;

import banco.model.Cliente;
import banco.model.ContaBancaria;
import banco.model.ContaCorrente;
import banco.model.ContaPoupanca;

import java.util.ArrayList;
import java.util.List;

public class BancoService {
    private List<ContaCorrente> contasCorrentes;
    private List<ContaPoupanca> contasPoupanca;

    public BancoService() {
        this.contasCorrentes = new ArrayList<>();
        this.contasPoupanca = new ArrayList<>();
    }

    public ContaCorrente cadastrarContaCorrente(String numeroConta, Cliente titular, double saldoInicial, double limiteChequeEspecial) {
        ContaCorrente conta = new ContaCorrente(numeroConta, titular, saldoInicial, limiteChequeEspecial);
        contasCorrentes.add(conta);
        return conta;
    }

    public ContaPoupanca cadastrarContaPoupanca(String numeroConta, Cliente titular, double saldoInicial, double taxaRendimentoMensal) {
        ContaPoupanca conta = new ContaPoupanca(numeroConta, titular, saldoInicial, taxaRendimentoMensal);
        contasPoupanca.add(conta);
        return conta;
    }

    public ContaBancaria buscarConta(String numeroConta) {
        for (ContaCorrente conta : contasCorrentes) {
            if (conta.getNumeroConta().equals(numeroConta)) {
                return conta;
            }
        }

        for (ContaPoupanca conta : contasPoupanca) {
            if (conta.getNumeroConta().equals(numeroConta)) {
                return conta;
            }
        }

        return null;
    }

    public String listarTodasAsContas() {
        if (contasCorrentes.isEmpty() && contasPoupanca.isEmpty()) {
            return "Nenhuma conta cadastrada.";
        }

        StringBuilder relatorio = new StringBuilder();
        relatorio.append("===== CONTAS CADASTRADAS =====\n\n");

        for (ContaCorrente conta : contasCorrentes) {
            relatorio.append("Conta Corrente\n")
                    .append("Numero: ").append(conta.getNumeroConta()).append("\n")
                    .append("Titular: ").append(conta.getTitular().getNome()).append("\n")
                    .append(String.format("Saldo: R$ %.2f\n\n", conta.getSaldo()));
        }

        for (ContaPoupanca conta : contasPoupanca) {
            relatorio.append("Conta Poupanca\n")
                    .append("Numero: ").append(conta.getNumeroConta()).append("\n")
                    .append("Titular: ").append(conta.getTitular().getNome()).append("\n")
                    .append(String.format("Saldo: R$ %.2f\n\n", conta.getSaldo()));
        }

        return relatorio.toString();
    }

    public double calcularPatrimonioTotal() {
        double total = 0;

        for (ContaCorrente conta : contasCorrentes) {
            total += conta.getSaldo();
        }

        for (ContaPoupanca conta : contasPoupanca) {
            total += conta.getSaldo();
        }

        return total;
    }

    public String exibirRelatorioGeral() {
        return "===== RELATORIO GERAL =====\n"
                + "Contas correntes: " + contasCorrentes.size() + "\n"
                + "Contas poupanca: " + contasPoupanca.size() + "\n"
                + "Total de contas: " + (contasCorrentes.size() + contasPoupanca.size()) + "\n"
                + String.format("Patrimonio total: R$ %.2f", calcularPatrimonioTotal());
    }

    public List<ContaCorrente> getContasCorrentes() {
        return contasCorrentes;
    }

    public List<ContaPoupanca> getContasPoupanca() {
        return contasPoupanca;
    }
}
