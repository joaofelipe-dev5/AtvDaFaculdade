public class ProcessadorDePagamentos {
    public void processarPagamento(Pagamento pagamento) {
        if (pagamento.validar()) {
            pagamento.processar();
        } else {
            System.out.println("[ERRO] Falha na validação dos dados do pagamento.");
        }
    }
}