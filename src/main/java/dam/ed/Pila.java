package dam.ed;

public class Pila {
    private int tamaño = 0;
    private int limite;

    public Pila(int limite) {
        this.limite = limite;
    }

    public void apilar(String elemento) throws Exception {
        if (tamaño >= limite) {
            throw new Exception("Desbordamiento: La pila está llena");
        }
        tamaño++;
    }

    public int getTamaño() {
        return tamaño;
    }
}