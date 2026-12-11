package elevador.iterador;

import elevador.estrategia.EstrategiaEscalonamento;
import elevador.modelo.Direcao;
import elevador.modelo.Requisicao;
import java.util.ArrayList;
import java.util.List;

public class ListaDeRequisicoes {

    private final List<Requisicao> requisicoes = new ArrayList<>();

    public boolean adicionar(Requisicao requisicao) {
        if (requisicoes.contains(requisicao)) {
            return false;
        }
        requisicoes.add(requisicao);
        return true;
    }

    public void retirarDoAndar(int andar) {
        requisicoes.removeIf(requisicao -> requisicao.andar() == andar);
    }

    public boolean temNoAndar(int andar) {
        for (Requisicao requisicao : requisicoes) {
            if (requisicao.andar() == andar) {
                return true;
            }
        }
        return false;
    }

    public boolean estaVazia() {
        return requisicoes.isEmpty();
    }

    public List<Requisicao> copia() {
        return new ArrayList<>(requisicoes);
    }

    public Iterador criarIterador(EstrategiaEscalonamento estrategia, int andarAtual, Direcao sentido) {
        return estrategia.criarIterador(copia(), andarAtual, sentido);
    }
}
