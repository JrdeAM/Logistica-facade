package logistica;

public class ServicoPagamento {

    public static boolean makePayment() {
        /* Conecta-se a um serviço externo para efetuar o pagamento */
        System.out.println("  [Pagamento] Conectando ao serviço externo... pagamento aprovado");
        return true;
    }
}
