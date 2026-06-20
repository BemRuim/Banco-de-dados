import java.util.ArrayList;
import java.util.Scanner;
import Conta.Conta;
import Cliente.Cliente;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Cliente c1 = new Cliente("Hugo Silva", 19, 454365123, 150);

        Cliente c2 = new Cliente("Ana", 19, 1234567890, 200);

        Conta conta = new Conta();
        
       

        int opcao = -1;
        conta.adicionarCliente(c1);
        conta.adicionarCliente(c2);
    
       

        do{
            System.out.println("=========================");
            System.out.println("1 - Ver dados da conta");
            System.out.println("2 - Consultar saldo");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sacar");
            System.out.println("5 - Transferir");
            System.out.println("0 - Sair");          
            System.out.println("=========================");

            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();


            switch (opcao) {
                case 1:
                    conta.mostrarDados(c1);
                    break;
            
                case 2:
                    System.out.println(c1.getSaldo());

                    break;

                case 3:
                    System.out.print("Digite a quantia para depositar R$: ");
                    double deposito = scanner.nextDouble();
                    scanner.nextLine();

                    conta.depositar(deposito, c1);

                    break;

                case 4:

                    System.out.print("Digite quantidade para sacar R$: ");
                    double saque = scanner.nextDouble();
                    scanner.nextLine();
                    conta.sacar(saque, c1);
                    break;

                case 5:

                    System.out.println("Digite nome da conta:");
                    String nomeEscolhido = scanner.nextLine().toLowerCase();

                    if (conta.verificarCliente(nomeEscolhido)) {
                        System.out.print("Digite quantia para transferir R$: ");
                        double transferir = scanner.nextDouble();
                        conta.transferir(transferir, c1, c2);
                        System.out.println("Dinheiro atual do destionatario: " + c2.getSaldo());
                        System.out.println("Dinheiro atual do transferidor R$: "+ c1.getSaldo());
                    

                    }else{
                        System.out.println("Conta não encontrada");
                    }



                   
                    break;

                case 0:
                    System.out.println("Programa finalizado!");
                    break;

                default:

                    System.out.println("Opçâo invalida!");


                    break;
            }


        }while(opcao != 0);



    }
}
