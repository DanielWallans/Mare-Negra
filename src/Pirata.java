public class Pirata {
    private String nome;
    private int forca;
    private int ouro;

    Pirata(String nome, int forca, int ouro) {
        this.nome = nome;
        this.forca = forca;
        this.ouro = ouro;
    }

    void pagar(int quantia ) throws OuroInsuficienteException {
        if (quantia > this.ouro){
            throw new OuroInsuficienteException(this.nome + " vira os bolsos: so tem " + this.ouro + " moedas. Hoje nao, marujo.");
        }
        this.ouro = this.ouro - quantia;
    }

    void receber(int quantia) {
        this.ouro = this.ouro + quantia;
    }

    String getNome() {
        return this.nome;
    }

    int getForca() {
        return this.forca;
    }

    int getOuro() {
        return this.ouro;
    }

    void apresentar() {
        System.out.println(this.nome + " | Força: " + this.forca + " | Ouro: " + this.ouro);
    }
}