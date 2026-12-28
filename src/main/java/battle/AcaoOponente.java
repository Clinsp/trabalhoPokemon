package battle;

import models.Item;
import models.Pokemon;

/** Escolhe entre atacar e usar um item para o adversario. */
public class AcaoOponente {
    private static final int LIMITE_ITENS = 2;

    private static final int BONUS_SPD = 10;

    /**
     * Faz o adversario agir e devolve a nova quantidade de itens usados.
     *
     * @param oponente Pokesal adversario
     * @param meuPokemon Pokesal do jogador
     * @param itensUsados itens usados pelo adversario
     * @param spdInicialOponente velocidade inicial do adversario
     * @param superPocaoHp item que cura 50 HP
     * @param pocaoSpd item que aumenta a velocidade
     * @param curaQueimadura item que remove queimadura
     * @param antidoto item que remove veneno
     * @param curaParalisia item que remove paralisia
     * @param terreno numero do terreno sorteado
     * @return total de itens usados pelo adversario
     */
    public static int agir(Pokemon oponente, Pokemon meuPokemon, int itensUsados,
                           int spdInicialOponente, Item superPocaoHp, Item pocaoSpd,
                           Item curaQueimadura, Item antidoto, Item curaParalisia, int terreno) {
        if (itensUsados < LIMITE_ITENS) {
            if (oponente.status.equals("QUEIMADO")) {
                return usarItem(curaQueimadura, oponente, itensUsados);
            } else if (oponente.status.equals("ENVENENADO")) {
                return usarItem(antidoto, oponente, itensUsados);
            } else if (oponente.status.equals("PARALISADO")) {
                return usarItem(curaParalisia, oponente, itensUsados);
            } else if (oponente.hpAtual <= oponente.hpMax / 2) {
                return usarItem(superPocaoHp, oponente, itensUsados);
            }

            final boolean naoUsouPocaoSpd = oponente.spd == spdInicialOponente;
            final boolean maisRapido = oponente.spd + BONUS_SPD > meuPokemon.velocidadeEfetiva();

            if (naoUsouPocaoSpd && oponente.spd < meuPokemon.velocidadeEfetiva()
                    && maisRapido) {
                return usarItem(pocaoSpd, oponente, itensUsados);
            }
        }

        Batalha.atacar(oponente, meuPokemon, terreno);
        return itensUsados;
    }

    private static int usarItem(Item item, Pokemon oponente, int itensUsados) {
        item.usar(oponente);
        EfeitosStatus.fimDoTurno(oponente);
        return itensUsados + 1;
    }
}