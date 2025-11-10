package Exercicio1;

public class ExpectedShortfall implements ICalcularRisco {

    @Override
    public String calcularRisco(ContextoFinanceiro contexto) {
        double risco = contexto.getValorExposicao() * 0.04;
        return "Shortfall Testing \nRisco: " + risco;
    }
}