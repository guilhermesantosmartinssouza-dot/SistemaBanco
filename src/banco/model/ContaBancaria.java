package banco.model;

import banco.interfaces.Operavel;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class ContaBancaria implements Operavel {
    private static final DateTimeFormatter FORMATADOR_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private String numeroConta;
    private Cliente titular;
    protected double saldo;
    private List<String> historico;

    public ContaBancaria(String numeroConta, Cliente titular, double saldoInicial) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = Math.max(0, saldoInicial);
        this.historico = new ArrayList<>();
        registrarTransacao(String.format("Conta criada com saldo inicial de R$ %.2f", this.saldo));
    }


    public void depositar(double valor) {
        if (valor <= 0) {
            registrarTransacao(String.format("Tentativa de deposito invalida: R$ %.2f", valor));
            return;
        }

        saldo += valor;
        registrarTransacao(String.format("Deposito realizado: R$ %.2f", valor));
    }


    public boolean sacar(double valor) {
        if (valor <= 0) {
            registrarTransacao(String.format("Tentativa de saque invalida: R$ %.2f", valor));
            return false;
        }

        if (valor > saldo) {
            registrarTransacao(String.format("Saque recusado por saldo insuficiente: R$ %.2f", valor));
            return false;
        }

        saldo -= valor;
        registrarTransacao(String.format("Saque realizado: R$ %.2f", valor));
        return true;
    }


    public String exibirSaldo() {
        return String.format("Conta: %s\nTitular: %s\nSaldo disponivel: R$ %.2f",
                numeroConta, titular.getNome(), saldo);
    }

    protected void registrarTransacao(String descricao) {
        historico.add(LocalDateTime.now().format(FORMATADOR_DATA) + " - " + descricao);
    }

    public String exibirHistorico() {
        if (historico.isEmpty()) {
            return "Nenhuma transacao registrada.";
        }

        return String.join("\n", historico);
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }

    public Cliente getTitular() {
        return titular;
    }

    public void setTitular(Cliente titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = Math.max(0, saldo);
    }

    public List<String> getHistorico() {
        return Collections.unmodifiableList(historico);
    }

    public void setHistorico(List<String> historico) {
        this.historico = new ArrayList<>(historico);
    }

    public abstract String gerarExtrato();
}
