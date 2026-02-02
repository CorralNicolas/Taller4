package aed;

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


import java.util.*;

// Todos los tipos de datos "Comparables" tienen el método compareTo()
// elem1.compareTo(elem2) devuelve un entero. Si es mayor a 0, entonces elem1 > elem2
public class ABB<T extends Comparable<T>> {
    // Agregar atributos privados del Conjunto
    private Nodo raiz;
    private int cardinal;

    private class Nodo {
        T valor;
        Nodo padre = null;
        Nodo hijoizquierda = null;
        Nodo hijoderecha= null; 

        Nodo (T V){
            valor = V;
        }
    }

    public ABB() {
        this.cardinal = 0;
        this.raiz = null;
    }

    public int cardinal() {
        return cardinal;
    }

    public T minimo(){
        Nodo actual = raiz;
        while (actual.hijoizquierda != null){
            actual = actual.hijoizquierda;
        }
        return actual.valor;
    }

    public T maximo(){
        Nodo actual = raiz;
        while (actual.hijoderecha != null){
            actual = actual.hijoderecha;
        }
        return actual.valor;
    }

    public void insertar(T elem){
        Nodo nuevo = new Nodo(elem);
        if (raiz == null) {
            raiz = nuevo;
        }
        else{
            if (nuevo.valor.compareTo(raiz.valor) < 0 && raiz.hijoizquierda == null){
            raiz.hijoizquierda = nuevo;
            nuevo.padre = raiz;
        }
            else if (nuevo.valor.compareTo(raiz.valor) > 0 && raiz.hijoderecha == null){
            raiz.hijoderecha = nuevo;
            nuevo.padre = raiz;
        }
        else{
            Nodo actual = raiz;
            while (actual != null){
                if (nuevo.valor.compareTo(actual.valor) < 0 && actual.hijoizquierda == null){
                    nuevo.padre = actual;
                    actual.hijoizquierda = nuevo;
                    cardinal = cardinal +1;
                    return;
                }
                else if (nuevo.valor.compareTo(actual.valor) > 0 && actual.hijoderecha == null){
                    nuevo.padre = actual;
                    actual.hijoderecha = nuevo;
                    cardinal = cardinal +1;
                    return;
                }
                else if (nuevo.valor.compareTo(actual.valor) > 0 && actual.hijoderecha != null){
                     actual = actual.hijoderecha;
                }
                else if (nuevo.valor.compareTo(actual.valor) < 0 && actual.hijoizquierda != null){
                    actual = actual.hijoizquierda;
                }
                else{
                    return;
                }
            }
        }
        }
        
    cardinal = cardinal + 1;
    }

    public boolean pertenece(T elem){
        if (raiz == null){
            return false;
        }
        else{
            Nodo actual = raiz;
        while (actual != null){
            if (actual.valor.compareTo(elem) == 0){
                return true;
            }
            else{
                if (actual.valor.compareTo(elem) > 0 && actual.hijoizquierda != null){
                    actual = actual.hijoizquierda;
                }
                else if (actual.valor.compareTo(elem) < 0 && actual.hijoderecha != null){
                    actual = actual.hijoderecha;
                }
                else if (actual.valor.compareTo(elem) > 0 && actual.hijoizquierda == null){
                    return false;
                }
                else if (actual.valor.compareTo(elem) < 0 && actual.hijoderecha == null){
                    return false;
                }
                else if (actual.hijoderecha == null && actual.hijoizquierda == null){
                    return actual.valor.compareTo(elem) == 0;
                }
                }
            }
        }
        return false;
    }

    public void eliminar(T elem){
        if (raiz == null){
            return;
        }
        else{
            Nodo actual = raiz;
            Nodo papa = null;
            while (actual.valor.compareTo(elem) != 0 || actual == null){
                if (actual.valor.compareTo(elem) > 0){
                    papa = actual;
                    actual = actual.hijoizquierda;
                }
                else{
                    papa = actual;
                    actual = actual.hijoderecha;
                }
            }
            if (actual.hijoderecha == null && actual.hijoizquierda == null){
                if (papa.valor.compareTo(actual.valor) > 0){
                    papa.hijoizquierda = null;
                    actual = null;
                }
                else{
                    papa.hijoderecha = null;
                    actual = null;

                }
            }
            else if (actual.hijoderecha != null && actual.hijoizquierda == null){
                if (papa.valor.compareTo(actual.valor) > 0){
                    actual.hijoderecha.padre = papa;
                    papa.hijoizquierda = actual.hijoderecha;
                    actual = null;
                }
                else{
                    actual.hijoderecha.padre = papa;
                    papa.hijoderecha = actual.hijoderecha;
                    actual = null;
                }
            }
            else if (actual.hijoderecha == null && actual.hijoizquierda != null){
                if (papa.valor.compareTo(actual.valor) > 0){
                    actual.hijoizquierda.padre = papa;
                    papa.hijoizquierda = actual.hijoderecha;
                    actual = null;
                }
                else{
                    actual.hijoizquierda.padre = papa;
                    papa.hijoderecha = actual.hijoderecha;
                    actual = null;
                }
            }
            else if (actual.hijoderecha != null && actual.hijoizquierda != null){
                Nodo papa2 = actual;
                actual = actual.hijoizquierda;
                while(actual.hijoderecha != null){
                    papa2 = actual;
                    actual = actual.hijoderecha;
                }
                papa2.hijoderecha = null;
                actual.padre = papa;
                papa.hijoderecha = actual;
                 = null;
            }
            }
        cardinal = cardinal - 1;
        }

    public String toString(){
        throw new UnsupportedOperationException("No implementada aun");
    }

    public class ABB_Iterador {
        private Nodo actual;

        public boolean haySiguiente() {            
            throw new UnsupportedOperationException("No implementada aun");
        }
    
        public T siguiente() {
            throw new UnsupportedOperationException("No implementada aun");
        }
    }

    public ABB_Iterador iterador() {
        return new ABB_Iterador();
    }

}
