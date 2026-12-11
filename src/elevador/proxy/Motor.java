package elevador.proxy;

import elevador.modelo.Direcao;

public interface Motor {

    void partir(Direcao sentido, int pesoKg);

    int deslocarUmAndar(int andarAtual);
}
