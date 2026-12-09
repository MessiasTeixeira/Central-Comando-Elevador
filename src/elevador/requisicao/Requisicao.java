package elevador.requisicao;

public class Requisicao {

    private final int andar;
    private final TipoRequisicao tipo;
    private final Direcao direcao;

    public Requisicao(int andar, TipoRequisicao tipo, Direcao direcao) {
        this.andar = andar;
        this.tipo = tipo;
        this.direcao = direcao;
    }

    public int getAndar() {
        return andar;
    }

    public TipoRequisicao getTipo() {
        return tipo;
    }

    public Direcao getDirecao() {
        return direcao;
    }
}
