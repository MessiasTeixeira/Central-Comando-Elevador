package elevador.modelo;

public enum Direcao {
    SUBIR("↑", 1),
    DESCER("↓", -1),
    NENHUMA("", 0);

    private final String simbolo;
    private final int passo;

    Direcao(String simbolo, int passo) {
        this.simbolo = simbolo;
        this.passo = passo;
    }

    public String simbolo() {
        return simbolo;
    }

    public int passo() {
        return passo;
    }

    public static Direcao entre(int origem, int destino) {
        if (destino > origem) {
            return SUBIR;
        }
        if (destino < origem) {
            return DESCER;
        }
        return NENHUMA;
    }
}
