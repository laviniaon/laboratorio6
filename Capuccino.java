package lab6q1;

public class Capuccino extends Bebida {

    @Override
    protected void prepararBebida() {
        System.out.println("Passando o café expresso");
    }

    @Override
    protected void adicionarCondimentos() {
        System.out.println("Adicionando leite e canela");
    }
}