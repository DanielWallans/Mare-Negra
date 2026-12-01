public class Estatua extends Monstro {

    Estatua(String nome, int vida) {
        super(nome, vida);
    }

    @Override
    int atacar() {
        int dano = Forja.rolarDado(8);
        System.out.println(this.nome + " desce o punho de pedra! Dano : " + dano);
        return dano;
    }
}
