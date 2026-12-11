package elevador.iterador;

import elevador.modelo.Requisicao;

public interface Iterador {

    boolean temProximo();

    Requisicao proximo();
}
