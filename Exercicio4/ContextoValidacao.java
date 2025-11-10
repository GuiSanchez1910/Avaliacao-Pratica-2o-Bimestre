package Exercicio4;

import java.util.ArrayList;
import java.util.List;

public class ContextoValidacao {

    private DocumentoFiscal documento;
    private int contadorFalhas = 0;
    private final List<IOperacaoRollback> operacoesRollback;
    public static final int LIMITE_FALHAS = 3;

    public ContextoValidacao(DocumentoFiscal documento) {
        this.documento = documento;
        this.operacoesRollback = new ArrayList<>();
    }

    public DocumentoFiscal getDocumento() {
        return documento;
    }

    public int getContadorFalhas() {
        return contadorFalhas;
    }

    public List<IOperacaoRollback> getOperacoesRollback() {
        return operacoesRollback;
    }

    public void registrarFalha() {
        this.contadorFalhas++;
    }

    public void adicionarOperacaoRollback(IOperacaoRollback operacao) {
        this.operacoesRollback.add(operacao);
    }

    public boolean isCircuitBreakerAcionado() {
        return contadorFalhas >= LIMITE_FALHAS;
    }

    public void executarRollback() {
        System.out.println("\n--- Executando Rollback na ordem inversa ---");
        for (int i = operacoesRollback.size() - 1; i >= 0; i--) {
            operacoesRollback.get(i).executar();
        }
    }
}