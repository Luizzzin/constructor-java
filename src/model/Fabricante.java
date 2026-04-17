package model;

public class Fabricante {

private String nome;
private String telefone;

    public Fabricante(String nome, String telefone) {
        this.setNome(nome);
        this.setTelefone(telefone);
    }

    public String getNome() {
        return nome;
    }

    private void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    private void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
