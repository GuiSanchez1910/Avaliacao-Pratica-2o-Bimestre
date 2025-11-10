package Exercicio1;

public class ContextoFinanceiro {

    private double valorExposicao;
    private int periodoDias;
    private String tipoAtivo;

    public ContextoFinanceiro(double valorExposicao, int periodoDias, String tipoAtivo) {
        this.valorExposicao = valorExposicao;
        this.periodoDias = periodoDias;
        this.tipoAtivo = tipoAtivo;
    }

    public double getValorExposicao() {
        return valorExposicao;
    }

    public int getPeriodoDias() {
        return periodoDias;
    }

    public String getTipoAtivo() {
        return tipoAtivo;
    }
}