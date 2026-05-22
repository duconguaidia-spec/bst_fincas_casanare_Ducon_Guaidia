# Sistema BST — FEDEGÁN Casanare

Módulo de gestión de fincas ganaderas del departamento de Casanare implementado con un Árbol Binario de Búsqueda (BST) en Java, desarrollado para la Federación Colombiana de Ganaderos (FEDEGÁN) en el programa de Ingeniería de Sistemas de Uniremington.

---

## Estructura del proyecto

```
├── NodoBST.java    # Representa cada finca como nodo del árbol
├── ArbolBST.java   # Lógica del BST: inserción, búsqueda y recorridos
└── Main.java       # Menú interactivo, punto de entrada del programa
```

---

## Descripción de clases

### `NodoBST`
Representa una finca ganadera registrada como nodo dentro del árbol.

| Atributo | Tipo | Descripción |
|---|---|---|
| `codigoICA` | `int` | Código único asignado por el ICA (clave de búsqueda) |
| `nombreFinca` | `String` | Nombre de la finca ganadera |
| `municipio` | `String` | Municipio del departamento de Casanare |
| `izquierdo` | `NodoBST` | Referencia al hijo izquierdo (códigos menores) |
| `derecho` | `NodoBST` | Referencia al hijo derecho (códigos mayores) |

---

### `ArbolBST`
Gestiona todas las operaciones sobre el árbol.

| Método | Descripción | Complejidad |
|---|---|---|
| `insertar(codigo, nombre, municipio)` | Agrega una nueva finca al árbol | O(log n) promedio / O(n) peor caso |
| `buscar(codigo)` | Retorna el nodo con el código ICA indicado | O(log n) promedio / O(n) peor caso |
| `preOrden()` | Recorre Raíz → Izquierdo → Derecho | O(n) |
| `inOrden()` | Recorre Izquierdo → Raíz → Derecho | O(n) |
| `postOrden()` | Recorre Izquierdo → Derecho → Raíz | O(n) |
| `altura()` | Retorna la altura máxima del árbol | O(n) |
| `contarNodos()` | Retorna el total de fincas registradas | O(n) |

---

### `Main`
Menú interactivo que permite al usuario operar el sistema desde la consola.

| Opción | Función |
|---|---|
| 1 | Insertar una finca (código, nombre, municipio) |
| 2 | Insertar múltiples fincas |
| 3 | Buscar finca por código ICA |
| 4 | Recorrido PreOrden |
| 5 | Recorrido InOrden |
| 6 | Recorrido PostOrden |
| 7 | Mostrar altura y total de fincas |
| 8 | Salir |

---

## Fincas del caso práctico

Secuencia de inserción oficial (jornada de vacunación aftosa — primer ciclo 2026):

`50, 30, 70, 20, 40, 60, 80, 10, 25, 35, 45`

| Código ICA | Nombre de la finca | Municipio |
|---|---|---|
| 50 | Hato La Aurora | Hato Corozal |
| 30 | Finca El Encanto | Yopal |
| 70 | Hacienda La Esperanza | Aguazul |
| 20 | Finca San Isidro | Nunchía |
| 40 | Hato Caribayona | Paz de Ariporo |
| 60 | Finca Las Brisas | Tauramena |
| 80 | Hacienda La Palma | Maní |
| 10 | Finca El Porvenir | Pore |
| 25 | Finca Las Garzas | Trinidad |
| 35 | Hato La Cabaña | Orocué |
| 45 | Finca Buenavista | Monterrey |

---

## Recorridos y su uso práctico

| Recorrido | Resultado | Utilidad en FEDEGÁN |
|---|---|---|
| PreOrden | 50 30 20 10 25 40 35 45 70 60 80 | Exportar o clonar la estructura del árbol |
| InOrden | 10 20 25 30 35 40 45 50 60 70 80 | Reporte oficial ordenado por código ICA |
| PostOrden | 10 25 20 35 45 40 30 60 80 70 50 | Eliminar fincas del sistema de forma segura |

---

## Ejemplo de ejecución

```
    SISTEMA BST - FEDEGAN CASANARE

Registrando fincas (jornada de vacunacion aftosa - primer ciclo 2026)

Total fincas registradas: 11
Altura del BST:           4 niveles

Recorridos

PreOrden  [Raiz->Izq->Der]: 50 30 20 10 25 40 35 45 70 60 80
InOrden   [Izq->Raiz->Der]: 10 20 25 30 35 40 45 50 60 70 80
PostOrden [Izq->Der->Raiz]: 10 25 20 35 45 40 30 60 80 70 50

Busqueda por codigo ICA

Encontrado: Nodo[25 | Finca Las Garzas | Trinidad]
Encontrado: Nodo[45 | Finca Buenavista | Monterrey]
Codigo 99 no registrado.

Complejidad

  n=11 fincas
  O(log n)=3.46 comparaciones promedio
  O(n)=11 comparaciones peor caso
```

---

## Cómo compilar y ejecutar

**Requisito:** Java JDK 8 o superior.

```bash
# Compilar
javac NodoBST.java ArbolBST.java Main.java

# Ejecutar
java Main
```

---

## Complejidad temporal

| Operación | Caso promedio | Peor caso |
|---|---|---|
| Inserción | O(log n) | O(n) |
| Búsqueda | O(log n) | O(n) |
| Recorridos | O(n) | O(n) |

Con 11 fincas: log₂(11) ≈ 3.46 comparaciones promedio por búsqueda. El peor caso O(n) ocurre si los códigos se insertan en orden ascendente, convirtiendo el árbol en una lista enlazada de 11 nodos.

---

## Tecnologías

- Java sin dependencias externas
- Estructura de datos: Árbol Binario de Búsqueda (BST)
- Paradigma: programación orientada a objetos y recursividad
- Entrada de datos: Scanner con nextLine para evitar errores de buffer