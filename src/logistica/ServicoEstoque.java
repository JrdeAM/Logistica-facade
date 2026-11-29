package logistica;

import java.util.Set;

public class ServicoEstoque {

    // Simula o banco de dados: ids dos produtos que têm estoque.
    private static final Set<Integer> PRODUTOS_EM_ESTOQUE = Set.of(1, 2, 3);

    public static boolean isAvailable(Produto product) {
        /* Verifica se o produto está disponível no estoque */
        boolean disponivel = PRODUTOS_EM_ESTOQUE.contains(product.productId);
        System.out.println("  [Estoque]   " + product.name
                + (disponivel ? " disponível" : " INDISPONÍVEL"));
        return disponivel;
    }
}
