public class Guarda extends Monstro {
    Guarda(String nome, int vida) {
        super(nome, vida);
    }
    @Override

    int atacar() {
        int dano = Forja.rolarDado(6);
        System.out.println(this.nome +" estoca com a lança enferrujada! dano : " + dano);
        return dano;
    }
}
