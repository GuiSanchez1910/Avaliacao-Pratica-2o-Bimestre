package Exercicio4;

public class ValidadorBancoDeDados extends ValidadorBase {

    @Override
    protected String getNomeValidador() {
        return "Validador de Banco de Dados";
    }

    @Override
    protected boolean validarRegraEspecifica(ContextoValidacao contexto) {
        DocumentoFiscal doc = contexto.getDocumento();

        if (doc.getChaveAcesso().equals("DUPLICIDADE")) {
            System.out.println(getNomeValidador() + ": Duplicidade de número de NF-e detectada.");
            return false;
        }

        System.out.println(getNomeValidador() + ": Inserindo documento temporariamente na base de dados...");
        doc.setInseridoEmBancoDados(true);
        contexto.adicionarOperacaoRollback(new OperacaoRollbackBanco(doc));

        System.out.println("✅ " + getNomeValidador() + ": Inserção temporária OK.");
        return true;
    }
}