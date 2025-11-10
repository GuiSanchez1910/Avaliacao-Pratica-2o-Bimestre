package Exercicio1;

public class ProcessadorRisco {

    private ICalcularRisco algoritmo;

    public ProcessadorRisco(ICalcularRisco algoritmoInicial) {
        this.algoritmo = algoritmoInicial;
    }

    public void setAlgoritmo(ICalcularRisco novoAlgoritmo) {
        System.out.println("\nMudando para" + novoAlgoritmo.getClass().getSimpleName());
        this.algoritmo = novoAlgoritmo;
    }

    public String processar(ContextoFinanceiro contexto) {
        return this.algoritmo.calcularRisco(contexto);
    }
}