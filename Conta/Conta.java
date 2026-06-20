package Conta;
import java.util.ArrayList;
import Cliente.Cliente;

public class Conta {
    private ArrayList<Cliente> listaClientes = new ArrayList<>();

    public void mostrarDados(Cliente cliente){
        System.out.println("Nome: "+ cliente.getNome());
        System.out.println("CPF: "+ cliente.getCpf());
        System.out.println("Idade: "+ cliente.getIdade());
        System.out.println("Saldo: "+ cliente.getSaldo());
    }


    public void adicionarCliente(Cliente cliente){
        listaClientes.add(cliente);
    }
  
   

    public boolean verificarCliente(String clienteEscolhido){
        for(int i = 0; i < listaClientes.size(); i++){
            if (clienteEscolhido.equalsIgnoreCase(listaClientes.get(i).getNome())) {
                return true;
            }
        }
        return false;
    }



    public void sacar(double valor, Cliente cliente){
        if (cliente.getSaldo() >= valor) {
            cliente.alterarSaldo(cliente.getSaldo() - valor);
            System.out.println("Saque concluido");
        }else{
            System.out.println("Saldo insuficiente");
        }


    }


    public void depositar(double valor, Cliente cliente){
        if (valor > 0) {
            cliente.alterarSaldo(cliente.getSaldo() + valor);
            System.out.println("Deposito concluido! ");
        }else{
            System.out.println("valor insuficiente");
        }
       
    }


    public void transferir(double valor, Cliente transferidor, Cliente destinatario ){
        if (transferidor.getSaldo() >= valor && valor > 0) {
            transferidor.alterarSaldo(transferidor.getSaldo() - valor);
            destinatario.alterarSaldo(destinatario.getSaldo() + valor);
            System.out.println("Transferência concluida!");
        }else{
            System.out.println("Saldo insuficiente");
        }

    }


}
