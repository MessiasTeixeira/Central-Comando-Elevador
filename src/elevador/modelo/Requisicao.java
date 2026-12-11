package elevador.modelo;

public record Requisicao(int andar, Direcao botao) {

    @Override
    public String toString() {
        return andar + botao.simbolo();
    }
}
