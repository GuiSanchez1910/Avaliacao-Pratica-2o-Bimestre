package Exercicio3;

public class Main {
    public static void main(String[] args) {
        ContextoReator reator = new ContextoReator();
        CondicoesComplexas condicoes = new CondicoesComplexas(25.0, true);

        reator.lidarComEstado(condicoes);

        condicoes.setTemperatura(350.0);
        reator.lidarComEstado(condicoes);

        condicoes.setTemperatura(420.0);
        System.out.println("\nSimulando 30s de alta temperatura...");
        for (int i = 0; i < 4; i++) {
            reator.lidarComEstado(condicoes);
        }

        condicoes.setStatusSistemaResfriamento(false);
        reator.lidarComEstado(condicoes);

        reator.alternarModoManutencao(true);
        reator.lidarComEstado(condicoes);

        reator.alternarModoManutencao(false);
        reator.lidarComEstado(condicoes);
    }
}