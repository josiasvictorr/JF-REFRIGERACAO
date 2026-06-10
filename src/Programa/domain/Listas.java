package Programa.domain;

import java.util.ArrayList;
import java.util.List;

public class Listas {
    private List<Servico> servicos = new ArrayList<>();
    private List<Cliente> clientes = new ArrayList<>();

    public void adicionarServico(Servico servico) {
        servicos.add(servico);
        if (!verificaCliente(servico.getCliente().getName())) {
            clientes.add(servico.getCliente());
        }
    }

    public void listarServicos() {

        for (Servico servico : servicos) {
            System.out.println(servico);
            System.out.println("----------------------");
        }

    }

    public void listarClientes() {

        for (Cliente cliente : clientes) {
            System.out.println(cliente);
            System.out.println("----------------------");
        }

    }

    public void buscarClientes(String name){

        boolean encontrado = false;

        for (Servico servico : servicos){
            if (servico.getCliente().getName().equalsIgnoreCase(name)){
                System.out.println(servico);
encontrado = true;
            }
        }
        if (encontrado == false){
            System.out.println("Cliente não encontrado.");
        }
    }    public boolean verificaCliente(String name){

        for (Cliente cliente : clientes){
            if (cliente.getName().equalsIgnoreCase(name)){
                return true;
            }
        }return false;
    }
}

