package model;

public class Estojo {
    private String formato;
    private String material;
    private double capacidade;
    private Fabricante fabricante;

    public Estojo(String formato, String material, Fabricante fabricante) {
        this.setFormato(formato);
        this.setMaterial(material);
        this.setCapacidade(100.00);
        this.setFabricante(fabricante);
    }

    public String getFormato() {
        return formato;
    }

    private void setFormato(String formato) {
        this.formato = formato;
    }

    public String getMaterial() {
        return material;
    }

    private void setMaterial(String material) {
        this.material = material;
    }

    public double getCapacidade() {
        return capacidade;
    }

    private void setCapacidade(double capacidade) {
        this.capacidade = capacidade;
    }

    public Fabricante getFabricante() {
        return fabricante;
    }

    private void setFabricante(Fabricante fabricante) {
        this.fabricante = fabricante;
    }
}
