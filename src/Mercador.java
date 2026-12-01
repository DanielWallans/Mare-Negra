public class Mercador {

    void vender(Reliquia r, int ouro) throws OuroInsuficienteException {
        if (ouro < r.getPreco()) {
            throw new OuroInsuficienteException(" Faltam " + (r.getPreco() - ouro) + " moedas, marujo. ");
        }
    }
}
