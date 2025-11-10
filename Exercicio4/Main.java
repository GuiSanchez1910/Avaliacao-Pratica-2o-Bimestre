package Exercicio4;

public class Main {
    public static void main(String[] args) {

        IValidador schema = new ValidadorSchemaXML();
        IValidador certificado = new ValidadorCertificadoDigital();
        IValidador fiscal = new ValidadorRegrasFiscais();
        IValidador banco = new ValidadorBancoDeDados();
        IValidador sefaz = new ValidadorServicoSEFAZ();

        schema.setProximo(certificado);
        certificado.setProximo(fiscal);
        fiscal.setProximo(banco);
        banco.setProximo(sefaz);

        System.out.println("Cenário 1: Falha em Regras Fiscais (Validador 3) - Espera-se ROLLBACK");
        DocumentoFiscal doc1 = new DocumentoFiscal("NF-e-123456789-123");
        ContextoValidacao contexto1 = new ContextoValidacao(doc1);

        boolean resultado1 = schema.validar(contexto1);

        System.out.println("\n-> Resultado Final (Cenário 1): " + (resultado1 ? "SUCESSO" : "FALHA"));
        if (!resultado1) {
            contexto1.executarRollback();
        }
        System.out.println("Status final Inserção Banco: " + doc1.isInseridoEmBancoDados());

        System.out.println("Cenário 2: Múltiplas Falhas (Testa Circuit Breaker e Regras Condicionais)");

        DocumentoFiscal doc2 = new DocumentoFiscal("NF-e-999999999");
        ContextoValidacao contexto2 = new ContextoValidacao(doc2);

        boolean resultado2 = schema.validar(contexto2);

        System.out.println("\n-> Resultado Final (Cenário 2): " + (resultado2 ? "SUCESSO" : "FALHA"));
        System.out.println("Total de Falhas: " + contexto2.getContadorFalhas());
        System.out.println("Circuit Breaker Acionado? " + contexto2.isCircuitBreakerAcionado());

        if (!resultado2) {
            contexto2.executarRollback();
        }
        System.out.println("Status final Inserção Banco: " + doc2.isInseridoEmBancoDados());
    }
}