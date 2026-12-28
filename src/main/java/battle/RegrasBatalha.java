package battle;

import models.Pokemon;

/** Calcula a vantagem elemental e os efeitos dos terrenos. */
public class RegrasBatalha {
    private static final int DANO_MINIMO = 1;

    private static final double BONUS_ELEMENTAL = 2.0;

    private static final double PENALIDADE_ELEMENTAL = 0.5;

    private static final double BONUS_FOGO = 1.15;

    private static final double BONUS_AGUA = 1.10;

    private static final double CURA_PLANTA = 0.05;


    /**
     * Calcula o dano antes de verificar o ataque critico.
     *
     * @param atacante Pokesal que ataca
     * @param defensor Pokesal que recebe o ataque
     * @param terreno numero do terreno sorteado
     * @return dano depois das vantagens e do terreno
     */
    public static int calcularDano(Pokemon atacante, Pokemon defensor, int terreno) {
        double dano = Math.max(DANO_MINIMO, atacante.ataqueEfetivo() - defensor.def);

        if (atacante.tipo.equals("Fogo") && defensor.tipo.equals("Planta")) {
            dano *= BONUS_ELEMENTAL;
        } else if (atacante.tipo.equals("Agua") && defensor.tipo.equals("Fogo")) {
            dano *= BONUS_ELEMENTAL;
        } else if (atacante.tipo.equals("Planta") && defensor.tipo.equals("Agua")) {
            dano *= BONUS_ELEMENTAL;
        } else if (!atacante.tipo.equals(defensor.tipo)) {
            dano *= PENALIDADE_ELEMENTAL;
        }

        if (terreno == 1 && atacante.tipo.equals("Fogo")) {
            dano *= BONUS_FOGO;
        } else if (terreno == 2 && atacante.tipo.equals("Agua")) {
            dano *= BONUS_AGUA;
        }

        return Math.max(DANO_MINIMO, (int) Math.round(dano));
    }

    /**
     * Cura os Pokesals de Planta no Canteiro Central depois da rodada.
     *
     * @param meuPokemon Pokesal do jogador
     * @param oponente Pokesal do adversario
     * @param terreno numero do terreno sorteado
     */
    public static void curarNoFimDaRodada(Pokemon meuPokemon, Pokemon oponente, int terreno) {
        if (terreno == 3) {
            if (meuPokemon.vivo() && meuPokemon.tipo.equals("Planta")) {
                final int cura = Math.max(1, (int) Math.round(meuPokemon.hpMax * CURA_PLANTA));
                meuPokemon.hpAtual = Math.min(meuPokemon.hpMax, meuPokemon.hpAtual + cura);
            }

            if (oponente.vivo() && oponente.tipo.equals("Planta")) {
                final int cura = Math.max(1, (int) Math.round(oponente.hpMax * CURA_PLANTA));
                oponente.hpAtual = Math.min(oponente.hpMax, oponente.hpAtual + cura);
            }
        }
    }
}