import model.Estojo;
import model.EstojoArtistico;
import model.EstojoEscolar;
import model.Fabricante;

public class Main {
    public static void main(String[] args) {

        Fabricante faber = new Fabricante("fabercastell","212121");
        Fabricante leoleo = new Fabricante("leoleo","424242");
        Estojo estojo = new Estojo("cilindro","plastico",faber);
        Estojo estojoNew = new Estojo("quadrado", "ferro",leoleo);

        EstojoEscolar estojoAntigo = new EstojoEscolar("arredondado","plastico",faber,32);
        EstojoArtistico estojoRecente = new EstojoArtistico("cilindrico","plastico",leoleo,42);

        System.out.println("formato do newestojo: "+estojoNew.getFormato());
        System.out.println("capacidade do estojo: "+estojo.getCapacidade());
        System.out.println("nome do fabricante do estojo: "+estojo.getFabricante().getNome());
        System.out.println("agora eu tenho novos tipos de estojo==========================");
        System.out.println("meu estojo antigo é da marca: "+ estojoAntigo.getFabricante().getNome());
        System.out.println("meu estojo mais recente é da marca: "+ estojoRecente.getFabricante().getNome());
    }
}