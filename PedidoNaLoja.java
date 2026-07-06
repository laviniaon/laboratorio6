package lab6q2;

public class PedidoNaLoja extends PedidoTemplate {

    @Override
    protected void processarPagamento(double total) {
        System.out.println("Recebendo pagamento no caixa físico: R$" + total);
    }

    @Override
    protected void decidirEntrega() {
        System.out.println("Entregando sacola com o pedido diretamente ao cliente no balcão da loja.");
    }
}