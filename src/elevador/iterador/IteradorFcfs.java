package elevador.iterador;

import elevador.modelo.Requisicao;
import java.util.List;

public class IteradorFcfs implements Iterador {

    private final List<Requisicao> requisicoes;
    private int posicao;

    public IteradorFcfs(List<Requisicao> requisicoes) {
        this.requisicoes = requisicoes;
    }

    @Override
    public boolean temProximo() {
        return posicao < requisicoes.size();
    }

    @Override
    public Requisicao proximo() {
        return requisicoes.get(posicao++);
    }
}
