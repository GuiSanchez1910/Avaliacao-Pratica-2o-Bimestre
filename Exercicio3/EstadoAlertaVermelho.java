package Exercicio3;

public class EstadoAlertaVermelho implements IEstadoReator {

    @Override
    public String getNomeEstado() {
        return "ALERTA_VERMELHO";
    }

    @Override
    public void lidar(ContextoReator contexto, CondicoesComplexas condicoes) {
        if (condicoes.getTemperatura() <= 400.0) {
            System.out.println("Temperatura voltou abaixo de 400°C. Retornando a ALERTA_AMARELO.");
            contexto.setEstado(new EstadoAlertaAmarelo());
            return;
        }

        if (!condicoes.isSistemaResfriamentoOperacional()) {
            System.err.println("FALHA CRÍTICA: Sistema de resfriamento falhou!");
            contexto.setEstado(new EstadoEmergencia());
            return;
        }

        System.out.println("Alto risco. Temp: " + condicoes.getTemperatura() + "°C. Resfriamento OK.");
    }
}