package elevador.estado;

import elevador.estrategia.EstrategiaEscalonamento;
import elevador.iterador.Iterador;
import elevador.iterador.ListaDeRequisicoes;
import elevador.modelo.Carga;
import elevador.modelo.Direcao;
import elevador.modelo.ElevadorException;
import elevador.modelo.Requisicao;
import elevador.observador.Publicadora;
import elevador.proxy.Motor;

public class Elevador extends Publicadora {

    private final int totalDeAndares;
    private final Motor motor;
    private final ListaDeRequisicoes requisicoes = new ListaDeRequisicoes();
    private final Carga carga = new Carga();
    private EstrategiaEscalonamento estrategia;
    private EstadoElevador estado = new EstadoParado();
    private Direcao sentido = Direcao.NENHUMA;
    private int andar = 0;
    private boolean portaAberta = true;

    public Elevador(int totalDeAndares, EstrategiaEscalonamento estrategia, Motor motor) {
        this.totalDeAndares = totalDeAndares;
        this.estrategia = estrategia;
        this.motor = motor;
    }

    public void setEstrategia(EstrategiaEscalonamento estrategia) {
        this.estrategia = estrategia;
        notificarAssinantes("Algoritmo agora é " + estrategia.nome() + ".");
    }

    public void apertarBotaoDaCabine(int andarPedido) {
        validar(andarPedido);
        registrar(new Requisicao(andarPedido, Direcao.NENHUMA));
    }

    public void apertarBotaoDoPavimento(int andarPedido, Direcao botao) {
        validar(andarPedido);
        if (botao == Direcao.NENHUMA) {
            throw new ElevadorException("Botão inválido.");
        }
        if (andarPedido == 0 && botao == Direcao.DESCER) {
            throw new ElevadorException("O térreo não tem botão de descer.");
        }
        if (andarPedido == ultimoAndar() && botao == Direcao.SUBIR) {
            throw new ElevadorException("O último andar não tem botão de subir.");
        }
        registrar(new Requisicao(andarPedido, botao));
    }

    public void abrirPorta() {
        estado.abrirPorta(this);
    }

    public void fecharPorta() {
        estado.fecharPorta(this);
    }

    public void passo() {
        estado.passo(this);
    }

    public boolean estaOcioso() {
        return estado instanceof EstadoParado && requisicoes.estaVazia();
    }

    public void entrar(String nome, int pesoKg) {
        if (!portaAberta) {
            throw new ElevadorException("A porta está fechada.");
        }
        carga.entrar(nome, pesoKg);
        notificarAssinantes(nome + " (" + pesoKg + " kg) entrou. Peso a bordo: " + carga.pesoTotalKg() + " kg.");
    }

    public void sair(String nome) {
        if (!portaAberta) {
            throw new ElevadorException("A porta está fechada.");
        }
        carga.sair(nome);
        notificarAssinantes(nome + " saiu. Peso a bordo: " + carga.pesoTotalKg() + " kg.");
    }

    public void mostrarPainel() {
        notificarAssinantes("Elevador com " + totalDeAndares + " andares (0 a " + ultimoAndar() + "), algoritmo "
                + estrategia.nome() + ", " + carga.pesoTotalKg() + " kg a bordo.");
        mostrarSituacao(estado.nome());
    }

    int getAndar() {
        return andar;
    }

    boolean semRequisicoes() {
        return requisicoes.estaVazia();
    }

    boolean temRequisicaoNoAndar() {
        return requisicoes.temNoAndar(andar);
    }

    Requisicao proximaParada() {
        Iterador iterador = requisicoes.criarIterador(estrategia, andar, sentido);
        if (iterador.temProximo()) {
            return iterador.proximo();
        }
        return null;
    }

    int alvo(Requisicao proxima) {
        return estrategia.alvoDoDeslocamento(proxima, andar, sentido, ultimoAndar());
    }

    void iniciarMovimento(Direcao novoSentido) {
        motor.partir(novoSentido, carga.pesoTotalKg());
        portaAberta = false;
        sentido = novoSentido;
        if (novoSentido == Direcao.SUBIR) {
            estado = new EstadoSubindo();
        } else {
            estado = new EstadoDescendo();
        }
    }

    void moverUmAndar() {
        if (portaAberta) {
            throw new IllegalStateException("O elevador não anda com a porta aberta.");
        }
        int proximoAndar = motor.deslocarUmAndar(andar);
        validar(proximoAndar);
        andar = proximoAndar;
    }

    void parar() {
        portaAberta = true;
        estado = new EstadoParado();
        requisicoes.retirarDoAndar(andar);
        mostrarSituacao("Atual");
        notificarAssinantes("Porta aberta no andar " + andar + ".");
        verificarSeTerminou();
    }

    void atenderNoAndarAtual() {
        requisicoes.retirarDoAndar(andar);
        notificarAssinantes("Chamada atendida no andar " + andar + ", a porta já estava aberta.");
        verificarSeTerminou();
    }

    void tirarUltimoVolume() {
        String ultimo = carga.tirarUltimo();
        notificarAssinantes(ultimo + " foi o último a entrar e sai. Peso a bordo: " + carga.pesoTotalKg() + " kg.");
    }

    void mostrarSituacao(String situacao) {
        notificarPainel(requisicoes.copia(), situacao, andar, portaAberta);
    }

    private void registrar(Requisicao requisicao) {
        if (requisicoes.adicionar(requisicao)) {
            notificarAssinantes("Requisição " + requisicao + " registrada.");
        }
    }

    private void verificarSeTerminou() {
        if (requisicoes.estaVazia()) {
            sentido = Direcao.NENHUMA;
            notificarAssinantes("Todas as requisições atendidas. Elevador parado no andar " + andar + ".");
        }
    }

    private void validar(int andarPedido) {
        if (andarPedido < 0 || andarPedido > ultimoAndar()) {
            throw new ElevadorException("Andar " + andarPedido + " inválido.");
        }
    }

    private int ultimoAndar() {
        return totalDeAndares - 1;
    }
}
