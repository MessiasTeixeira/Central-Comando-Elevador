package elevador.iterator;

import elevador.requisicao.Requisicao;

public interface IteratorRequisicoes {

    boolean temProximo();

    Requisicao proximo();
}
