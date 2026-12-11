package elevador.iterador;

import elevador.estrategia.EstrategiaEscalonamento;
import elevador.modelo.Direcao;
import elevador.modelo.Requisicao;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class ListaDeRequisicoes {

    private final Set<Requisicao> requisicoes = new LinkedHashSet<>();

    public boolean adicionar(Requisicao requisicao) {
        return requisicoes.add(requisicao);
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

    public Iterator<Requisicao> criarIterador(EstrategiaEscalonamento estrategia, int andarAtual, Direcao sentido) {
        return estrategia.criarIterador(copia(), andarAtual, sentido);
    }
}
