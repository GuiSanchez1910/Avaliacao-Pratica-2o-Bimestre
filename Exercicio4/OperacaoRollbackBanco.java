package Exercicio4;

public class OperacaoRollbackBanco implements IOperacaoRollback {

    private final DocumentoFiscal documento;

    public OperacaoRollbackBanco(DocumentoFiscal documento) {
        this.documento = documento;
    }

    @Override
    public void executar() {
        if (documento.isInseridoEmBancoDados()) {
            System.out.println("<- Rollback: Removendo inserção temporária da NF-e " + documento.getChaveAcesso());
            documento.setInseridoEmBancoDados(false);
        }
    }
}