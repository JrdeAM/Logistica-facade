package logistica;

/**
 * Facade: oferece uma única operação simples (processarPedido) e esconde
 * do cliente os três subsistemas e a ordem em que precisam ser chamados.
 */
public class PedidoFacade {

    public boolean processarPedido(Produto produto) {
        System.out.println("Processando pedido: " + produto.name);
        ServicoEstoque.isAvailable(produto);
        ServicoPagamento.makePayment();
        ServicoRemessa.shipProduct(produto);
        System.out.println("Pedido concluído.");
        return true;
    }
}
