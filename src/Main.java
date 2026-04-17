import model.Estojo;

public class Main {
    public static void main(String[] args) {
        Estojo estojo = new Estojo("cilindro","plastico");
        Estojo estojoNew = new Estojo("quadrado", "ferro");

        System.out.println(estojoNew.getFormato());
        System.out.println(estojo.getCapacidade());
    }
}