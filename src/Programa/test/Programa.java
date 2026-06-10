package Programa.test;

import Programa.domain.Listas;
import Programa.domain.Servico;

import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
int opcao;
Listas listas = new Listas();
        do {

            System.out.println("JF Refrigeração");
            System.out.println("---------------");
            System.out.println("1 - Novo orçamento");
            System.out.println("2 - Serviços");
            System.out.println("3 - Clientes");
            System.out.println("0 - Sair");

            opcao = scanner.nextInt();
            if(opcao == 1){
                Servico s1 = new Servico();
                if(!listas.verificaCliente(scanner.nextLine())){
                    s1.cadastrarCliente();
                };
                s1.NovoServico();
                listas.adicionarServico(s1);
            }else if (opcao == 2){
                listas.listarServicos();
            }
            else if (opcao == 3){
                System.out.println("1 - Consultar cliente específico");
                System.out.println("2 - Listar clientes");
                System.out.println("3 - Retornar ao menu anterior");
                int opcaoMenuCliente = scanner.nextInt();
                if (opcaoMenuCliente == 1){
                    System.out.println("Informe o nome do cliente");
                    scanner.nextLine();
                    listas.buscarClientes(scanner.nextLine());
                }
                else if (opcaoMenuCliente == 2){listas.listarClientes();}
                else if (opcaoMenuCliente == 3){
                }
                else {
                    System.out.println("Opção inválida, tente novamente!");
                }
            }
        }while(opcao != 0);
        System.out.println("Encerrando o programa...");

    }
}
