import java.util.HashMap;

class SistemaBancarioLegado {

    public int codificarMoeda(String moeda) {
        return switch (moeda.toUpperCase()) {
            case "USD" -> 1;
            case "EUR" -> 2;
            case "BRL" -> 3;
            default -> 0;
        };
    }

    public HashMap<String, Object> processarTransacao(HashMap<String, Object> parametros) {
        System.out.println("LEGADO: Recebida transação para processamento...");

        if (!parametros.containsKey("terminalId")) {
            HashMap<String, Object> erro = new HashMap<>();
            erro.put("STATUS_TRANSACAO", "NEGADA");
            erro.put("MOTIVO_ERRO", "SEM_CAMPO_TERMINAL_ID");
            return erro;
        }

        double valor = (Double) parametros.get("valor");

        HashMap<String, Object> resposta = new HashMap<>();
        if (valor < 1000.0) {
            resposta.put("STATUS_TRANSACAO", "APROVADA");
            resposta.put("ID_TRANSACAO", "TXN-" + System.currentTimeMillis());
        } else {
            resposta.put("STATUS_TRANSACAO", "NEGADA");
            resposta.put("MOTIVO_ERRO", "LIMITE_EXCEDIDO");
        }
        return resposta;
    }
}