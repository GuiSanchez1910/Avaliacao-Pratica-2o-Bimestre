package Exercicio4;

public class ValidadorCertificadoDigital extends ValidadorBase {

    @Override
    protected String getNomeValidador() {
        return "Validador de Certificado Digital";
    }

    @Override
    protected boolean validarRegraEspecifica(ContextoValidacao contexto) {
        if (contexto.getContadorFalhas() == 0) {
            System.out.println(getNomeValidador() + ": Certificado OK.");
            return true;
        } else {
            System.out.println(getNomeValidador() + ": Certificado expirado ou revogado.");
            return false;
        }
    }
}