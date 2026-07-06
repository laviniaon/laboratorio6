package lab6q2;

public class PedidoCriptomoedas extends PedidoTemplate {

    @Override
    protected void processarPagamento(double total) {
        System.out.println("Aguardando confirmação da transferência na blockchain: R$" + total);
    }

    @Override
    protected void decidirEntrega() {
        System.out.println("Liberando link para download ou acesso ao produto digital no email.");
    }
}