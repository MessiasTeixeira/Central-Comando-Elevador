package elevador.estado;

import elevador.modelo.Direcao;
import elevador.modelo.Requisicao;

class EstadoDescendo implements EstadoElevador {

    @Override
    public String nome() {
        return "descendo";
    }

    @Override
    public void passo(Elevador elevador) {
        elevador.moverUmAndar();
        Requisicao proxima = elevador.proximaParada();
        if (proxima == null || proxima.andar() == elevador.getAndar()) {
            elevador.parar();
            return;
        }
        elevador.mostrarSituacao(nome());
        if (elevador.alvo(proxima) > elevador.getAndar()) {
            elevador.iniciarMovimento(Direcao.SUBIR);
            elevador.notificarAssinantes("Sentido invertido no andar " + elevador.getAndar() + ".");
        }
    }

    @Override
    public void abrirPorta(Elevador elevador) {
        elevador.notificarAssinantes("Aviso: A porta não abre com o elevador em movimento.");
    }

    @Override
    public void fecharPorta(Elevador elevador) {
        elevador.notificarAssinantes("A porta já está fechada.");
    }
}
