
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        System.out.println("==========GRANDE TORNEIO PUKÉMON UCSAL==========");
        System.out.println("ESCOLHA O SEU");
        System.out.println("[1]. BulbaSal (Planta)");
        System.out.println("[2]. CharSal (Fogo)");
        System.out.println("[3]. SquirtSal (Água)");
        System.out.println("[4]. ChikoSal ()");
        System.out.println("[5]. CyndaSal ()");
        System.out.println("[6]. TotoSal ()");
        int escolha = sc.nextInt();
        
        Pokemon meuPokemon = null;
        switch (escolha) {
            case 1: 
                meuPokemon = new BulbaSal();
                break;
            case 2: 
                meuPokemon = new CharSal();
                break;
            case 3:
                meuPokemon = new SquirtSal();
                break;
            case 4:
                meuPokemon = new ChikoSal();
                break;
            case 5:
                meuPokemon = new CyndaSal();
                break;
            case 6:
                meuPokemon = new TotoSal();
                break;
            default:
                System.out.println("Opção inexistente.");              
        }
        System.out.print("Eu escolho você " + meuPokemon.nome);
        meuPokemon.ficha();
        Pokemon oponente = new CharSal();
        System.out.print("Seu oponente: ");
        oponente.ficha();
        
        System.out.println("Escolha o local:");
        System.out.println("[1]. Asfalto Quente");
        System.out.println("[2]. Poça de Chuva");
        System.out.println("[3]. Canteiro Central");
        int escolhaTerreno = sc.nextInt();
        
        
        while (meuPokemon.vivo() && oponente.vivo()) {
            System.out.println("\n==================================");
            System.out.println(meuPokemon.nome + " [HP: " + meuPokemon.hpAtual + "/" + meuPokemon.hpMax + "]");
            System.out.println(oponente.nome + " [HP: " + oponente.hpAtual + "/" + oponente.hpMax + "]");
            System.out.println("==================================");
            System.out.println("ESOLHA UMA AÇÃO: ");
            System.out.println("[1] ATACAR");
            System.out.println("[2] USAR ITEM");
            int acao = sc.nextInt();
            
            switch (acao){
                case 1:
                    if (meuPokemon.spd >= oponente.spd) {
                        int danoInicial = Math.max(1, meuPokemon.atk - oponente.def);
                    
                        boolean desviou = (Math.random() * 100) <= 5;
                        if (desviou) {
                        System.out.println(oponente.nome + " desviou.");
                        } else {
                            // chance de critico
                            boolean critico = (Math.random() * 100) <= meuPokemon.chanceDC;
                            int danoFinal = danoInicial;
                            if (critico) {
                                System.out.println("ACERTO CRÍTICO!!!");
                                // Aumenta o dano baseado na porcentagem do dano critico do pokemon
                                danoFinal += (danoFinal * meuPokemon.dC / 100); 
                            }
                            //Aplica o dano final
                            oponente.receberDano(danoFinal);
                            System.out.println(meuPokemon.nome + " acertou causando " + danoFinal + " de dano!");
                        }
                        if (oponente.vivo()) {
                            System.out.println("Turno de " + oponente.nome + "...");

                            int danoOponente = Math.max(1, oponente.atk - meuPokemon.def);

                            boolean meuPokemonDesviou = (Math.random() * 100) <= 5;
                            if (meuPokemonDesviou) {
                                System.out.println(meuPokemon.nome + " foi rápido e desviou do ataque!");
                            } else {
                                boolean criticoOp = (Math.random() * 100) <= oponente.chanceDC;
                                int danoFinalOp = danoOponente;
                                if (criticoOp) {
                                    System.out.println("ACERTO CRÍTICO DO OPONENTE!!!");
                                    danoFinalOp += (danoFinalOp * oponente.dC / 100);
                                }
                                meuPokemon.receberDano(danoFinalOp);
                                System.out.println(oponente.nome + "causou" + danoFinalOp + " de dano!");
                            }
                        }
                    } else {
                        System.out.println("Turno de " + oponente.nome + "...");

                            int danoOponente = Math.max(1, oponente.atk - meuPokemon.def);

                            boolean meuPokemonDesviou = (Math.random() * 100) <= 5;
                            if (meuPokemonDesviou) {
                                System.out.println(meuPokemon.nome + " foi rápido e desviou do ataque!");
                            } else {
                                boolean criticoOp = (Math.random() * 100) <= oponente.chanceDC;
                                int danoFinalOp = danoOponente;
                                if (criticoOp) {
                                    System.out.println("ACERTO CRÍTICO DO OPONENTE!!!");
                                    danoFinalOp += (danoFinalOp * oponente.dC / 100);
                                }
                                meuPokemon.receberDano(danoFinalOp);
                                System.out.println(oponente.nome + "causou" + danoFinalOp + " de dano!");
                            }

                        if (meuPokemon.vivo()) {
                            int danoInicial = Math.max(1, meuPokemon.atk - oponente.def);
                    
                            boolean desviou = (Math.random() * 100) <= 5;
                            if (desviou) {
                            System.out.println(oponente.nome + " desviou.");
                            } else {
                                // chance de critico
                                boolean critico = (Math.random() * 100) <= meuPokemon.chanceDC;
                                int danoFinal = danoInicial;
                                if (critico) {
                                    System.out.println("ACERTO CRÍTICO!!!");
                                    // Aumenta o dano baseado na porcentagem do dano critico do pokemon
                                    danoFinal += (danoFinal * meuPokemon.dC / 100); 
                                }
                                //Aplica o dano final
                                oponente.receberDano(danoFinal);
                                System.out.println(meuPokemon.nome + " acertou causando " + danoFinal + " de dano!");
                            }
                        }

                    }    
                        
                    break;
                    
                case 2:
                    
                    break;
                default:
                    System.out.println("opção inválida");
            }
            
            
        if (!meuPokemon.vivo()) {
            System.out.println(meuPokemon.nome + " foi desnorteado! Fim de jogo para você.");
            break;
        } else if (!oponente.vivo()) {
            System.out.println(oponente.nome + " foi desnorteado! Você venceu o Torneio!");
            break;
        }
        }
    }
}