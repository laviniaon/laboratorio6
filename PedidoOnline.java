package lab6q2;

public class PedidoOnline extends PedidoTemplate {

    @Override
    protected void processarPagamento(double total) {
        System.out.println("Processando pagamento via cartão de crédito no site: R$" + total);
    }

    @Override
    protected void decidirEntrega() {
        System.out.println("Enviando pedido via transportadora para o endereço cadastrado.");
    }
}