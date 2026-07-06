package lab6q1;

public abstract class Bebida {
    
    public final void prepararReceita() {
        aquecerAgua();
        prepararBebida();
        colocarNaXicara();
        adicionarCondimentos();
    }

    private void aquecerAgua() {
        System.out.println("Aquecendo a água");
    }

    private void colocarNaXicara() {
        System.out.println("Colocando a bebida na xícara");
    }

    protected abstract void prepararBebida();
    protected abstract void adicionarCondimentos();
}