public class Conta {
    public String nome;
    public String tipoDeConta;
    public double saldo;

    public Conta(String nome, String tipoDeConta, double saldo) {
        this.nome = nome;
        this.tipoDeConta = tipoDeConta;
        this.saldo = saldo;
    }

    public void Consultar() {
        System.out.println("Saldo atual: R$ " + this.saldo);
    }

    public String Depositar(double valor) {
        if (valor <= 0) {
            return "Valor inválido para depósito.";
        }

        this.saldo += valor;
        return "O depósito de R$ " + valor + " foi realizado com sucesso. Novo saldo: R$ " + this.saldo;
    }

    public String Sacar(double valorDoSaque) {
        if (valorDoSaque <= 0) {
            return "Valor inválido para o saque.";
        }

        if (valorDoSaque > this.saldo) {
            return "Saldo insuficiente para o saque de R$ " + valorDoSaque;
        }

        this.saldo -= valorDoSaque;
        return "O saque de R$ " + valorDoSaque + " foi realizado com sucesso. Novo saldo: R$ " + this.saldo;
    }
}
