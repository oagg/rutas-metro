# Rutas de metro

Proyecto académico de Estructuras de Datos que modela estaciones de metro mediante un grafo dirigido en Java y reconstruye rutas usando búsquedas **BFS** (amplitud) y **DFS** (profundidad).

## Qué hace

- Representa cada estación con nombre, código y capacidad.
- Modela conexiones dirigidas entre estaciones.
- Explora las estaciones alcanzables con BFS y DFS.
- Reconstruye un camino usando las aristas de descubrimiento del recorrido.
- Muestra por consola una ruta desde la estación A hasta la estación F.

BFS encuentra una ruta con el menor número de conexiones en este grafo sin pesos. DFS encuentra una ruta, pero no garantiza que sea la más corta. El modelo no calcula tiempos, tarifas ni distancias.

## Red del ejemplo

```text
A ──→ B ──→ D ──→ F
└──→ C ──→ E
```

Las conexiones tienen un único sentido. La ruta de A a F es `A → B → D → F`.

## Requisitos

- JDK 17 o superior.
- Maven 3.6.3 o superior para la opción Maven.

No requiere bibliotecas externas durante la ejecución.

## Ejecutar con Maven

```sh
mvn clean package
java -jar target/rutas-metro-1.0.0.jar
```

## Ejecutar sin Maven

Desde la raíz del repositorio, en macOS o Linux:

```sh
mkdir -p out
javac --release 17 -encoding UTF-8 -d out src/main/java/TDA/*.java src/main/java/EstudiosIndependientes/*.java
java -cp out EstudiosIndependientes.EstudioIndependiente6
```

Salida esperada:

```text
DFS: Camino desde la Estacion A a la Estacion F
Ruta A-B
Ruta B-D
Ruta D-F

BFS: Camino desde la Estacion A a la Estacion F
Ruta A-B
Ruta B-D
Ruta D-F
```

## Verificar los recorridos

```sh
sh scripts/test.sh
```

Las comprobaciones cubren una ruta mínima con BFS, un camino válido con DFS, ciclos, una estación inalcanzable, el sentido de las conexiones y origen igual a destino. No requieren dependencias de pruebas.

## Organización

- `src/main/java/EstudiosIndependientes/EI6Metro.java`: modelo de estación.
- `src/main/java/EstudiosIndependientes/EI6RutasDeMetro.java`: BFS, DFS y reconstrucción del camino.
- `src/main/java/EstudiosIndependientes/EstudioIndependiente6.java`: demostración ejecutable.
- `src/main/java/TDA/`: once clases e interfaces auxiliares de grafos, mapas y listas del material local del curso.
- `src/test/java/EstudiosIndependientes/RutasMetroTest.java`: comprobaciones ejecutables.

## Procedencia y alcance

Extraído del ejercicio 6 de `ED_1429` del curso de Estructuras de Datos. Para hacerlo ejecutable se activaron las llamadas a BFS y DFS y se sustituyó `LinkedHashMap` por `TDA.ProbeHashMap`, compatible con las firmas del ejercicio.

Las estructuras de `TDA` se conservan del material local del curso. La carpeta original incluye una referencia al código de *Data Structures and Algorithms in Java*, sexta edición, de Goodrich, Tamassia y Goldwasser. Consulta [REFERENCIAS.md](REFERENCIAS.md) para el contexto; este repositorio no presenta esas estructuras como implementaciones originales del autor del proyecto.

Es una demostración de consola con datos en memoria, sin interfaz interactiva ni persistencia. La reconstrucción espera el mapa de descubrimiento producido por un recorrido desde el mismo origen; devuelve una lista vacía si el destino no fue descubierto o coincide con el origen. La verificación cubre los recorridos del ejercicio, no todas las operaciones auxiliares de `TDA`.
