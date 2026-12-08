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
        raiz = insertar(raiz, p);
    }

    private Nodo insertar(Nodo nodo, Prediccion p) {
        if (nodo == null) {
            cantidad++;
            return new Nodo(p.getId(), p);
        }
        if (p.getId() < nodo.clave) {
            nodo.izq = insertar(nodo.izq, p);
        } else if (p.getId() > nodo.clave) {
            nodo.der = insertar(nodo.der, p);
        } else {
            throw new IllegalArgumentException("Ya existe una prediccion con id " + p.getId());
        }
        return rebalancear(nodo);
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
