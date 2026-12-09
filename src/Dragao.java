public class Dragao {
    private int vida;

    Dragao(int vida) {
        this.vida = vida;

    }
    void receberGolpe(int dano) {
        this.vida = this.vida - dano;

    }

    int getVida() {
        return vida;
    }

    int atacar() {
        return Forja.rolarDado(10) + 3;
    }
}
