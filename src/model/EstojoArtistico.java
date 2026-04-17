package model;

public class EstojoArtistico extends Estojo {

    private int quantidadeTintas;

    public EstojoArtistico(String formato, String material, Fabricante fabricante, int quantidadeTintas) {
        super(formato, material, fabricante);
        this.setQuantidadeTintas(quantidadeTintas);
    }

    public int getQuantidadeTintas() {
        return quantidadeTintas;
    }

    private void setQuantidadeTintas(int quantidadeTintas) {
        this.quantidadeTintas = quantidadeTintas;
    }
}
