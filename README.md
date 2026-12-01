# Logística — padrão Facade

Simulação do processamento de pedidos de uma loja virtual usando o padrão
**Facade** para esconder os serviços de estoque, pagamento e remessa.

O histórico de commits conta a evolução da solução, um commit por passo.
O uso de IA está documentado em [`docs/USO-DA-IA.md`](docs/USO-DA-IA.md).

## Estrutura

```
TesteLogistica (cliente)
        │  processarPedido(produto)
        ▼
   PedidoFacade
        ├── 1. ServicoEstoque.isAvailable(produto)   -> sem estoque? para
        ├── 2. ServicoPagamento.makePayment()        -> recusado?   para
        └── 3. ServicoRemessa.shipProduct(produto)
```

O cliente conhece apenas `PedidoFacade` e `Produto`. A ordem dos passos e as
regras de interrupção ficam dentro da fachada.

## Como rodar

No VS Code (com o *Extension Pack for Java*): abra a pasta, confie nela
(**Trust**) e clique em **Run** acima do `main` de `TesteLogistica.java`.

Pelo terminal:

```bash
javac -d bin src/logistica/*.java
java -cp bin logistica.TesteLogistica
```
