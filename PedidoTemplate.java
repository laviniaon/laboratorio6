package lab6q2;

public abstract class PedidoTemplate {

    public final void processarPedido(int quantidade, double valorItem) {
        double total = quantidade * valorItem;
        System.out.println("Iniciando processamento do pedido. Total: R$" + total);
        processarPagamento(total);
        decidirEntrega();
        System.out.println("Pedido finalizado!\n");
    }

    protected abstract void processarPagamento(double total);
    protected abstract void decidirEntrega();
}