# SistemaBanco
# Sistema de Gerenciamento de Contas Bancárias em Java

##  Descrição do Projeto

Este projeto consiste no desenvolvimento de um sistema bancário em Java, baseado nos conceitos de Programação Orientada a Objetos (POO).

O sistema permite o gerenciamento de contas bancárias do tipo corrente e poupança, incluindo operações como depósito, saque, consulta de saldo, histórico de transações e geração de relatórios.



##  Tecnologias Utilizadas

* Java 21
* IDE: IntelliJ IDEA (ou VS Code)
* Biblioteca padrão Java (Swing - JOptionPane)



##  Como Compilar e Executar

###  Pelo IntelliJ IDEA

1. Abra o projeto no IntelliJ
2. Aguarde o carregamento das dependências
3. Execute a classe:

   
 SistemaBanco.java
 

###  Pelo VS Code

1. Instale a extensão **Java Extension Pack**
2. Abra a pasta do projeto
3. Clique com o botão direito no arquivo:

   
   SistemaBanco.java
 
4. Clique em **Run Java**

###  Pelo Terminal (opcional)

Dentro da pasta `src`:

javac banco/app/SistemaBanco.java
java banco.app.SistemaBanco



##  Estrutura de Pacotes e Classes

###  banco.model

Responsável pelas entidades do sistema:

* **Cliente** → Armazena os dados do cliente
* **ContaBancaria (abstrata)** → Classe base das contas
* **ContaCorrente** → Conta com cheque especial
* **ContaPoupanca** → Conta com rendimento



###  banco.interfaces

 Operavel → Interface com operações básicas:

  * depositar
  * sacar
  * exibirSaldo


### banco.service

* **BancoService** → Responsável pela lógica do sistema:

  * Cadastro de contas
  * Busca de contas
  * Relatórios
  * Controle geral do sistema



###  banco.app

* **SistemaBanco** → Classe principal (main)

  * Exibe menu
  * Controla fluxo do sistema
  * Interação com usuário via JOptionPane



##  Diagrama Textual de Classes

Cliente

ContaBancaria (abstrata)
│
├── ContaCorrente
└── ContaPoupanca

Operavel (interface)
│
└── Implementada por ContaBancaria

BancoService → usa ContaBancaria

SistemaBanco → usa BancoService




## ⚙️ Funcionalidades do Sistema

* Cadastro de Conta Corrente
* Cadastro de Conta Poupança
* Depósito
* Saque
* Consulta de saldo
* Exibição de extrato
* Histórico de transações
* Listagem de contas
* Relatório geral


##  Regras de Funcionamento

* Sistema executado em loop (`do-while`)
* Entrada e saída via `JOptionPane`
* Validação de conta existente
* Tratamento de erros com mensagens ao usuário



##  Funcionalidades Extras

* Histórico de transações com data e hora
* Relatório com:

  * Total de contas
  * Patrimônio total
  * Maior e menor saldo


##  Informações do Aluno

* **Nome:** Guilherme Santos
* **Curso/Turma:** (Informatica /Turma1 Segundo periodo)
