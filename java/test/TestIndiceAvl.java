import utp.transformerds.alumno.IndiceAvl;
import utp.transformerds.ds.Resultado;

public class TestIndiceAvl {
    private static boolean ordenado(Resultado[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1].id() >= a[i].id()) {
                return false;
            }
        }
        return true;
    }

    private static IndiceAvl con(long... ids) {
        IndiceAvl avl = new IndiceAvl();
        for (long id : ids) {
            avl.insertar(Datos.resultado(id));
        }
        return avl;
    }

    public static void ejecutar() {
        System.out.println("TestIndiceAvl");

        IndiceAvl vacio = new IndiceAvl();
        Check.igual(0, vacio.altura(), "altura de arbol vacio");
        Check.verdadero(vacio.buscar(1) == null && !vacio.eliminar(1), "buscar y eliminar en vacio");

        Check.igual(2, con(30, 20, 10).altura(), "rotacion LL");
        Check.igual(2, con(10, 20, 30).altura(), "rotacion RR");
        Check.igual(2, con(30, 10, 20).altura(), "rotacion LR");
        Check.igual(2, con(10, 30, 20).altura(), "rotacion RL");
        Check.verdadero(ordenado(con(30, 10, 20).enOrden()), "enOrden correcto tras LR");

        IndiceAvl avl = con(1);
        Resultado original = avl.buscar(1);
        Check.verdadero(!avl.insertar(Datos.resultado(1)) && avl.buscar(1) == original, "duplicado conserva el original");

        IndiceAvl grande = new IndiceAvl();
        int n = 1000;
        for (int i = 1; i <= n; i++) {
            grande.insertar(Datos.resultado(i));
        }
        Check.igual(n, grande.cantidad(), "cantidad tras 1000 inserciones");
        Check.verdadero(grande.altura() <= 1.44 * Math.log(n) / Math.log(2), "altura logaritmica con ids ascendentes");
        Check.verdadero(grande.buscar(777) != null && grande.buscar(5000) == null, "buscar en arbol grande");

        for (int i = 1; i <= n; i += 2) {
            Check.verdadero(grande.eliminar(i), "eliminar " + i);
        }
        Check.igual(500, grande.cantidad(), "cantidad tras eliminar impares");
        Check.verdadero(grande.altura() <= 1.44 * Math.log(500) / Math.log(2), "balanceado tras eliminar");
        Check.verdadero(ordenado(grande.enOrden()), "enOrden ascendente tras eliminar");
        Check.verdadero(!grande.eliminar(1), "eliminar inexistente devuelve false");
        Check.igual(grande.cantidad(), grande.enOrden().length, "cantidad coincide con enOrden");

        IndiceAvl raiz = con(2, 1, 3);
        Check.verdadero(raiz.eliminar(2) && raiz.enOrden().length == 2 && raiz.altura() == 2, "eliminar raiz con dos hijos");
    }
}
