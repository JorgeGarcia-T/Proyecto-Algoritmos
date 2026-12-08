import list.RepositorioEnlazado;
import tad.Muestra;

public class TestRepositorioEnlazado {
    private static Muestra m(int id) {
        return new Muestra(id, "texto " + id, id % 3);
    }

    private static RepositorioEnlazado con(int... ids) {
        RepositorioEnlazado r = new RepositorioEnlazado();
        for (int id : ids) {
            r.insertar(m(id));
        }
        return r;
    }

    private static boolean orden(RepositorioEnlazado r, int... ids) {
        Muestra[] v = r.recorrer();
        if (v.length != ids.length) {
            return false;
        }
        for (int i = 0; i < ids.length; i++) {
            if (v[i].getId() != ids[i]) {
                return false;
            }
        }
        return true;
    }

    public static void ejecutar() {
        System.out.println("TestRepositorioEnlazado");

        RepositorioEnlazado r = new RepositorioEnlazado();
        Check.verdadero(r.estaVacio(), "repositorio nuevo esta vacio");
        Check.igual(0, r.cantidad(), "cantidad inicial");
        Check.igual(0, r.recorrer().length, "recorrer vacio");
        Check.verdadero(r.buscar(1) == null, "buscar en vacio");
        Check.verdadero(!r.eliminar(1), "eliminar en vacio");

        r.insertar(m(1));
        Check.igual(1, r.cantidad(), "cantidad tras insertar");
        Check.verdadero(!r.estaVacio(), "no vacio tras insertar");
        Check.igual(1, r.buscar(1).getId(), "buscar tras insertar");

        Check.lanza(IllegalArgumentException.class, () -> r.insertar(null), "insertar null");
        Check.lanza(IllegalArgumentException.class, () -> r.insertar(m(1)), "insertar id repetido");
        Check.igual(1, r.cantidad(), "cantidad intacta tras fallos");

        RepositorioEnlazado a = con(1, 2, 3, 4, 5);
        Check.verdadero(orden(a, 1, 2, 3, 4, 5), "recorrer en orden de insercion");
        Check.verdadero(a.buscar(99) == null, "buscar inexistente");
        Check.igual(5, a.buscar(5).getId(), "buscar ultimo");

        Check.verdadero(a.eliminar(1), "eliminar inicio");
        Check.verdadero(orden(a, 2, 3, 4, 5), "orden tras eliminar inicio");
        Check.verdadero(a.eliminar(3), "eliminar medio");
        Check.verdadero(orden(a, 2, 4, 5), "orden tras eliminar medio");
        Check.verdadero(a.eliminar(5), "eliminar final");
        Check.verdadero(orden(a, 2, 4), "orden tras eliminar final");
        Check.verdadero(!a.eliminar(99), "eliminar inexistente");
        Check.igual(2, a.cantidad(), "cantidad tras eliminaciones");

        a.insertar(m(7));
        Check.verdadero(orden(a, 2, 4, 7), "insertar tras eliminar el final");
        a.insertar(m(3));
        Check.verdadero(a.buscar(3) != null, "reinsertar id eliminado");

        RepositorioEnlazado b = con(10, 20);
        b.eliminar(10);
        b.eliminar(20);
        Check.verdadero(b.estaVacio(), "vacio tras eliminar todo");
        Check.igual(0, b.recorrer().length, "recorrer tras vaciar");
        b.insertar(m(30));
        Check.verdadero(orden(b, 30), "reutilizable tras quedar vacio");

        RepositorioEnlazado c = con(1, 2, 3);
        c.eliminar(3);
        c.insertar(m(4));
        Check.verdadero(orden(c, 1, 2, 4), "puntero final correcto tras eliminar el ultimo");

        RepositorioEnlazado grande = new RepositorioEnlazado();
        for (int i = 1; i <= 2000; i++) {
            grande.insertar(m(i));
        }
        Check.igual(2000, grande.cantidad(), "cantidad con 2000 muestras");
        Check.igual(2000, grande.recorrer().length, "recorrer 2000 muestras");
        Check.verdadero((grande.cantidad() == 0) == grande.estaVacio(), "invariante cantidad == 0 <=> estaVacio");
    }
}
