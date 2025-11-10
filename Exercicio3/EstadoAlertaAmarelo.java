package Exercicio3;

public class EstadoAlertaAmarelo implements IEstadoReator {

    @Override
    public String getNomeEstado() {
        return "ALERTA_AMARELO";
    }

    @Override
    public void lidar(ContextoReator contexto, CondicoesComplexas condicoes) {
        if (condicoes.getTemperatura() <= 300.0) {
            System.out.println("Temperatura voltou ao normal. Retornando a OPERACAO_NORMAL.");
            contexto.setEstado(new EstadoOperacaoNormal());
            condicoes.setTemporizadorAlerta(0);
            return;
        }

        if (condicoes.getTemperatura() > 400.0) {
            condicoes.setTemporizadorAlerta(condicoes.getTemporizadorAlerta() + 5000);
            System.out.println("Temp > 400°C. Temporizador: " + (condicoes.getTemporizadorAlerta() / 1000) + "s");

            if (condicoes.isTempoAlertaAmareloExcedido()) {
                System.out.println("Condição atingida: Temp > 400°C por > 30s.");
                contexto.setEstado(new EstadoAlertaVermelho());
                condicoes.setTemporizadorAlerta(0);
                return;
            }
        } else {
            condicoes.setTemporizadorAlerta(0);
            System.out.println("Temp > 300°C mas <= 400°C. Mantendo ALERTA_AMARELO.");
        }
    }
}