package logistica;

/** Demonstra o padrão Facade no processamento de pedidos. */
public class TesteLogistica {

    public static void main(String[] args) {
        PedidoFacade loja = new PedidoFacade();

        // O cliente não conhece ServicoEstoque, ServicoPagamento nem ServicoRemessa.
        Produto notebook = new Produto(1, "Notebook");
        Produto celular = new Produto(99, "Celular");

        boolean pedido1 = loja.processarPedido(notebook);
        System.out.println("Resultado: " + (pedido1 ? "SUCESSO" : "FALHA"));
        System.out.println();

        boolean pedido2 = loja.processarPedido(celular);
        System.out.println("Resultado: " + (pedido2 ? "SUCESSO" : "FALHA"));
    }
}
