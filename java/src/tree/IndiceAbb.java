package tree;

import tad.Prediccion;

public class IndiceAbb {

    private static class Nodo {
        int clave;
        Prediccion valor;
        Nodo izq;
        Nodo der;

        Nodo(int clave, Prediccion valor) {
            this.clave = clave;
            this.valor = valor;
        }
    }

    private Nodo raiz;
    private int cantidad;

    public void insertar(Prediccion p) {
        if (p == null) {
            throw new IllegalArgumentException("La prediccion no puede ser null");
        }
        int clave = p.getId();
        if (raiz == null) {
            raiz = new Nodo(clave, p);
            cantidad++;
            return;
        }
        Nodo actual = raiz;
        while (true) {
            if (clave == actual.clave) {
                throw new IllegalArgumentException("Ya existe una prediccion con id " + clave);
            }
            if (clave < actual.clave) {
                if (actual.izq == null) {
                    actual.izq = new Nodo(clave, p);
                    break;
                }
                actual = actual.izq;
            } else {
                if (actual.der == null) {
                    actual.der = new Nodo(clave, p);
                    break;
                }
                actual = actual.der;
            }
        }
        cantidad++;
    }

    public Prediccion buscar(int id) {
        Nodo actual = raiz;
        while (actual != null) {
            if (id == actual.clave) {
                return actual.valor;
            }
            actual = id < actual.clave ? actual.izq : actual.der;
        }
        return null;
    }

    public boolean eliminar(int id) {
        // TODO casos: hoja, un hijo, dos hijos (sucesor inorden)
        throw new UnsupportedOperationException("TODO: eliminar");
    }

    public Prediccion[] recorridoInorden() {
        // TODO devolver predicciones ordenadas por id
        throw new UnsupportedOperationException("TODO: recorridoInorden");
    }

    public int altura() {
        // TODO altura del arbol (vacio = 0)
        throw new UnsupportedOperationException("TODO: altura");
    }

    public int cantidad() {
        return cantidad;
    }
}
