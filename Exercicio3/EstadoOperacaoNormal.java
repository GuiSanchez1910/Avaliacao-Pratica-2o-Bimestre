package Exercicio3;

public class EstadoOperacaoNormal implements IEstadoReator {

    @Override
    public String getNomeEstado() {
        return "OPERACAO_NORMAL";
    }

    @Override
    public void lidar(ContextoReator contexto, CondicoesComplexas condicoes) {
        if (condicoes.getTemperatura() > 300.0) {
            System.out.println("Condição atingida: Temperatura > 300°C (" + condicoes.getTemperatura() + "°C)");
            contexto.setEstado(new EstadoAlertaAmarelo());
        } else {
            System.out.println("Sistema Estável. Temp: " + condicoes.getTemperatura() + "°C");
        }
    }
}