package factory;

import armas.Arma;
import armas.Espada;
import personagens.Cavaleiro;
import personagens.Personagem;

public class FabricaMedieval implements FabricaAbstrata {

    public Personagem criarPersonagem() {
        Arma arma = criarArma();
        return new Cavaleiro(arma);
    }

    public Arma criarArma() {
        return new Espada();
    }
}