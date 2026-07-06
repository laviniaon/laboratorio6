package lab6q1;

public class Cafe extends Bebida {

    @Override
    protected void prepararBebida() {
        System.out.println("Passando o café");
    }

    @Override
    protected void adicionarCondimentos() {
        System.out.println("Adicionando açúcar");
    }
}