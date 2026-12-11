package elevador.iterador;

import elevador.modelo.Requisicao;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteradorSstf implements Iterator<Requisicao> {

    private final List<Requisicao> restantes;
    private int posicao;

    public IteradorSstf(List<Requisicao> requisicoes, int andarAtual) {
        this.restantes = new ArrayList<>(requisicoes);
        this.posicao = andarAtual;
    }

    @Override
    public boolean hasNext() {
        return !restantes.isEmpty();
    }

    @Override
    public Requisicao next() {
        Requisicao maisProxima = restantes.get(0);
        for (Requisicao requisicao : restantes) {
            int distancia = Math.abs(requisicao.andar() - posicao);
            int menorDistancia = Math.abs(maisProxima.andar() - posicao);
            boolean empateAcima = distancia == menorDistancia && requisicao.andar() > maisProxima.andar();
            if (distancia < menorDistancia || empateAcima) {
                maisProxima = requisicao;
            }
        }
        restantes.remove(maisProxima);
        posicao = maisProxima.andar();
        return maisProxima;
    }
}
