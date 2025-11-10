package Exercicio4;

public class ValidadorRegrasFiscais extends ValidadorBase {

    @Override
    protected String getNomeValidador() {
        return "Validador de Regras Fiscais";
    }

    @Override
    protected boolean validarRegraEspecifica(ContextoValidacao contexto) {
        if (contexto.getContadorFalhas() > 0) {
            System.out.println(getNomeValidador() + " IGNORADO. Falhas anteriores. (Regra Condicional)");
            return false;
        }

        if (contexto.getDocumento().getChaveAcesso().contains("123")) {
            System.out.println(getNomeValidador() + ": Cálculo de impostos inválido (Exemplo de falha fiscal).");
            return false;
        }

        System.out.println(getNomeValidador() + ": Cálculo de impostos OK.");
        return true;
    }
}