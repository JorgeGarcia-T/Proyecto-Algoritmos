# Complejidad (Big O)

n = elementos almacenados, k = numero de clases.

## ColaInferencia (lista enlazada con frente y fondo)
| Operacion | Tiempo | Espacio extra |
|---|---|---|
| encolar | O(1) | O(1) |
| desencolar | O(1) | O(1) |
| verFrente | O(1) | O(1) |
| tamano, estaVacia | O(1) | O(1) |
| vaciar | O(1) | O(1) |

Se mantiene un puntero al fondo; sin el, encolar seria O(n).

## PilaHistorial (lista enlazada con tope)
| Operacion | Tiempo | Espacio extra |
|---|---|---|
| apilar | O(1) | O(1) |
| desapilar | O(1) | O(1) |
| verTope | O(1) | O(1) |
| ultimas(k) | O(min(k, n)) | O(min(k, n)) |
| tamano, estaVacia, vaciar | O(1) | O(1) |

## MatrizConfusion (int[k][k])
| Operacion | Tiempo | Espacio extra |
|---|---|---|
| registrar, obtener | O(1) | O(1) |
| aciertos, accuracy | O(k) | O(1) |
| soporte, predichos, precision, recall, f1 | O(k) | O(1) |
| macroF1 | O(k^2) | O(1) |
| exportarCsv, aTexto | O(k^2) | O(1) |

Espacio total de la estructura: O(k^2).

## RepositorioEnlazado (lista enlazada simple con inicio y fin)
| Operacion | Tiempo | Espacio extra |
|---|---|---|
| insertar | O(n) por verificar id unico; el enlace al final es O(1) | O(1) |
| eliminar | O(n) | O(1) |
| buscar | O(n) | O(1) |
| recorrer | O(n) | O(n) por el arreglo devuelto |
| cantidad, estaVacio | O(1) | O(1) |


Se mantiene un puntero al fin: sin el, enlazar al final tambien seria O(n).


## Pendientes del equipo

- ArregloEtiquetas: indiceDe es O(k) por busqueda lineal.
- IndiceAbb: promedio O(log n), peor caso O(n) con ids ascendentes.
- IndiceAvl: O(log n) garantizado.
