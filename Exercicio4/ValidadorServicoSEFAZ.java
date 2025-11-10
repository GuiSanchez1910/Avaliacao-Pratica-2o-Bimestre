package Exercicio4;

public class ValidadorServicoSEFAZ extends ValidadorBase {
    @Override
    protected String getNomeValidador() {
        return "Validador de Serviço SEFAZ";
    }

    @Override
    protected boolean validarRegraEspecifica(ContextoValidacao contexto) {
        if (contexto.getContadorFalhas() > 0) {
            System.out.println(getNomeValidador() + " IGNORADO. Falhas anteriores. (Regra Condicional)");
            return false;
        }

        System.out.println(getNomeValidador() + ": Consulta online SEFAZ OK.");
        return true;
    }
}