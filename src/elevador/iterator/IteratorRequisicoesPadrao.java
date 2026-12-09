package elevador.iterator;

import java.util.List;
import java.util.NoSuchElementException;

import elevador.requisicao.Requisicao;

public class IteratorRequisicoesPadrao implements IteratorRequisicoes {

    private final List<Requisicao> requisicoes;
    private int indiceAtual = 0;

    public IteratorRequisicoesPadrao(List<Requisicao> requisicoes) {
        this.requisicoes = requisicoes;
    }

    @Override
    public boolean temProximo() {
        return indiceAtual < requisicoes.size();
    }

    @Override
    public Requisicao proximo() {
        if (!temProximo()) {
            throw new NoSuchElementException(
                "Não existem mais requisições."
            );
        }

        return requisicoes.get(indiceAtual++);
    }
}
