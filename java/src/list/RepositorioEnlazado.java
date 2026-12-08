package list;

import tad.Muestra;
import tad.RepositorioMuestras;

public class RepositorioEnlazado implements RepositorioMuestras {

    private static class Nodo {
        Muestra dato;
        Nodo siguiente;

        Nodo(Muestra dato) {
            this.dato = dato;
        }
    }

    private Nodo inicio;
    private Nodo fin;
    private int cantidad;

    @Override
    public void insertar(Muestra m) {
        // TODO pre: m != null y no existe m.getId(); post: cantidad' = cantidad + 1
        throw new UnsupportedOperationException("TODO: insertar");
        if (m == null) {
            throw new IllegalArgumentException("La muestra no puede ser null");
        }
        if (buscar(m.getId()) != null) {
            throw new IllegalArgumentException("Ya existe una muestra con id " + m.getId());
        }
        Nodo nuevo = new Nodo(m);
        if (inicio == null) {
            inicio = nuevo;
        } else {
            fin.siguiente = nuevo;
        }
        fin = nuevo;
        cantidad++;

    
    }

    @Override
    public boolean eliminar(int id) {
        // TODO eliminar por id (inicio, medio, final); devolver false si no existe
        throw new UnsupportedOperationException("TODO: eliminar");
    }

    @Override
    public Muestra buscar(int id) {
        // TODO recorrer nodos; devolver null si no existe
        throw new UnsupportedOperationException("TODO: buscar");
        Nodo actual = inicio;
        while (actual != null) {
            if (actual.dato.getId() == id) {
                return actual.dato;
             }
             actual = actual.siguiente;
        }
        return null;


    
    }

    @Override
    public Muestra[] recorrer() {
        // TODO devolver las muestras en orden de insercion
        throw new UnsupportedOperationException("TODO: recorrer");
        Muestra[] resultado = new Muestra[cantidad];
        Nodo actual = inicio;
        int i = 0;
        while (actual != null) {
            resultado[i++] = actual.dato;
            actual = actual.siguiente;
        }
        return resultado;
    }

    @Override
    public int cantidad() {
        return cantidad;
    }

    @Override
    public boolean estaVacio() {
        return cantidad == 0;
    }
}
