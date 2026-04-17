package model;

public class EstojoEscolar extends Estojo {
    private int quantidadeLapis;

    public EstojoEscolar(String formato, String material, Fabricante fabricante, int quantidadeLapis) {
        super(formato, material, fabricante);
        this.setQuantidadeLapis(quantidadeLapis);
    }

    public int getQuantidadeLapis() {
        return quantidadeLapis;
    }

    private void setQuantidadeLapis(int quantidadeLapis) {
        this.quantidadeLapis = quantidadeLapis;
    }
}
