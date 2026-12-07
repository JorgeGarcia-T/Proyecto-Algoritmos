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
        // TODO clave = p.getId(); rechazar claves repetidas
        throw new UnsupportedOperationException("TODO: insertar");
    }

    public Prediccion buscar(int id) {
        // TODO devolver null si no existe
        throw new UnsupportedOperationException("TODO: buscar");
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
