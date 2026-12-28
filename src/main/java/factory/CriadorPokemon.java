package factory;

import models.Pokemon;
import models.pokemons.BulbaSal;
import models.pokemons.CharSal;
import models.pokemons.ChikoSal;
import models.pokemons.CyndaSal;
import models.pokemons.SquirtSal;
import models.pokemons.TotoSal;

public class CriadorPokemon {

    public static Pokemon criar(int escolha) {
        switch (escolha) {
            case 1:
                return new BulbaSal();
            case 2:
                return new CharSal();
            case 3:
                return new SquirtSal();
            case 4:
                return new ChikoSal();
            case 5:
                return new CyndaSal();
            case 6:
                return new TotoSal();
            default:
                return null;
        }
    }
}