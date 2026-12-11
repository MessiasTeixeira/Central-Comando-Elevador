package elevador.iterador;

import elevador.modelo.Direcao;
import elevador.modelo.Requisicao;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteradorScan implements Iterator<Requisicao> {

    private final List<Requisicao> ordem = new ArrayList<>();
    private int posicao;

    public IteradorScan(List<Requisicao> requisicoes, int andarAtual, Direcao sentido) {
        boolean subindo = sentido == Direcao.SUBIR || (sentido == Direcao.NENHUMA && temAlgumaAcima(requisicoes, andarAtual));
        List<Requisicao> naFrente = new ArrayList<>();
        List<Requisicao> atras = new ArrayList<>();
        for (Requisicao requisicao : requisicoes) {
            boolean estaNaFrente = subindo ? requisicao.andar() >= andarAtual : requisicao.andar() <= andarAtual;
            if (estaNaFrente) {
                naFrente.add(requisicao);
            } else {
                atras.add(requisicao);
            }
        }
        if (subindo) {
            naFrente.sort((a, b) -> a.andar() - b.andar());
            atras.sort((a, b) -> b.andar() - a.andar());
        } else {
            naFrente.sort((a, b) -> b.andar() - a.andar());
            atras.sort((a, b) -> a.andar() - b.andar());
        }
        ordem.addAll(naFrente);
        ordem.addAll(atras);
    }

    @Override
    public boolean hasNext() {
        return posicao < ordem.size();
    }

    @Override
    public Requisicao next() {
        return ordem.get(posicao++);
    }

    private static boolean temAlgumaAcima(List<Requisicao> requisicoes, int andarAtual) {
        for (Requisicao requisicao : requisicoes) {
            if (requisicao.andar() >= andarAtual) {
                return true;
            }
        }
        return false;
    }
}
