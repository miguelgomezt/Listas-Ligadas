package listas;

public class ListaDobleCircular<P> {
    private NodoDoble<P> cabeza;
    private int tam;

    public ListaDobleCircular() {
        this.tam = 0;
        this.cabeza = null;
    }

    //Metodo insertar
    public void insertar(P elemento) {
        NodoDoble<P> nuevo = new NodoDoble<>(elemento);
        if (cabeza == null) {
            cabeza = nuevo;
            cabeza.next = cabeza;
            cabeza.prev = cabeza;
        } else {
            NodoDoble<P> ultimo = cabeza.prev;
            nuevo.next = cabeza;
            nuevo.prev = ultimo;
            ultimo.next = nuevo;
            cabeza.prev = nuevo;
        }
        tam++;
    }

    public int buscar(P dato) {
        if (cabeza == null) {
            return -1;
        }
            NodoDoble<P> actual = cabeza;
            int i = 0;

            do {
                if (actual.dato.equals(dato)) {
                    return i;
                }
                actual = actual.next;
                i++;
            } while (actual != cabeza);
            return -1;
        }
    public void recorrerDerecho(){
        if(cabeza == null){
            System.out.println("Lista vacia");
            return;
        }
        NodoDoble<P> actual = cabeza;

        do{
            System.out.println(actual.dato + "<->");
            actual = actual.next;
        }while(actual != cabeza);
        System.out.println("Circular");
    }

    public void recorrerReves(){
        if(cabeza == null){
            System.out.println("Lista vacia");
            return;
        }
        NodoDoble<P> actual = cabeza.prev;

        do{
            System.out.println(actual.dato + "<->");
            actual = actual.prev;
        }while (actual != cabeza.prev);
        System.out.println("Ciruclar");
    }

    public void insertarPosicion(P dato, int posicion){
        if(posicion<0 || posicion>tam){
            System.out.println("Posicion invalido");
            return;
        }
        if(posicion == 0){
            NodoDoble<P> nuevo = new NodoDoble<>(dato);
            if(cabeza == null){
                cabeza = nuevo;
                cabeza.next = cabeza;
                cabeza.prev = cabeza;
            }else{
                NodoDoble<P> ultimo = cabeza.prev;
                nuevo.next = cabeza;
                nuevo.prev = ultimo;

                ultimo.next = nuevo;
                cabeza.prev = nuevo;

                cabeza = nuevo;
            }
            tam++;
            return;
        }
        if(posicion == tam){
            insertar(dato);
            return;
        }
        NodoDoble<P> actual = cabeza;
        for(int i=0; i<posicion-1; i++){
            actual = actual.next;
        }
        NodoDoble<P> nuevo = new NodoDoble<>(dato);
        nuevo.prev = actual.prev;
        nuevo.next = actual;

        actual.prev.next = nuevo;
        actual.prev = nuevo;
        tam++;
    }
    public void eliminarPorDato(P dato) {
        if (cabeza == null) {
            System.out.println("Lista vacia");
            return;
        }
        NodoDoble<P> actual = cabeza;
        do {
            if (actual.dato.equals(dato)) {
                ///Un solo nodo
                if (actual.next == actual) {
                    cabeza = null;
                }
                ///Eliminar cabeza
            } else if (actual == cabeza) {
                NodoDoble<P> ultimo = cabeza.prev;
                cabeza = cabeza.next;

                cabeza.prev = ultimo;
                cabeza.next = cabeza;
            }
            /// Nodo intermedio o cola
            else {
                actual.prev.next = actual.next;
                actual.next.prev = actual.prev;
            }
            tam--;
            return;
        } while  (actual != cabeza);
        System.out.println("Not found");
    }
    public void eliminarPosicion(int posicion) {
        if (posicion < 0 || posicion > tam) {
            System.out.println("Posicion invalido");
            return;
        }
        if (cabeza == null) return;
        NodoDoble<P> actual = cabeza;
        for(int i=0; i<posicion-1; i++){
            actual = actual.next;
        }
        // Un solo nodo
        if (actual.next == actual) {
            cabeza = null;
        }
        // Eliminar cabeza
        else if(actual == cabeza) {
            NodoDoble<P> ultimo = cabeza.prev;
            cabeza = cabeza.next;
            cabeza.prev = ultimo;
            cabeza.next = cabeza;
        }
        // Nodo intermedio o cola
        else{
            actual.prev.next = actual.next;
            actual.next.prev = actual.prev;
        }
        tam--;
    }
}

//Todo buscar, recorrr derecho y reves, eliminar, insertar cualquier pos




