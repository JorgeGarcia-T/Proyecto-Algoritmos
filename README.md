# TransformerDS

Proyecto final de Algoritmos y Estructuras de Datos (UTP). Un Transformer clasifica intenciones de un asistente inteligente en español (MASSIVE, es-ES) y las estructuras de datos propias organizan el sistema alrededor del modelo.

## Reparto del equipo

| Rol | Estructuras | Clases |
|---|---|---|
| A | TAD y lista enlazada | `tad/RepositorioMuestras`, `list/RepositorioEnlazado` |
| B | Cola, pila y matriz | `stack_queue/ColaInferencia`, `stack_queue/PilaHistorial`, `array/MatrizConfusion` (listas) |
| C | ABB y arreglo | `tree/IndiceAbb`, `array/ArregloEtiquetas` |
| D | AVL | `tree/IndiceAvl` |

Python (dataset, entrenamiento, evaluacion) es compartido: repartan `prepare_dataset.py`, `train.py` y `evaluate.py` para que todos tengan commits tecnicos.

## Estructura

```
docs/       tad_informal, tad_formal, arquitectura, complejidad
data/       sample/ (datos de ejemplo), processed/ (los genera prepare_dataset.py)
java/src/   tad, list, stack_queue, tree, array, app
java/test/  pruebas sin dependencias (Check + EjecutarPruebas)
python/     config, prepare_dataset, train, evaluate
results/    metrics.json, confusion_matrix.csv, predictions_test.tsv
```

## Ejecutar Java (JDK 11 o superior)

```
java/run.sh test        # pruebas  (Windows: java\run.bat test)
java/run.sh             # demo con data/sample (Windows: java\run.bat)
```

Con los datos reales:

```
java/run.sh data/processed/labels.txt results/predictions_test.tsv
```

## Ejecutar Python

```
pip install -r python/requirements.txt
python python/prepare_dataset.py
python python/train.py
python python/evaluate.py
```

Se ejecutan desde la raiz del repositorio. Se recomienda GPU (Google Colab sirve).

## Contrato entre Python y Java

`results/predictions_test.tsv`, separado por tabuladores, con encabezado:

```
id	texto	real	pred	score
```

`real` y `pred` son indices segun el orden de `data/processed/labels.txt`. Java lee ese archivo, encola cada solicitud en `ColaInferencia`, procesa en orden FIFO, apila cada resultado en `PilaHistorial` y llena `MatrizConfusion`. Su matriz debe coincidir con `results/confusion_matrix.csv` generada por scikit-learn.

## Integracion pendiente

- `Main`: llamar a `IndiceAvl.insertar(p)` cuando el AVL este listo.
- Usar `RepositorioEnlazado` para cargar `train.tsv` y reportar tamanos de splits.
- Opcional: reemplazar `ClasificadorOffline` por uno que invoque Python en vivo.

## Convencion de commits

`feat(area): ...`, `fix(area): ...`, `test(area): ...`, `docs(area): ...`. Un commit, un cambio. Areas: `tad`, `list`, `queue`, `stack`, `matrix`, `abb`, `avl`, `dataset`, `model`.

Importante: el conjunto `test` nunca se usa en entrenamiento ni para elegir hiperparametros.
