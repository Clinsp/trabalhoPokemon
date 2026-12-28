package battle;

import models.Pokemon;

/** Executa um ataque e aplica esquiva e dano critico. */
public class Batalha {
    private static final int CHANCE_ESQUIVA = 5;

    private static final int BASE_PERCENTUAL = 100;

    /**
     * Executa um ataque entre dois Pokesals.
     *
     * @param atacante Pokesal que ataca
     * @param defensor Pokesal que recebe o ataque
     * @param terreno numero do terreno sorteado
     */
    public static void atacar(Pokemon atacante, Pokemon defensor, int terreno) {
        System.out.println("\nTurno de " + atacante.nomeNaBatalha() + "...");

        if (EfeitosStatus.perdeuAtaque(atacante)) {
            System.out.println(atacante.nomeNaBatalha() + " perdeu o ataque por paralisia!");
            EfeitosStatus.fimDoTurno(atacante);
            return;
        }

        final boolean desviou = Math.random() * BASE_PERCENTUAL < CHANCE_ESQUIVA;
        if (desviou) {
            System.out.println("Esquiva Perfeita! " + defensor.nomeNaBatalha() + " desviou.");
            EfeitosStatus.fimDoTurno(atacante);
            return;
        }

        int danoFinal = RegrasBatalha.calcularDano(atacante, defensor, terreno);
        final boolean critico = Math.random() * BASE_PERCENTUAL < atacante.chanceDC;

        if (critico) {
            System.out.println("ACERTO CRITICO!");
            danoFinal = (int) Math.round(danoFinal * (BASE_PERCENTUAL + atacante.dC)
                    / (double) BASE_PERCENTUAL);
        }

        defensor.receberDano(danoFinal);
        System.out.println(atacante.nomeNaBatalha() + " causou " + danoFinal + " de dano!");
        EfeitosStatus.tentarAplicar(atacante, defensor);
        EfeitosStatus.fimDoTurno(atacante);
    }
}