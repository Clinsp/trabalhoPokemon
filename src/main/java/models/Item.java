package models;

/** Item que recupera HP, aumenta a velocidade ou cura um status. */
public class Item {
    protected String nome;

    protected int cura;

    protected int aumentoSpd;

    protected String statusCurado;

    /**
     * Cria um item de cura de HP ou velocidade.
     *
     * @param nome nome do item
     * @param cura pontos de HP recuperados
     * @param aumentoSpd pontos de velocidade adicionados
     */
    public Item(String nome, int cura, int aumentoSpd) {
        this.nome = nome;
        this.cura = cura;
        this.aumentoSpd = aumentoSpd;
    }

    /**
     * Cria um item que remove um efeito de status.
     *
     * @param nome nome do item
     * @param statusCurado status que o item remove
     */
    public Item(String nome, String statusCurado) {
        this.nome = nome;
        this.statusCurado = statusCurado;
    }

    /**
     * Aplica o item ao Pokesal se ele precisar do efeito.
     *
     * @param pokemon alvo do item
     * @return true se o item foi usado; false se nao era necessario
     */
    public boolean usar(Pokemon pokemon) {
        if (statusCurado != null) {
            if (!pokemon.status.equals(statusCurado)) {
                System.out.println(pokemon.nomeNaBatalha() + " nao esta " + statusCurado + ".");
                return false;
            }
            pokemon.limparStatus();
        } else {
            pokemon.hpAtual = Math.min(pokemon.hpMax, pokemon.hpAtual + cura);
            pokemon.spd += aumentoSpd;
        }

        System.out.println(pokemon.nomeNaBatalha() + " usou " + nome + "!");
        System.out.println("HP: " + pokemon.hpAtual + "/" + pokemon.hpMax);
        System.out.println("SPD: " + pokemon.velocidadeEfetiva());
        System.out.println("Status: " + pokemon.status);
        return true;
    }
}