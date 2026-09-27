/** Atributos e estado de um Pokesal durante a batalha. */
public abstract class Pokemon {
    private static final int ATAQUE_QUEIMADO_PERCENTUAL = 75;

    private static final int BASE_PERCENTUAL = 100;

    private static final int DIVISOR_SPD_PARALISADO = 2;

    protected String nome;

    protected String tipo;

    protected int hpMax;

    protected int hpAtual;

    protected int atk;

    protected int def;

    protected int spd;

    protected int chanceDC;

    protected int dC;

    protected String lado;

    protected String status = "NORMAL";

    protected int turnosStatus;

    /**
     * Cria um Pokesal com seus atributos base.
     *
     * @param nome nome da especie
     * @param tipo tipo elemental
     * @param hpMax vida maxima
     * @param atk ataque
     * @param def defesa
     * @param spd velocidade
     * @param chanceDC chance de dano critico em porcentagem
     * @param dC bonus de dano critico em porcentagem
     */
    public Pokemon(String nome, String tipo, int hpMax, int atk, int def, int spd,
                   int chanceDC, int dC) {
        this.nome = nome;
        this.tipo = tipo;
        this.hpMax = hpMax;
        this.hpAtual = hpMax;
        this.atk = atk;
        this.def = def;
        this.spd = spd;
        this.chanceDC = chanceDC;
        this.dC = dC;
    }

    /** @return nome e lado do Pokesal na batalha */
    public String nomeNaBatalha() {
        return nome + " (" + lado + ")";
    }

    /** @return true se ainda tem vida */
    public boolean vivo() {
        return hpAtual > 0;
    }

    /** @return ataque reduzido enquanto estiver queimado */
    public int ataqueEfetivo() {
        if (status.equals("QUEIMADO")) {
            return Math.max(1, atk * ATAQUE_QUEIMADO_PERCENTUAL / BASE_PERCENTUAL);
        }
        return atk;
    }

    /** @return velocidade reduzida enquanto estiver paralisado */
    public int velocidadeEfetiva() {
        if (status.equals("PARALISADO")) {
            return Math.max(1, spd / DIVISOR_SPD_PARALISADO);
        }
        return spd;
    }

    /** Remove o efeito de status ativo. */
    public void limparStatus() {
        status = "NORMAL";
        turnosStatus = 0;
    }

    /** Mostra os atributos atuais. */
    public void ficha() {
        System.out.println(" Nome:              " + nomeNaBatalha());
        System.out.println(" Tipo:              " + tipo);
        System.out.println(" HP:                " + hpAtual + "/" + hpMax);
        System.out.println(" Ataque:            " + atk);
        System.out.println(" Defesa:            " + def);
        System.out.println(" Velocidade:        " + spd);
        System.out.println(" Chance de critico: " + chanceDC + "%");
        System.out.println(" Bonus de critico:  " + dC + "%");
        System.out.println(" Status:            " + status);
    }

    /** @return vida atual */
    public int getVidaAtual() {
        return hpAtual;
    }

    /**
     * Aplica dano, sem permitir vida negativa.
     *
     * @param dano quantidade de dano recebida
     */
    public void receberDano(int dano) {
        if (dano < 0) {
            throw new IllegalArgumentException("Dano nao pode ser negativo.");
        }
        hpAtual = Math.max(0, hpAtual - dano);
    }
}