# Lista Doblemente Enlazada - Ejercicio 2

## Descripción del Ejercicio

Este programa implementa una **lista doblemente enlazada** en Java que cumple con los siguientes requisitos del Ejercicio 2:

1. ✅ **Inserción al final**: Permite agregar elementos al final de la lista
2. ✅ **Recorrido bidireccional**:
   - Desde el primer nodo hasta el último
   - Desde el último nodo hasta el primero
3. ✅ **Validación estructural**: Verifica que todos los enlaces dobles (anterior y siguiente) estén correctamente asignados

## Estructura del Proyecto

```
ListasDoblesEjercicio2/
├── src/main/java/com/mycompany/listasdoblesejercicio2/
│   ├── Nodo.java                    # Clase que representa un nodo de la lista
│   ├── ListaDoble.java              # Implementación de la lista doblemente enlazada
│   └── ListasDoblesEjercicio2.java  # Clase principal con menú interactivo
├── pom.xml                          # Configuración de Maven
└── README.md                        # Este archivo
```

## Clases Implementadas

### 1. Clase `Nodo`
Representa un nodo de la lista con:
- `int dato`: El valor almacenado
- `Nodo anterior`: Referencia al nodo anterior
- `Nodo siguiente`: Referencia al nodo siguiente

### 2. Clase `ListaDoble`
Implementa la lista doblemente enlazada con los siguientes métodos:

#### Métodos Principales:
- `insertarAlFinal(int dato)`: Inserta un nuevo nodo al final de la lista
  - Maneja correctamente el caso de lista vacía
  - Actualiza los punteros `anterior` y `siguiente` apropiadamente

- `recorrerAdelante()`: Recorre la lista desde el inicio hasta el final
  - Muestra cada elemento con su posición

- `recorrerAtras()`: Recorre la lista desde el final hasta el inicio
  - Aprovecha el enlace `anterior` para navegar en reversa

- `validarEstructura()`: Valida la integridad de la lista
  - Verifica que la cabeza no tenga nodo anterior
  - Verifica que la cola no tenga nodo siguiente
  - Confirma que cada enlace `siguiente` tiene su correspondiente `anterior`
  - Valida que ambos recorridos cuenten la misma cantidad de nodos

#### Métodos Auxiliares:
- `estaVacia()`: Verifica si la lista está vacía
- `obtenerTamanio()`: Retorna la cantidad de nodos en la lista

### 3. Clase `ListasDoblesEjercicio2`
Clase principal con menú interactivo que permite:
1. Insertar elemento al final
2. Recorrer lista (Inicio → Final)
3. Recorrer lista (Final → Inicio)
4. Validar estructura de la lista
5. Mostrar información de la lista
6. Salir

## Cómo Ejecutar el Programa

### Opción 1: Usando NetBeans
1. Abrir NetBeans
2. File → Open Project
3. Navegar a `C:\Users\Usuario\Documents\GitHub\Parallel-and-Distributed-Programming\laboratorio4\ListasDoblesEjercicio2`
4. Click derecho en el proyecto → Run

### Opción 2: Usando Maven (línea de comandos)
```bash
cd "C:\Users\Usuario\Documents\GitHub\Parallel-and-Distributed-Programming\laboratorio4\ListasDoblesEjercicio2"
mvn clean compile
mvn exec:java
```

### Opción 3: Compilación manual con javac
```bash
cd "C:\Users\Usuario\Documents\GitHub\Parallel-and-Distributed-Programming\laboratorio4\ListasDoblesEjercicio2\src\main\java"
javac com/mycompany/listasdoblesejercicio2/*.java
java com.mycompany.listasdoblesejercicio2.ListasDoblesEjercicio2
```

## Ejemplo de Uso

```
==============================================
     LISTA DOBLEMENTE ENLAZADA - EJERCICIO 2
==============================================
1. Insertar elemento al final
2. Recorrer lista (Inicio → Final)
3. Recorrer lista (Final → Inicio)
4. Validar estructura de la lista
5. Mostrar información de la lista
6. Salir
==============================================
Seleccione una opción: 1

Ingrese el valor a insertar: 10
Nodo 10 insertado como primer elemento de la lista.

Seleccione una opción: 1
Ingrese el valor a insertar: 20
Nodo 20 insertado al final de la lista.

Seleccione una opción: 2

=== Recorrido desde el INICIO hacia el FINAL ===
Posición 1: 10
Posición 2: 20
==============================================

Seleccione una opción: 3

=== Recorrido desde el FINAL hacia el INICIO ===
Posición 1: 20
Posición 2: 10
==============================================

Seleccione una opción: 4

=== Validando estructura de la lista ===
✓ La cabeza no tiene nodo anterior.
✓ Todos los enlaces SIGUIENTE → ANTERIOR están correctos.
✓ La cola no tiene nodo siguiente.
✓ Todos los enlaces ANTERIOR → SIGUIENTE están correctos.
✓ Ambos recorridos cuentan 2 nodo(s).

¡ESTRUCTURA VÁLIDA! La lista está correctamente enlazada.
==========================================
```

## Conceptos Importantes Implementados

### Ventajas de la Lista Doble
1. **Eliminación O(1)**: Si tienes referencia al nodo, puedes eliminarlo sin recorrer
2. **Inserción bidireccional**: Puedes insertar antes o después de cualquier nodo eficientemente
3. **Navegación bidireccional**: Puedes recorrer en ambas direcciones

### Validación de Estructura
El método `validarEstructura()` es crucial porque verifica:
- Consistencia de enlaces: cada `nodo.siguiente.anterior == nodo`
- Integridad de extremos: cabeza y cola correctamente configurados
- Ausencia de ciclos o enlaces rotos

## Requisitos del Sistema

- Java 24 o superior
- Maven 3.x (opcional, para compilación con Maven)
- NetBeans IDE (recomendado)

## Autor

**Usuario**
Laboratorio 4 - Estructuras de Datos y Algoritmos
Universidad Latinoamericana de Ciencia y Tecnología (ULACIT)

## Referencias

- Liang, Y. D. (2022). Introduction to Java programming and data structures
- Material del curso: Lista doble en java.pdf
- Sílabo del curso: SILABO (6).pdf
