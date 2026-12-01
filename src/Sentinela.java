public class Sentinela {
    private int vida;

    Sentinela(int vida) {
        this.vida = vida;

    }

    void receberGolpe(int dano) throws EscudoDeCinzasException {
        if (dano < 5) {
            throw new EscudoDeCinzasException("O golpe de " + dano + " bate no escudo de cinzas e se apaga.");
        }
        this.vida = this.vida - dano;

    }

    int getVida() {
        return vida;
    }

    int atacar() {
        return Forja.rolarDado(6) + 2;
    }
}
