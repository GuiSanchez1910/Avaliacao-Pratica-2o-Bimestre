package Exercicio4;

public class DocumentoFiscal {

    private String chaveAcesso;
    private boolean inseridoEmBancoDados = false;

    public DocumentoFiscal(String chaveAcesso) {
        this.chaveAcesso = chaveAcesso;
    }

    public String getChaveAcesso() {
        return chaveAcesso;
    }

    public boolean isInseridoEmBancoDados() {
        return inseridoEmBancoDados;
    }

    public void setInseridoEmBancoDados(boolean inserido) {
        this.inseridoEmBancoDados = inserido;
    }
}