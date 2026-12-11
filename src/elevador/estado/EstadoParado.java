package elevador.estado;

import elevador.modelo.Direcao;
import elevador.modelo.Requisicao;
import elevador.proxy.SobrecargaException;

class EstadoParado implements EstadoElevador {

    @Override
    public String nome() {
        return "parado";
    }

    @Override
    public void passo(Elevador elevador) {
        if (elevador.temRequisicaoNoAndar()) {
            elevador.atenderNoAndarAtual();
            return;
        }
        Requisicao proxima = elevador.proximaParada();
        if (proxima == null) {
            return;
        }
        Direcao sentido = Direcao.DESCER;
        if (elevador.alvo(proxima) > elevador.getAndar()) {
            sentido = Direcao.SUBIR;
        }
        try {
            elevador.iniciarMovimento(sentido);
            elevador.notificarAssinantes("Porta fechada. Partindo do andar " + elevador.getAndar() + ".");
        } catch (SobrecargaException e) {
            elevador.notificarAssinantes("Aviso: " + e.getMessage() + " O elevador não parte e a porta fica aberta.");
            elevador.tirarUltimoVolume();
        }
    }

    @Override
    public void abrirPorta(Elevador elevador) {
        elevador.notificarAssinantes("A porta já está aberta.");
    }

    @Override
    public void fecharPorta(Elevador elevador) {
        if (elevador.semRequisicoes()) {
            elevador.notificarAssinantes("Aviso: Parado e sem chamadas, a porta fica aberta.");
        } else {
            passo(elevador);
        }
    }
}
