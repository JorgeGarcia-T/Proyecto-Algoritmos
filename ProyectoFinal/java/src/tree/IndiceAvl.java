package tree;

import tad.Prediccion;

public class IndiceAvl {

    private static class Nodo {
        int clave;
        Prediccion valor;
        Nodo izq;
        Nodo der;
        int altura = 1;

        Nodo(int clave, Prediccion valor) {
            this.clave = clave;
            this.valor = valor;
        }
    }

    private Nodo raiz;
    private int cantidad;

    public void insertar(Prediccion p) {
        // TODO insertar como ABB y rebalancear (factor de balance, rotaciones, alturas)
        throw new UnsupportedOperationException("TODO: insertar");
    }

    public Prediccion buscar(int id) {
        // TODO devolver null si no existe
        throw new UnsupportedOperationException("TODO: buscar");
    }

    public boolean eliminar(int id) {
        // TODO eliminar y rebalancear
        throw new UnsupportedOperationException("TODO: eliminar");
    }

    public Prediccion[] recorridoInorden() {
        // TODO devolver predicciones ordenadas por id
        throw new UnsupportedOperationException("TODO: recorridoInorden");
    }

    public int altura() {
        return raiz == null ? 0 : raiz.altura;
    }

    public int cantidad() {
        return cantidad;
    }
}
