package Exercicio1;

public class ValueAtRisk implements ICalcularRisco {

    @Override
    public String calcularRisco(ContextoFinanceiro contexto) {

        double risco = contexto.getValorExposicao() * 0.05;
        return "ValueAtRisk Testing \nRisco: " + risco;

    }

}