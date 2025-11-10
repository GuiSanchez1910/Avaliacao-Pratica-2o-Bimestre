package Exercicio3;

public class EstadoDesligado implements IEstadoReator {

    @Override
    public String getNomeEstado() {
        return "DESLIGADO";
    }

    @Override
    public void lidar(ContextoReator contexto, CondicoesComplexas condicoes) {
        System.out.println("Tentando ligar reator...");
        contexto.setEstado(new EstadoOperacaoNormal());
    }
}