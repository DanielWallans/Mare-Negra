public class Monstro {
    String nome;
    int vida;

    Monstro(String nome, int vida) {
        this.nome = nome;
        this.vida = vida;

    }

    int atacar() {
        int dano = Forja.rolarDado(4);
        System.out.println(this.nome = " atacar! dano : " + dano);
        return dano;
    }

    void apanhar(int dano) {
        this.vida = this.vida - dano;
        System.out.println(this.nome + " leva " + dano + "! Vida : " + this.vida);
    }

    boolean estaVivo() {
        return this.vida > 0;
    }
}
