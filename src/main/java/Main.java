import battle.AcaoOponente;
import battle.Batalha;
import battle.EfeitosStatus;
import battle.RegrasBatalha;
import factory.CriadorPokemon;
import java.util.Random;
import java.util.Scanner;
import models.Item;
import models.Pokemon;

/** Apresenta os menus e controla os turnos da batalha. */
public class Main {
    private static final int LIMITE_ITENS = 2;

    /**
     * Inicia uma batalha pelo console.
     *
     * @param args argumentos de linha de comando
     */
    public static void main(String[] args) {
        final Scanner sc = new Scanner(System.in);
        final Random rand = new Random();

        System.out.println("\n===============================================");
        System.out.println("        GRANDE TORNEIO PUKEMON UCSAL");
        System.out.println("===============================================");
        System.out.println(" Escolha seu Pokesal:");
        System.out.println(" [1] BulbaSal  (Planta)");
        System.out.println(" [2] CharSal   (Fogo)");
        System.out.println(" [3] SquirtSal (Agua)");
        System.out.println(" [4] ChikoSal  (Planta)");
        System.out.println(" [5] CyndaSal  (Fogo)");
        System.out.println(" [6] TotoSal   (Agua)");
        System.out.println("===============================================");
        System.out.print(" Sua escolha: ");

        final int escolha = sc.nextInt();
        final Pokemon meuPokemon = CriadorPokemon.criar(escolha);

        if (meuPokemon == null) {
            System.out.println("Opcao inexistente.");
            sc.close();
            return;
        }

        final int escolhaAdversario = rand.nextInt(6) + 1;
        final Pokemon oponente = CriadorPokemon.criar(escolhaAdversario);
        meuPokemon.lado = "seu";
        oponente.lado = "adversario";

        System.out.println("\n===============================================");
        System.out.println("                 SEU POKESAL");
        System.out.println("===============================================");
        meuPokemon.ficha();
        pausar();

        System.out.println("\n===============================================");
        System.out.println("                  OPONENTE");
        System.out.println("===============================================");
        oponente.ficha();
        pausar();

        final int escolhaTerreno = rand.nextInt(3) + 1;
        System.out.println("\n===============================================");
        System.out.println("             LOCAL DA BATALHA");
        System.out.println("===============================================");
        System.out.print(" Terreno sorteado: ");

        if (escolhaTerreno == 1) {
            System.out.println("Asfalto Quente");
        } else if (escolhaTerreno == 2) {
            System.out.println("Poca de Chuva");
        } else {
            System.out.println("Canteiro Central");
        }
        pausar();

        final Item pocaoHp = new Item("Pocao de HP", 20, 0);
        final Item superPocaoHp = new Item("Super Pocao de HP", 50, 0);
        final Item pocaoSpd = new Item("Bebida Energetica UCSal", 0, 10);
        final Item curaQueimadura = new Item("Pomada de Queimadura", "QUEIMADO");
        final Item antidoto = new Item("Antidoto", "ENVENENADO");
        final Item curaParalisia = new Item("Desparalisante", "PARALISADO");
        int itensUsadosJogador = 0;
        int itensUsadosOponente = 0;
        final int spdInicialOponente = oponente.spd;

        while (meuPokemon.vivo() && oponente.vivo()) {
            System.out.println("\n===============================================");
            System.out.println("                  BATALHA");
            System.out.println("===============================================");
            System.out.println(" " + meuPokemon.nomeNaBatalha() + " | HP: "
                    + meuPokemon.hpAtual + "/" + meuPokemon.hpMax);
            System.out.println(" " + oponente.nomeNaBatalha() + " | HP: "
                    + oponente.hpAtual + "/" + oponente.hpMax);
            System.out.println(" Status: " + meuPokemon.status + " | " + oponente.status);
            System.out.println("-----------------------------------------------");
            System.out.println(" [1] Atacar");
            System.out.println(" [2] Usar item");
            System.out.println("===============================================");
            System.out.print(" Sua acao: ");

            final int acao = sc.nextInt();

            switch (acao) {
                case 1:
                    final boolean meuPokemonComeca;

                    if (meuPokemon.velocidadeEfetiva() > oponente.velocidadeEfetiva()) {
                        meuPokemonComeca = true;
                    } else if (meuPokemon.velocidadeEfetiva() < oponente.velocidadeEfetiva()) {
                        meuPokemonComeca = false;
                    } else {
                        meuPokemonComeca = rand.nextBoolean();
                        System.out.println("Velocidades iguais! Ordem sorteada.");
                    }

                    if (meuPokemonComeca) {
                        System.out.println(meuPokemon.nomeNaBatalha() + " comeca!");
                        Batalha.atacar(meuPokemon, oponente, escolhaTerreno);

                        if (oponente.vivo() && meuPokemon.vivo()) {
                            itensUsadosOponente = AcaoOponente.agir(oponente, meuPokemon,
                                    itensUsadosOponente, spdInicialOponente, superPocaoHp,
                                    pocaoSpd, curaQueimadura, antidoto, curaParalisia,
                                    escolhaTerreno);
                        }
                    } else {
                        System.out.println(oponente.nomeNaBatalha() + " comeca!");
                        itensUsadosOponente = AcaoOponente.agir(oponente, meuPokemon,
                                itensUsadosOponente, spdInicialOponente, superPocaoHp,
                                pocaoSpd, curaQueimadura, antidoto, curaParalisia,
                                escolhaTerreno);

                        if (meuPokemon.vivo() && oponente.vivo()) {
                            Batalha.atacar(meuPokemon, oponente, escolhaTerreno);
                        }
                    }

                    RegrasBatalha.curarNoFimDaRodada(meuPokemon, oponente, escolhaTerreno);
                    break;

                case 2:
                    if (itensUsadosJogador >= LIMITE_ITENS) {
                        System.out.println("Voce ja usou 2 itens nesta batalha.");
                        break;
                    }

                    System.out.println("\nEscolha um item:");
                    System.out.println("[1] Pocao de HP (+20)");
                    System.out.println("[2] Super Pocao de HP (+50)");
                    System.out.println("[3] Bebida Energetica UCSal (+10 SPD)");
                    System.out.println("[4] Pomada de Queimadura");
                    System.out.println("[5] Antidoto");
                    System.out.println("[6] Desparalisante");
                    System.out.print("Sua escolha: ");

                    final int escolhaItem = sc.nextInt();
                    final Item itemEscolhido;

                    switch (escolhaItem) {
                        case 1:
                            itemEscolhido = pocaoHp;
                            break;
                        case 2:
                            itemEscolhido = superPocaoHp;
                            break;
                        case 3:
                            itemEscolhido = pocaoSpd;
                            break;
                        case 4:
                            itemEscolhido = curaQueimadura;
                            break;
                        case 5:
                            itemEscolhido = antidoto;
                            break;
                        case 6:
                            itemEscolhido = curaParalisia;
                            break;
                        default:
                            itemEscolhido = null;
                            System.out.println("Item invalido.");
                            break;
                    }

                    if (itemEscolhido != null && itemEscolhido.usar(meuPokemon)) {
                        itensUsadosJogador++;
                        EfeitosStatus.fimDoTurno(meuPokemon);

                        if (meuPokemon.vivo()) {
                            itensUsadosOponente = AcaoOponente.agir(oponente, meuPokemon,
                                    itensUsadosOponente, spdInicialOponente, superPocaoHp,
                                    pocaoSpd, curaQueimadura, antidoto, curaParalisia,
                                    escolhaTerreno);
                        }

                        RegrasBatalha.curarNoFimDaRodada(meuPokemon, oponente, escolhaTerreno);
                    }
                    break;

                default:
                    System.out.println("Opcao invalida.");
                    break;
            }

            pausar();
        }

        System.out.println("\n===============================================");
        System.out.println("              FIM DA BATALHA");
        System.out.println("===============================================");

        if (!meuPokemon.vivo() && !oponente.vivo()) {
            System.out.println("Os dois Pokesals foram derrotados! Empate.");
        } else if (!meuPokemon.vivo()) {
            System.out.println(meuPokemon.nomeNaBatalha() + " foi derrotado!");
        } else {
            System.out.println(oponente.nomeNaBatalha() + " foi derrotado! Voce venceu!");
        }

        sc.close();
    }

    /** Faz uma pausa para facilitar a leitura da batalha. */
    private static void pausar() {
        try {
            Thread.sleep(1200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}