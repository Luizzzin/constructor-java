import model.Estojo;
import model.Fabricante;

public class Main {
    public static void main(String[] args) {
        Estojo estojo = new Estojo("cilindro","plastico",new Fabricante("fabercastell","1321313"));
        Estojo estojoNew = new Estojo("quadrado", "ferro",new Fabricante("panini","3455567"));

        System.out.println(estojoNew.getFormato());
        System.out.println(estojo.getCapacidade());
        System.out.println(estojo.getFabricante().getNome());
    }
}