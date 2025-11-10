class Main {
    public static void main(String[] args) {

        IProcessadorTransacoes processador = new AdaptadorSistemaBancario(new SistemaBancarioLegado());

        System.out.println("--- Teste 1: Transação de Sucesso (BRL 500.0) ---");
        String resultado1 = processador.autorizar("1234567890123456", 500.0, "BRL");
        System.out.println("Resultado Final do Sistema: " + resultado1);

        System.out.println("\n--- Teste 2: Transação Negada por Valor (USD 1500.0) ---");
        String resultado2 = processador.autorizar("9876543210987654", 1500.0, "USD");
        System.out.println("Resultado Final do Sistema: " + resultado2);
    }
}