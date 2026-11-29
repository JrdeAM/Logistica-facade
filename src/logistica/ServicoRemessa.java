package logistica;

public class ServicoRemessa {

    public static void shipProduct(Produto product) {
        /* Conecta-se a serviço externo de logística para enviar o produto */
        System.out.println("  [Remessa]   " + product.name + " enviado para o endereço do cliente");
    }
}
