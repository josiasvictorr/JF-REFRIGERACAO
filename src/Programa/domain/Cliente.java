package Programa.domain;

public class Cliente {
    private String name;
    private String tel;
    private String endereco;

    public Cliente() {
    }

    public Cliente(String name, String tel) {
        this.name = name;
        this.tel = tel;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    @Override
    public String toString() {
        return "Nome do cliente: " + name + "\nCelular: " + tel + "\nEndereço: " + endereco;
    }
}