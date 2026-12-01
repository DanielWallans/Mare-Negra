public class Rei extends Monstro {

    Rei(String nome, int vida) {
        super(nome, vida);
    }

    @Override

    int atacar() {
        int dano = Forja.rolarDado(10);
        System.out.println(this.nome + " ergue o cetro vazio e a coroa brilha! Dano : " + dano);
      return dano;
    }
}
