
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        System.out.println("==========GRANDE TORNEIO PUKÉMON UCSAL==========");
        System.out.println("ESCOLHA O SEU");
        System.out.println("1. BulbaSal (Planta)");
        System.out.println("2. CharSal (Fogo)");
        System.out.println("3. SquirtSal (Água)");
        System.out.println("4. ChikoSal ()");
        System.out.println("5. CyndaSal ()");
        System.out.println("6. TotoSal ()");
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
        System.out.println("1. Asfalto Quente");
        System.out.println("2. Poça de Chuva");
        System.out.println("3. Canteiro Central");
        int escolhaTerreno = sc.nextInt();
        
        
        while (meuPokemon.vivo() && oponente.vivo()) {
            
        }
    }
}