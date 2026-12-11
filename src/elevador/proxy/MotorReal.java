package elevador.proxy;

import elevador.modelo.Direcao;

public class MotorReal implements Motor {

    private Direcao sentido = Direcao.NENHUMA;

    @Override
    public void partir(Direcao sentido, int pesoKg) {
        this.sentido = sentido;
    }

    @Override
    public int deslocarUmAndar(int andarAtual) {
        return andarAtual + sentido.passo();
    }
}
