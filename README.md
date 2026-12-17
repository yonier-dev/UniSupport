<div align="center">

# 🎓 UniSupport

### Sistema de gestión de soporte técnico universitario

**Universidad del Valle · Ingeniería de Sistemas**  
Análisis y Diseño de Algoritmos I · 2026

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)
![License](https://img.shields.io/badge/Licencia-MIT-22C55E?style=for-the-badge)
![Estado](https://img.shields.io/badge/Estado-En_desarrollo-2563EB?style=for-the-badge)

[Descripción](#-descripción) ·
[Arquitectura](#-arquitectura) ·
[Estructuras](#-estructuras-de-datos) ·
[Ejecución](#-ejecución)

</div>

---

## 📖 Descripción

**UniSupport** es un sistema de gestión de solicitudes de soporte
técnico orientado a la comunidad universitaria, diseñado para
facilitar el registro, consulta, atención y seguimiento de
requerimientos de estudiantes, profesores y funcionarios.

El proyecto tiene como objetivo aplicar los conocimientos adquiridos
en la asignatura de Análisis y Diseño de Algoritmos I mediante la
implementación manual de estructuras de datos en Java.

## ✨ Funcionalidades previstas

| Opción | Funcionalidad |
|:---:|---|
| 01 | Registrar solicitudes con identificadores únicos |
| 02 | Buscar solicitudes por ID |
| 03 | Atender la siguiente solicitud pendiente |
| 04 | Cambiar el estado de una solicitud |
| 05 | Cancelar solicitudes |
| 06 | Consultar solicitudes por estado |
| 07 | Listar solicitudes ordenadas por ID |
| 08 | Consultar estadísticas generales |
| — | Persistencia local de registros |

## 🖥️ Interfaz de consola

```text
==================================================
 UniSupport
 Sistema de soporte tecnico universitario
--------------------------------------------------
 Registradas:  0
 Pendientes:   0
 En atencion:  0
 Resueltas:    0
 Canceladas:   0
--------------------------------------------------
 1. Registrar solicitud
 2. Buscar solicitud
 3. Atender siguiente
 4. Cambiar estado
 5. Cancelar solicitud
 6. Consultar por estado
 7. Listar solicitudes
 8. Estadisticas generales
 0. Salir
--------------------------------------------------
 Seleccione una opcion:
```

## 🛠️ Tecnologías

| Tecnología | Propósito |
|---|---|
| Java 21 | Lenguaje de programación |
| Git | Control de versiones |
| GitHub | Colaboración y alojamiento del repositorio |
| CSV | Persistencia local de solicitudes |
| Visual Studio Code | Entorno de desarrollo |

## 🏗️ Arquitectura

El proyecto utiliza una arquitectura modular que separa el modelo
de datos, las estructuras, la lógica del sistema, la interfaz
y la persistencia.

```mermaid
flowchart TD
    A[Main] --> B[MenuConsola]
    B --> C[GestorSolicitudes]
    C --> D[ArbolSolicitudes]
    C --> E[ColaSolicitudes]
    C --> F[ArchivoSolicitudes]
    D --> G[Solicitud]
    E --> G
    F --> G
    F --> H[(solicitudes.csv)]
```

### Organización del proyecto

```text
UniSupport/
├── datos/
│   └── .gitkeep
├── pruebas/
│   ├── PruebaArbol.java
│   ├── PruebaCola.java
│   └── PruebaSistema.java
├── src/
│   ├── estructuras/
│   │   ├── ArbolSolicitudes.java
│   │   └── ColaSolicitudes.java
│   ├── interfaz/
│   │   └── MenuConsola.java
│   ├── modelo/
│   │   ├── Solicitud.java
│   │   ├── EstadoSolicitud.java
│   │   ├── TipoSolicitante.java
│   │   └── TipoRequerimiento.java
│   ├── persistencia/
│   │   └── ArchivoSolicitudes.java
│   ├── servicio/
│   │   └── GestorSolicitudes.java
│   └── Main.java
├── .gitignore
├── LICENSE
└── README.md
```

### Responsabilidades de los módulos

| Módulo | Responsabilidad |
|---|---|
| `modelo` | Representación de las solicitudes y sus atributos |
| `estructuras` | Implementación de las estructuras de datos |
| `servicio` | Coordinación de las operaciones del sistema |
| `interfaz` | Interacción con el usuario mediante consola |
| `persistencia` | Lectura y escritura de registros |
| `pruebas` | Verificación del funcionamiento del sistema |
| `datos` | Almacenamiento local de solicitudes |

## 🌳 Estructuras de datos

### Árbol binario de búsqueda (ABB)

El árbol binario de búsqueda almacena todas las solicitudes
utilizando su identificador único como clave de organización.

Permite realizar búsquedas, inserciones y recorridos ordenados
sin depender de estructuras prediseñadas de Java.

```mermaid
graph TD
    A[583214] --> B[287755]
    A --> C[782415]
    B --> D[127856]
    B --> E[312558]
    C --> F[674276]
    C --> G[933418]
```

**Operaciones:**

- Insertar solicitudes.
- Buscar solicitudes mediante su ID.
- Realizar recorridos inorden.
- Consultar la cantidad de registros.
- Verificar si el árbol está vacío.

### Cola enlazada (FIFO)

La cola almacena exclusivamente las solicitudes pendientes
y permite atenderlas siguiendo el orden de llegada.

```mermaid
flowchart LR
    A[Frente] --> B[583214]
    B --> C[287755]
    C --> D[782415]
    E[Fin] --> D
```

**Operaciones:**

- Encolar solicitudes.
- Desencolar solicitudes.
- Consultar la primera solicitud.
- Eliminar solicitudes pendientes mediante su ID.
- Consultar la cantidad de elementos.
- Verificar si la cola está vacía.

Ambas estructuras almacenan referencias a los mismos objetos
`Solicitud`, evitando duplicar la información durante la ejecución.

## 📊 Complejidad algorítmica

| Estructura | Operación | Complejidad |
|---|---|:---:|
| ABB | Insertar | O(h) |
| ABB | Buscar | O(h) |
| ABB | Recorrido inorden | Θ(n) |
| ABB | Consultar cantidad | Θ(1) |
| ABB | Verificar vacío | Θ(1) |
| Cola | Encolar | Θ(1) |
| Cola | Desencolar | Θ(1) |
| Cola | Consultar frente | Θ(1) |
| Cola | Eliminar por ID | O(p) |
| Cola | Consultar cantidad | Θ(1) |
| Cola | Verificar vacío | Θ(1) |

Donde:

- `n`: cantidad total de solicitudes.
- `p`: cantidad de solicitudes pendientes.
- `h`: altura del árbol medida en niveles.

En un árbol aproximadamente balanceado, la altura es O(log n).
En el peor caso, el árbol puede degenerar y alcanzar una altura
O(n).

La generación aleatoria de identificadores no garantiza que
el árbol permanezca balanceado.

## 🔄 Estados de una solicitud

Cada solicitud puede encontrarse en uno de los siguientes estados:

| Estado | Descripción |
|---|---|
| 🟡 PENDIENTE | Solicitud registrada que espera atención |
| 🔵 EN_ATENCION | Solicitud que está siendo atendida |
| 🟢 RESUELTA | Solicitud solucionada correctamente |
| 🔴 CANCELADA | Solicitud cuya atención fue cancelada |

### Transiciones de estados

```mermaid
stateDiagram-v2
    [*] --> PENDIENTE
    PENDIENTE --> EN_ATENCION: Atender
    PENDIENTE --> CANCELADA: Cancelar
    EN_ATENCION --> RESUELTA: Resolver
    EN_ATENCION --> CANCELADA: Cancelar
    RESUELTA --> [*]
    CANCELADA --> [*]
```

Las solicitudes resueltas y canceladas permanecen almacenadas
en el árbol para conservar el historial del sistema.

## 💾 Persistencia

El sistema contempla un mecanismo de persistencia mediante
archivos CSV, sin necesidad de utilizar una base de datos externa.

```mermaid
flowchart TD
    A[Iniciar programa] --> B[Cargar archivo CSV]
    B --> C[Reconstruir ABB]
    B --> D[Reconstruir cola FIFO]
    C --> E[GestorSolicitudes]
    D --> E
    E --> F[Operaciones del usuario]
    F --> G[Actualizar estructuras]
    G --> H[Guardar archivo CSV]
```

La persistencia permitirá:

- Recuperar las solicitudes al iniciar el programa.
- Conservar los identificadores originales.
- Mantener las fechas y estados de los registros.
- Restaurar el orden original de atención.
- Guardar automáticamente las modificaciones.

Los registros se almacenarán localmente en:

`datos/solicitudes.csv`

Este archivo estará excluido del control de versiones mediante
`.gitignore`.

La escritura completa del archivo tiene una complejidad Θ(n)
para registros de tamaño acotado, adicional al costo de las
operaciones realizadas en memoria.

## 🚀 Ejecución

### Requisitos

- Java Development Kit (JDK) 21.
- Git.
- Terminal compatible con Java.

### Clonar el repositorio

```bash
git clone https://github.com/yonier-dev/UniSupport.git
cd UniSupport
```

### Compilar

Desde Linux, macOS o Git Bash, una vez completada la implementación:

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name '*.java')
```

### Ejecutar

```bash
java -cp out Main
```

El proyecto no requiere Maven, Gradle ni dependencias externas
para la arquitectura propuesta.

## 🧪 Pruebas

Se realizarán pruebas individuales de las estructuras de datos
y pruebas de integración del sistema.

| Archivo | Propósito |
|---|---|
| `PruebaArbol.java` | Verificar las operaciones del ABB |
| `PruebaCola.java` | Verificar el comportamiento FIFO |
| `PruebaSistema.java` | Verificar la integración de los módulos |

### Casos de prueba previstos

- Inserción en un árbol vacío.
- Inserción de identificadores duplicados.
- Búsqueda de solicitudes existentes e inexistentes.
- Recorrido ordenado del ABB.
- Atención de solicitudes mediante FIFO.
- Cancelación de solicitudes pendientes.
- Validación de transiciones de estados.
- Recuperación de registros después de reiniciar.

## 📌 Estado del desarrollo

- [x] Creación del repositorio
- [x] Definición de la arquitectura
- [x] Modelo de solicitudes
- [x] Enumeraciones
- [x] Interfaz base de consola
- [ ] Implementación del ABB
- [ ] Implementación de la cola enlazada
- [ ] Implementación del gestor
- [ ] Integración de la interfaz
- [ ] Persistencia de registros
- [ ] Pruebas unitarias
- [ ] Pruebas de integración
- [ ] Documentación final

## 🔀 Control de versiones

El equipo utiliza Git y GitHub para organizar el desarrollo
colaborativo del proyecto.

```mermaid
gitGraph
    commit id: "Arquitectura base"
    branch yonier
    checkout yonier
    commit id: "Modelo e interfaz"
    checkout main
    branch andres
    checkout andres
    commit id: "Desarrollo de modulos"
    checkout main
    merge yonier
    merge andres
```

*Diagrama ilustrativo del flujo de trabajo previsto.*

La rama `main` contiene las versiones integradas del sistema.
Cada integrante trabaja en su propia rama antes de integrar
sus modificaciones.

## 👥 Equipo de desarrollo

Proyecto desarrollado por estudiantes de Ingeniería de Sistemas
de la Universidad del Valle.

| Integrante | GitHub |
|---|---|
| Yonier Vega | [@yonier-dev](https://github.com/yonier-dev) |
| Andrés | Por completar |
| Carlos Gutierrez | 2059817 | carlos.humberto.gutierrez@correounivalle.edu.co

## 🤖 Uso de inteligencia artificial

Las herramientas de inteligencia artificial se utilizan como
apoyo para la comprensión de conceptos, planificación,
revisión de código y diseño de casos de prueba.

La implementación de las estructuras de datos y la comprensión
de los algoritmos son responsabilidad de los integrantes
del equipo.

El uso de estas herramientas se documentará conforme a los
lineamientos establecidos para el proyecto académico.

## 📄 Licencia

Este proyecto se distribuye bajo la licencia MIT.

Consulta el archivo [LICENSE](LICENSE) para obtener más información.

---

<div align="center">

### 🎓 Universidad del Valle

**Facultad de Ingeniería**  
Ingeniería de Sistemas  
Análisis y Diseño de Algoritmos I

**UniSupport © 2026**

Desarrollado con Java, dedicación y trabajo en equipo.

</div>