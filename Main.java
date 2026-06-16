import java.util.Scanner;
import Conta.Conta;
import Cliente.Cliente;


class Main {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("Hugo Silva", 19, 454365123, 150);

        Cliente c2 = new Cliente("Ana", 19, 1234567890, 200);

        Conta conta = new Conta();

        conta.mostrarDados(c1);

        conta.depositar(10, c1);

        conta.mostrarDados(c1);


        conta.mostrarDados(c1);

        conta.transferir(100, c1, c2);
        conta.mostrarDados(c1);
        conta.mostrarDados(c2);

    }
}
