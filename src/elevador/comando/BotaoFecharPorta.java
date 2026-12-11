package elevador.comando;

import elevador.estado.Elevador;

public class BotaoFecharPorta implements Comando {

    private final Elevador elevador;

    public BotaoFecharPorta(Elevador elevador) {
        this.elevador = elevador;
    }

    @Override
    public void executar() {
        elevador.fecharPorta();
    }
}
