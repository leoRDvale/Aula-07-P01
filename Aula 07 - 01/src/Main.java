import armas.Arma;
import factory.FabricaAbstrata;
import factory.FabricaFuturista;
import factory.FabricaMedieval;
import personagens.Personagem;

public class Main {
    public static void main(String[] args) {

        // Medieval
        System.out.println("=== Tema Medieval ===");
        FabricaAbstrata fabricaMedieval = new FabricaMedieval();

        Personagem cavaleiro = fabricaMedieval.criarPersonagem();
        Arma espada = fabricaMedieval.criarArma();

        cavaleiro.exibirInfo();
        espada.exibirInfo();
        cavaleiro.atacar();
        espada.usar();
        espada.guardar();

        System.out.println();

        // Futurista
        System.out.println("=== Tema Futurista ===");
        FabricaAbstrata fabricaFuturista = new FabricaFuturista();

        Personagem androide = fabricaFuturista.criarPersonagem();
        Arma laser = fabricaFuturista.criarArma();

        androide.exibirInfo();
        laser.exibirInfo();
        androide.atacar();
        laser.usar();
        laser.guardar();
    }
}