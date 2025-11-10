package Exercicio3;

public class EstadoEmergencia implements IEstadoReator {

    @Override
    public String getNomeEstado() {
        return "EMERGENCIA";
    }

    @Override
    public void lidar(ContextoReator contexto, CondicoesComplexas condicoes) {
        System.err.println("!!! FALHA CATASTRÓFICA. SEQUÊNCIA DE DESLIGAMENTO INICIADA !!!");
    }
}