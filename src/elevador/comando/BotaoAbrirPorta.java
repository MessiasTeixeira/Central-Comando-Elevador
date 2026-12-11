package elevador.comando;

import elevador.estado.Elevador;

public class BotaoAbrirPorta implements Comando {

    private final Elevador elevador;

    public BotaoAbrirPorta(Elevador elevador) {
        this.elevador = elevador;
    }

    @Override
    public void executar() {
        elevador.abrirPorta();
    }
}
