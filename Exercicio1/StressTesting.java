package Exercicio1;

public class StressTesting implements ICalcularRisco {

    @Override
    public String calcularRisco(ContextoFinanceiro contexto) {

        double risco = contexto.getValorExposicao() * 0.90;
        return "Stress Testing \nRisco: " + risco;
    }
}