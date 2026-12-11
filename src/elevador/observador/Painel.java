package elevador.observador;

import elevador.modelo.Requisicao;
import java.io.PrintStream;
import java.util.List;

public class Painel implements Assinante {

    private final PrintStream saida;

    public Painel(PrintStream saida) {
        this.saida = saida;
    }

    @Override
    public void atualizar(String mensagem) {
        saida.println(mensagem);
    }

    @Override
    public void atualizarPainel(List<Requisicao> requisicoes, String situacao, int andar, boolean portaAberta) {
        String lista = "";
        for (Requisicao requisicao : requisicoes) {
            lista += requisicao + "  ";
        }
        int largura = Math.max(17, lista.length() + 1);
        String borda = "+" + "-".repeat(largura) + "+";
        String status = String.format("  %-8s [ %d ] ", situacao, andar);
        saida.println(borda);
        saida.println("| " + completar(lista, largura - 1) + "|");
        saida.println(borda);
        saida.println("|" + completar(status, largura) + "|  porta " + (portaAberta ? "aberta" : "fechada"));
        saida.println(borda);
    }

    private String completar(String texto, int largura) {
        return texto + " ".repeat(largura - texto.length());
    }
}
