package Cliente;

public class Cliente {
    private String nome;
    private int idade;
    private long cpf;
    private double saldo;

    public Cliente(String nome, int idade, long cpf, double saldo){
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
        this.saldo = saldo;
    }

    public String getNome(){
        return nome;
    }

    public int getIdade(){
        return idade;
    }

    public double getCpf(){
        return cpf;
    }

    public double getSaldo(){
        return saldo;
    }

    public void alterarSaldo(double valor){
        saldo = valor;
    }


}
