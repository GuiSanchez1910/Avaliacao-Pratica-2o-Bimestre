import java.util.HashMap;

class AdaptadorSistemaBancario implements IProcessadorTransacoes {

    private final SistemaBancarioLegado gatewayLegado;

    public AdaptadorSistemaBancario(SistemaBancarioLegado gateway) {
        this.gatewayLegado = gateway;
    }

    @Override
    public String autorizar(String cartao, double valor, String moeda) {

        HashMap<String, Object> parametrosLegado = new HashMap<>();

        int codMoeda = gatewayLegado.codificarMoeda(moeda);

        parametrosLegado.put("cartao", cartao);
        parametrosLegado.put("valor", valor);
        parametrosLegado.put("codMoeda", codMoeda);

        parametrosLegado.put("terminalId", "pos001");

        HashMap<String, Object> respostaLegado = gatewayLegado.processarTransacao(parametrosLegado);

        String status = (String) respostaLegado.get("STATUS_TRANSACAO");

        if ("APROVADA".equals(status)) {
            String idTransacao = (String) respostaLegado.get("ID_TRANSACAO");
            System.out.println("ADAPTER: Transação Aprovada com ID " + idTransacao);
            return idTransacao;
        } else {
            String motivo = (String) respostaLegado.getOrDefault("MOTIVO_ERRO", "Desconhecido");
            System.err.println("ADAPTER: Transação Negada. Motivo: " + motivo);
            return "NEGADA: " + motivo;
        }
    }
}