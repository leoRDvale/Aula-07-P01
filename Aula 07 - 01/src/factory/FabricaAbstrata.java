package factory;

import armas.Arma;
import personagens.Personagem;

public interface FabricaAbstrata {
    Personagem criarPersonagem();
    Arma criarArma();
}