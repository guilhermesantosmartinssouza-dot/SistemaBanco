package banco.app;

import banco.model.Cliente;
import banco.model.ContaBancaria;
import banco.model.ContaCorrente;
import banco.model.ContaPoupanca;
import banco.service.BancoService;

import javax.swing.JOptionPane;

public class SistemaBanco {
    private static final BancoService bancoService = new BancoService();

    public static void main(String[] args) {
        int opcao;

        do {
            opcao = lerInteiro(menu());
            executarOpcao(opcao);
        } while (opcao != 0);
    }

    private static String menu() {
        return "===== SISTEMA BANCARIO =====\n"
                + "1 - Cadastrar Conta Corrente\n"
                + "2 - Cadastrar Conta Poupanca\n"
                + "3 - Depositar\n"
                + "4 - Sacar\n"
                + "5 - Consultar Saldo\n"
                + "6 - Exibir Extrato\n"
                + "7 - Historico de Transacoes\n"
                + "8 - Listar Contas\n"
                + "9 - Relatorio Geral\n"
                + "0 - Sair";
    }

    private static void executarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                cadastrarContaCorrente();
                break;
            case 2:
                cadastrarContaPoupanca();
                break;
            case 3:
                depositar();
                break;
            case 4:
                sacar();
                break;
            case 5:
                consultarSaldo();
                break;
            case 6:
                exibirExtrato();
                break;
            case 7:
                exibirHistorico();
                break;
            case 8:
                mostrarMensagem(bancoService.listarTodasAsContas());
                break;
            case 9:
                mostrarMensagem(bancoService.exibirRelatorioGeral());
                break;
            case 0:
                mostrarMensagem("Sistema encerrado.");
                break;
            default:
                mostrarErro("Opcao invalida.");
        }
    }

    private static void cadastrarContaCorrente() {
        Cliente cliente = lerCliente();
        String numeroConta = lerTexto("Numero da conta:");

        if (bancoService.buscarConta(numeroConta) != null) {
            mostrarErro("Ja existe uma conta com esse numero.");
            return;
        }

        double saldoInicial = lerDouble("Saldo inicial:");
        double limiteChequeEspecial = lerDouble("Limite do cheque especial:");

        ContaCorrente conta = bancoService.cadastrarContaCorrente(numeroConta, cliente, saldoInicial, limiteChequeEspecial);
        mostrarMensagem("Conta corrente cadastrada com sucesso.\n\n" + conta.exibirSaldo());
    }

    private static void cadastrarContaPoupanca() {
        Cliente cliente = lerCliente();
        String numeroConta = lerTexto("Numero da conta:");

        if (bancoService.buscarConta(numeroConta) != null) {
            mostrarErro("Ja existe uma conta com esse numero.");
            return;
        }

        double saldoInicial = lerDouble("Saldo inicial:");
        double taxaRendimentoMensal = lerDouble("Taxa de rendimento mensal (%):");

        ContaPoupanca conta = bancoService.cadastrarContaPoupanca(numeroConta, cliente, saldoInicial, taxaRendimentoMensal);
        mostrarMensagem("Conta poupanca cadastrada com sucesso.\n\n" + conta.exibirSaldo());
    }

    private static Cliente lerCliente() {
        String nome = lerTexto("Nome do cliente:");
        String cpf = lerTexto("CPF do cliente:");
        String telefone = lerTexto("Telefone do cliente:");
        return new Cliente(nome, cpf, telefone);
    }

    private static void depositar() {
        ContaBancaria conta = solicitarConta();
        if (conta == null) {
            return;
        }

        double valor = lerDouble("Valor do deposito:");
        if (valor <= 0) {
            mostrarErro("O valor deve ser maior que zero.");
            return;
        }

        conta.depositar(valor);
        mostrarMensagem("Deposito realizado com sucesso.\n\n" + conta.exibirSaldo());
    }

    private static void sacar() {
        ContaBancaria conta = solicitarConta();
        if (conta == null) {
            return;
        }

        double valor = lerDouble("Valor do saque:");
        boolean saqueRealizado = conta.sacar(valor);

        if (!saqueRealizado) {
            mostrarErro("Saque nao realizado. Verifique saldo, limite ou valor informado.");
            return;
        }

        if (conta instanceof ContaCorrente && conta.getSaldo() < 0) {
            ContaCorrente corrente = (ContaCorrente) conta;
            mostrarMensagem("Saque realizado com uso do cheque especial.\n\n" + corrente.exibirSaldo());
            return;
        }

        mostrarMensagem("Saque realizado com sucesso.\n\n" + conta.exibirSaldo());
    }

    private static void consultarSaldo() {
        ContaBancaria conta = solicitarConta();
        if (conta != null) {
            mostrarMensagem(conta.exibirSaldo());
        }
    }

    private static void exibirExtrato() {
        ContaBancaria conta = solicitarConta();
        if (conta != null) {
            mostrarMensagem(conta.gerarExtrato());
        }
    }

    private static void exibirHistorico() {
        ContaBancaria conta = solicitarConta();
        if (conta == null) {
            return;
        }

        String complemento = "";
        if (conta instanceof ContaPoupanca) {
            ContaPoupanca poupanca = (ContaPoupanca) conta;
            int resposta = JOptionPane.showConfirmDialog(null,
                    "Deseja aplicar rendimento antes de exibir o historico?",
                    "Conta Poupanca",
                    JOptionPane.YES_NO_OPTION);

            if (resposta == JOptionPane.YES_OPTION) {
                complemento = poupanca.aplicarRendimento() + "\n\n";
            }
        }

        mostrarMensagem(complemento + conta.exibirHistorico());
    }

    private static ContaBancaria solicitarConta() {
        String numeroConta = lerTexto("Numero da conta:");
        ContaBancaria conta = bancoService.buscarConta(numeroConta);

        if (conta == null) {
            mostrarErro("Conta nao encontrada.");
        }

        return conta;
    }

    private static String lerTexto(String mensagem) {
        String valor;

        do {
            valor = JOptionPane.showInputDialog(null, mensagem);
            if (valor == null) {
                return "";
            }

            valor = valor.trim();
            if (valor.isEmpty()) {
                mostrarErro("Campo obrigatorio.");
            }
        } while (valor.isEmpty());

        return valor;
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(null, mensagem);
            if (entrada == null) {
                return 0;
            }

            try {
                return Integer.parseInt(entrada.trim());
            } catch (NumberFormatException erro) {
                mostrarErro("Informe um numero inteiro valido.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(null, mensagem);
            if (entrada == null) {
                return 0;
            }

            try {
                return Double.parseDouble(entrada.trim().replace(",", "."));
            } catch (NumberFormatException erro) {
                mostrarErro("Informe um valor numerico valido.");
            }
        }
    }

    private static void mostrarMensagem(String mensagem) {
        JOptionPane.showMessageDialog(null, mensagem);
    }

    private static void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(null, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }
}
