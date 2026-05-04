package listas;

public class NodoDoble<T> {
    public T dato;
    public NodoDoble<T> prev;
    public NodoDoble<T> next;

    public NodoDoble(T dato) {
        this.dato = dato;
        this.prev = null;
        this.next = null;
    }
}
