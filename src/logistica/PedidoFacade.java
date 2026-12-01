package logistica;

/**
 * Facade: oferece uma única operação simples (processarPedido) e esconde
 * do cliente os três subsistemas e a ordem em que precisam ser chamados.
 */
public class PedidoFacade {

    /**
     * @return true se o pedido foi concluído; false se parou em algum passo.
     */
    public boolean processarPedido(Produto produto) {
        System.out.println("Processando pedido: " + produto.name);

        if (!ServicoEstoque.isAvailable(produto)) {
            System.out.println("Pedido cancelado: produto sem estoque.");
            return false;
        }

        // Só cobra o cliente se houver estoque.
        if (!ServicoPagamento.makePayment()) {
            System.out.println("Pedido cancelado: pagamento recusado.");
            return false;
        }

        // Só envia se o pagamento foi aprovado.
        ServicoRemessa.shipProduct(produto);
        System.out.println("Pedido concluído.");
        return true;
    }
}
