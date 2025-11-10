interface IProcessadorTransacoes {
    
    String autorizar(String cartao, double valor, String moeda);
}