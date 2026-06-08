package dam.ed;

public class Pila {
    private int tamaño = 0;
    private int limite;

    public Pila(int limite) {
        this.limite = limite;
    }

    public void apilar(String elemento) {
        tamaño++;
    }

    public int getTamaño() {
        return tamaño;
    }
}