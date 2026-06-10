package Programa.domain;

import java.util.Scanner;

public class Servico{
    private Cliente cliente;
    private int TipoServico;
    private int QuantidadeAparelhos;
    private double precoMateriais;
    private double preco;
    private double total;
    private int status = 1;

    public int getTipoServico() {
        return TipoServico;
    }

    public void setTipoServico(int tipoServico) {
        TipoServico = tipoServico;
    }

    public int getQuantidadeAparelhos() {
        return QuantidadeAparelhos;
    }

    public void setQuantidadeAparelhos(int quantidadeAparelhos) {
        QuantidadeAparelhos = quantidadeAparelhos;
    }

    public double getPrecoMateriais() {
        return precoMateriais;
    }

    public void setPrecoMateriais(double precoMateriais) {
        this.precoMateriais = precoMateriais;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return cliente + "\nTipoServico: " + TipoServico +
                "\nQuantidade de aparelhos: " + QuantidadeAparelhos +
                "\ntotal: R$ " + total +
                "\nstatus: " + status;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void cadastrarCliente(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o nome do cliente:");
        cliente.setName(scanner.nextLine());
        System.out.println("Informe o número de telefone:");
        cliente.setTel(scanner.nextLine());
        System.out.println("Informe o endereço:");
        cliente.setEndereco(scanner.nextLine());
    }

    public void NovoServico(){
        Scanner scanner = new Scanner(System.in);
//        System.out.println("Informe o nome do cliente:");
//        String name = scanner.nextLine();
//        if (name.equalsIgnoreCase(cliente.getName()))
//        System.out.println("Informe o número de telefone:");
//        this.cliente.setTel(scanner.nextLine());
//        System.out.println("Informe o endereço:");
//        this.cliente.setEndereco(scanner.nextLine());
        System.out.println("Informe o tipo de serviço:");
        System.out.println("--------------------------");
        System.out.println("1 - Instalação");
        System.out.println("2 - Manutenção");
        setTipoServico(scanner.nextInt());
        System.out.println("Informe quantos aparelhos:");
        setQuantidadeAparelhos(scanner.nextInt());
        System.out.println("Informe o preço total:");
        setTotal(scanner.nextDouble());
        System.out.println("Serviço agendado com sucesso!");
        System.out.println("\nRetornando ao menu...");
        System.out.println("------------------------");
    }
}