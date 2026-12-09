package elevador.estado;

import elevador.Elevador;

public interface EstadoElevador {

    void subir(Elevador elevador);

    void descer(Elevador elevador);

    void parar(Elevador elevador);

    void abrir(Elevador elevador);

    void quebrar(Elevador elevador);

    void consertar(Elevador elevador);
}
