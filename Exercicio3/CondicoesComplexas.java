package Exercicio3;

public class CondicoesComplexas {

    private double temperatura;
    private long temporizadorAlerta;
    private boolean statusSistemaResfriamento;

    public CondicoesComplexas(double temp, boolean resfriamentoOK) {
        this.temperatura = temp;
        this.statusSistemaResfriamento = resfriamentoOK;
        this.temporizadorAlerta = 0;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public boolean isSistemaResfriamentoOperacional() {
        return statusSistemaResfriamento;
    }

    public long getTemporizadorAlerta() {
        return temporizadorAlerta;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public void setStatusSistemaResfriamento(boolean statusSistemaResfriamento) {
        this.statusSistemaResfriamento = statusSistemaResfriamento;
    }

    public void setTemporizadorAlerta(long temporizadorAlerta) {
        this.temporizadorAlerta = temporizadorAlerta;
    }

    public boolean isTempoAlertaAmareloExcedido() {
        return temporizadorAlerta > 30000;
    }
}