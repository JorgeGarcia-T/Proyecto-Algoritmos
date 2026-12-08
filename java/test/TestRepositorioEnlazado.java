import list.RepositorioEnlazado;
import tad.Muestra;

public class TestRepositorioEnlazado {
    public static void ejecutar() {
        System.out.println("TestRepositorioEnlazado");

        RepositorioEnlazado repo = new RepositorioEnlazado();
        Check.verdadero(repo.estaVacio(), "repositorio nuevo esta vacio");
        Check.igual(0, repo.cantidad(), "cantidad inicial");
        Check.igual(0, repo.recorrer().length, "recorrer vacio");

        repo.insertar(new Muestra(1, "pon una alarma", 0));
        Check.igual(1, repo.cantidad(), "cantidad tras primer insertar");
        Check.verdadero(!repo.estaVacio(), "ya no esta vacio");

        Check.lanza(IllegalArgumentException.class,
                () -> repo.insertar(new Muestra(1, "otro texto", 2)), "insertar id repetido");
        Check.lanza(IllegalArgumentException.class, () -> repo.insertar(null), "insertar null");
        Check.igual(1, repo.cantidad(), "cantidad no cambia tras insertar invalido");

        repo.insertar(new Muestra(2, "como esta el clima", 1));
        repo.insertar(new Muestra(3, "sube el volumen", 2));
        repo.insertar(new Muestra(4, "apaga la luz", 3));

        Muestra[] orden = repo.recorrer();
        Check.igual(4, orden.length, "recorrer devuelve 4");
        Check.igual(1, orden[0].getId(), "orden de insercion: primero");
        Check.igual(2, orden[1].getId(), "orden de insercion: segundo");
        Check.igual(4, orden[3].getId(), "orden de insercion: ultimo");
    }
}