package Exercicio4;

public class ValidadorSchemaXML extends ValidadorBase {

    @Override
    protected String getNomeValidador() {
        return "Validador de Schema XML";
    }

    @Override
    protected boolean validarRegraEspecifica(ContextoValidacao contexto) {
        System.out.println(getNomeValidador() + ": Schema XML OK.");
        return true;
    }
}