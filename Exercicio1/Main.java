package Exercicio1;

public class Main {
    public static void main(String[] args) {

        ContextoFinanceiro dadosRisco = new ContextoFinanceiro(600000.00, 8, "Ações de Tecnologia");

        ProcessadorRisco processador = new ProcessadorRisco(new ValueAtRisk());

        String resultadoVaR = processador.processar(dadosRisco);
        System.out.println("Resultado da Análise 1:\n" + resultadoVaR);

        processador.setAlgoritmo(new ExpectedShortfall());

        String resultadoES = processador.processar(dadosRisco);
        System.out.println("Resultado da Análise 2:\n" + resultadoES);

        processador.setAlgoritmo(new StressTesting());

        String resultadoST = processador.processar(dadosRisco);
        System.out.println("Resultado da Análise 3:\n" + resultadoST);

    }
}