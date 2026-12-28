package battle;

import models.Pokemon;

/** Aplica queimadura, veneno e paralisia durante a batalha. */
public class EfeitosStatus {
    private static final double CHANCE_STATUS = 0.10;

    private static final double DANO_QUEIMADURA = 0.05;

    private static final int DANO_VENENO_POR_TURNO = 2;

    private static final double CHANCE_PERDER_ATAQUE = 0.40;

    private static final int DURACAO_PARALISIA = 4;

    /**
     * Tenta causar um status com base no tipo do atacante.
     *
     * @param atacante Pokesal que acertou o golpe
     * @param defensor Pokesal que recebeu o golpe
     */
    public static void tentarAplicar(Pokemon atacante, Pokemon defensor) {
        if (!defensor.vivo() || !defensor.status.equals("NORMAL")) {
            return;
        }
        if (Math.random() >= CHANCE_STATUS) {
            return;
        }

        if (atacante.tipo.equals("Fogo")) {
            defensor.status = "QUEIMADO";
        } else if (atacante.tipo.equals("Planta")) {
            defensor.status = "ENVENENADO";
        } else if (atacante.tipo.equals("Agua")) {
            defensor.status = "PARALISADO";
        }

        if (!defensor.status.equals("NORMAL")) {
            defensor.turnosStatus = 0;
            System.out.println(defensor.nomeNaBatalha() + " ficou " + defensor.status + "!");
        }
    }

    /**
     * Verifica se a paralisia impede um ataque.
     *
     * @param pokemon Pokesal atacante
     * @return true se perdeu o ataque
     */
    public static boolean perdeuAtaque(Pokemon pokemon) {
        return pokemon.status.equals("PARALISADO") && Math.random() < CHANCE_PERDER_ATAQUE;
    }

    /**
     * Aplica o efeito depois que o Pokesal tentou agir.
     *
     * @param pokemon Pokesal cujo turno terminou
     */
    public static void fimDoTurno(Pokemon pokemon) {
        if (!pokemon.vivo()) {
            return;
        }

        if (pokemon.status.equals("QUEIMADO")) {
            final int dano = Math.max(1, (int) Math.round(pokemon.hpMax * DANO_QUEIMADURA));
            pokemon.receberDano(dano);
            System.out.println(pokemon.nomeNaBatalha() + " sofreu " + dano + " de queimadura.");
        } else if (pokemon.status.equals("ENVENENADO")) {
            pokemon.turnosStatus++;
            final int dano = pokemon.turnosStatus * DANO_VENENO_POR_TURNO;
            pokemon.receberDano(dano);
            System.out.println(pokemon.nomeNaBatalha() + " sofreu " + dano + " de veneno.");
        } else if (pokemon.status.equals("PARALISADO")) {
            pokemon.turnosStatus++;

            if (pokemon.turnosStatus >= DURACAO_PARALISIA) {
                pokemon.limparStatus();
                System.out.println(pokemon.nomeNaBatalha() + " nao esta mais paralisado.");
            }
        }
    }
}