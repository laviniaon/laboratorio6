package lab6q1;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("--- Preparando Café ---");
        Bebida meuCafe = new Cafe();
        meuCafe.prepararReceita();
        System.out.println();

        System.out.println("--- Preparando Capuccino ---");
        Bebida meuCapuccino = new Capuccino();
        meuCapuccino.prepararReceita();
        System.out.println();

        System.out.println("--- Preparando Chá ---");
        Bebida meuCha = new Cha();
        meuCha.prepararReceita();
    }
}