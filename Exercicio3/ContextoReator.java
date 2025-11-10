package Exercicio3;

public class ContextoReator {

    private IEstadoReator estadoAtual;
    private final IEstadoReator estadoManutencao;
    private boolean estaEmModoManutencao = false;

    public ContextoReator() {
        this.estadoAtual = new EstadoDesligado();
        this.estadoManutencao = new EstadoManutencao();
        System.out.println("Reator inicializado em: " + estadoAtual.getNomeEstado());
    }

    public void setEstado(IEstadoReator novoEstado) {
        if (!this.estaEmModoManutencao && novoEstado.getNomeEstado().equals(this.estadoAtual.getNomeEstado())) {
            System.out.println("Transição prevenida: Já está em " + novoEstado.getNomeEstado());
            return;
        }

        this.estadoAtual = novoEstado;
        System.out.println("Estado do Reator mudou para: " + novoEstado.getNomeEstado());
    }

    public void lidarComEstado(CondicoesComplexas condicoes) {
        if (estaEmModoManutencao) {
            estadoManutencao.lidar(this, condicoes);
        } else {
            estadoAtual.lidar(this, condicoes);
        }
    }

    public void alternarModoManutencao(boolean habilitar) {
        if (habilitar) {
            this.estaEmModoManutencao = true;
            System.out.println("\n--- MODO MANUTENÇÃO ATIVADO ---");
            this.setEstado(estadoManutencao);
        } else {
            this.estaEmModoManutencao = false;
            System.out.println("\n--- MODO MANUTENÇÃO DESATIVADO ---");
            this.setEstado(new EstadoDesligado());
        }
    }

    public IEstadoReator getEstadoAtual() {
        return estadoAtual;
    }
}