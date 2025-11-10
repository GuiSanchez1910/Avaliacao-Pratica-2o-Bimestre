package Exercicio3;

public class EstadoManutencao implements IEstadoReator {

    @Override
    public String getNomeEstado() {
        return "MANUTENCAO";
    }

    @Override
    public void lidar(ContextoReator contexto, CondicoesComplexas condicoes) {
        System.out.println("Sobrescrita: Todas as operações suspensas para manutenção programada.");
        System.out.println("Status: Monitorando apenas sistemas essenciais.");
    }
}