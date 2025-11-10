package Exercicio4;

public abstract class ValidadorBase implements IValidador {

    protected IValidador proximoValidador;

    @Override
    public void setProximo(IValidador proximoValidador) {
        this.proximoValidador = proximoValidador;
    }

    @Override
    public boolean validar(ContextoValidacao contexto) {
        if (contexto.isCircuitBreakerAcionado()) {
            System.out.println(getNomeValidador() + " IGNORADO. Circuit Breaker acionado.");
            return false;
        }

        boolean sucesso;

        try {
            simularTimeout();
            sucesso = validarRegraEspecifica(contexto);

        } catch (InterruptedException e) {
            System.out.println(getNomeValidador() + " FALHOU. Timeout excedido.");
            sucesso = false;
        }

        if (!sucesso) {
            contexto.registrarFalha();
            return false;
        }

        if (proximoValidador != null) {
            return proximoValidador.validar(contexto);
        }

        return true;
    }

    private void simularTimeout() throws InterruptedException {
        long duracao = (long) (Math.random() * 100 + 50);
        Thread.sleep(duracao);
    }

    protected abstract boolean validarRegraEspecifica(ContextoValidacao contexto);

    protected abstract String getNomeValidador();
}