package factory;

import armas.Arma;
import armas.Laser;
import personagens.Androide;
import personagens.Personagem;

public class FabricaFuturista implements FabricaAbstrata {

    public Personagem criarPersonagem() {
        Arma arma = criarArma();
        return new Androide(arma);
    }

    public Arma criarArma() {
        return new Laser();
    }
}