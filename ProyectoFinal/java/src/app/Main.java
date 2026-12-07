package app;

import array.ArregloEtiquetas;
import array.MatrizConfusion;
import stack_queue.ColaInferencia;
import stack_queue.PilaHistorial;
import tad.Prediccion;
import tad.Solicitud;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        String rutaEtiquetas = args.length > 0 ? args[0] : "data/sample/labels.txt";
        String rutaPredicciones = args.length > 1 ? args[1] : "data/sample/predictions_test.tsv";

        ArregloEtiquetas etiquetas = ArregloEtiquetas.desdeArchivo(rutaEtiquetas);
        ColaInferencia cola = new ColaInferencia();
        Clasificador clasificador = ClasificadorOffline.cargar(rutaPredicciones, cola);
        PilaHistorial historial = new PilaHistorial();
        MatrizConfusion matriz = new MatrizConfusion(etiquetas.tamano());

        System.out.println("Solicitudes en cola: " + cola.tamano());

        while (!cola.estaVacia()) {
            Solicitud s = cola.desencolar();
            Prediccion p = clasificador.clasificar(s);
            historial.apilar(p);
            matriz.registrar(p.getEtiquetaReal(), p.getEtiquetaPredicha());
            // TODO integrar IndiceAvl: indiceAvl.insertar(p);
        }

        System.out.println("Procesadas: " + matriz.total());
        System.out.printf("Accuracy: %.4f%n", matriz.accuracy());
        System.out.printf("Macro F1: %.4f%n", matriz.macroF1());

        System.out.println("Ultimas 3 predicciones (tope de la pila):");
        Prediccion[] ultimas = historial.ultimas(3);
        for (int i = 0; i < ultimas.length; i++) {
            Prediccion p = ultimas[i];
            System.out.println("  " + p.getTexto() + " -> " + etiquetas.obtener(p.getEtiquetaPredicha())
                    + " (real: " + etiquetas.obtener(p.getEtiquetaReal()) + ")");
        }

        System.out.println("Matriz de confusion (filas = real, columnas = predicho):");
        System.out.print(matriz.aTexto());
        matriz.exportarCsv("results/java_confusion_matrix.csv", etiquetas.comoArreglo());
        System.out.println("Exportada en results/java_confusion_matrix.csv");
    }
}
