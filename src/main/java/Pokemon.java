
public abstract class Pokemon {
    protected String nome;
    protected String tipo;
    protected int hpMax;
    protected int hpAtual;
    protected int atk;
    protected int def;
    protected int spd;
    protected int chanceDC;
    protected int dC;
    
    public Pokemon(String nome, String tipo, int hpMax, int atk, int def, int spd, int chanceDC, int dC){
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
    
    public boolean vivo() {
        return this.hpAtual > 0;
    }
    
    public void ficha(){
        System.out.println("NOME: " + nome + "\nTIPO: " + tipo + "\nHP: " + hpMax + "\nATAQUE: " + atk + "\nDEFESA: " + def + "\nVELOCIDADE: " + spd + "CHANCE DE CRÍTICO: " + chanceDC + "DANO CRÍTICO: " + dC);
    }
    
    public int getVidaAtual(){
        return hpAtual;
    }
    
    public void receberDano(int dano) {
        this.hpAtual -= dano;
        if (this.hpAtual < 0) {
            this.hpAtual = 0;
        }
    }
    
}
