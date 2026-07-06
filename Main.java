package lab6q2;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("--- Pedido Online ---");
        PedidoTemplate pedido1 = new PedidoOnline();
        pedido1.processarPedido(3, 40.0);
        
        System.out.println("--- Pedido na Loja Física ---");
        PedidoTemplate pedido2 = new PedidoNaLoja();
        pedido2.processarPedido(1, 150.0);
        
        System.out.println("--- Pedido com Criptomoeda ---");
        PedidoTemplate pedido3 = new PedidoCriptomoedas();
        pedido3.processarPedido(10, 20.0);
    }
}
/*
 * Resposta questão 2
 * O padrão Template Method utiliza herança. Ele define o esqueleto de um algoritmo 
 * em uma classe base, delegando a implementação de passos específicos para as 
 * subclasses em tempo de compilação.
 * 
 * Já o padrão Decorator utiliza composição. Ele permite adicionar novas responsabilidades 
 * ou comportamentos a um objeto dinamicamente em tempo de execução, "embrulhando-o" 
 * em classes decoradoras, sem alterar a estrutura da classe base.
 */