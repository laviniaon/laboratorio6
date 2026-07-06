package lab6q1;

public class Cha extends Bebida {

    @Override
    protected void prepararBebida() {
        System.out.println("Mergulhando o sachê de chá na água");
    }

    @Override
    protected void adicionarCondimentos() {
        System.out.println("Adicionando limão e canela");
    }
}