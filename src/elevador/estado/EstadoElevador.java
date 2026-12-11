package elevador.estado;

interface EstadoElevador {

    String nome();

    void passo(Elevador elevador);

    void abrirPorta(Elevador elevador);

    void fecharPorta(Elevador elevador);
}
