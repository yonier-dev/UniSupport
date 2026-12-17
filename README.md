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

## ✨ Funcionalidades

| Opción | Funcionalidad |
|:---:|---|
| 01 | Registrar solicitudes con identificadores únicos |
| 02 | Buscar solicitudes por ID |
| 03 | Atender la siguiente solicitud pendiente |
| 04 | Marcar como resuelta una solicitud en atención |
| 05 | Cancelar solicitudes pendientes o en atención |
| 06 | Consultar solicitudes por estado |
| 07 | Listar solicitudes ordenadas por ID |
| 08 | Consultar estadísticas generales |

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
    D --> G[Solicitud]
    E --> G
```

### Organización del proyecto

```text
UniSupport/
├── pruebas/
│   ├── PruebaArbol.java
│   ├── PruebaCola.java
│   ├── PruebaSistema.java
│   ├── ejecutar_pruebas.sh
│   └── datos/
│       ├── caso_normal.txt
│       ├── caso_limite.txt
│       └── caso_error.txt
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
| `persistencia` | Clase reservada para una futura implementación CSV |
| `pruebas` | Verificación del funcionamiento del sistema |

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

## 💾 Almacenamiento

Las solicitudes se guardan en memoria durante la sesión y se pierden
al salir. La persistencia en CSV es opcional según el enunciado.
`ArchivoSolicitudes` está presente como base para esa ampliación.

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

Desde la raíz del repositorio, en Linux, macOS o Git Bash:

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name '*.java')
```

### Ejecutar

```bash
java -cp out Main
```

El proyecto no requiere Maven, Gradle ni dependencias externas
para compilar y ejecutar la aplicación.

### Formato de entrada

Escribe una opción del menú y pulsa Intro. Al terminar una operación,
pulsa Intro para volver al menú. La opción `0` cierra la sesión.

- **Registro (1)**. Introduce una línea por campo, en este orden: nombre,
  tipo de solicitante, tipo de requerimiento y descripción. El tipo de
  solicitante es `1` estudiante, `2` profesor o `3` funcionario. El
  requerimiento es `1` equipos, `2` conectividad, `3` plataformas,
  `4` software o `5` otro. El sistema asigna el ID de seis dígitos.
- **Búsqueda, resolución y cancelación (2, 4 y 5)**. Introduce el ID
  numérico que mostró el sistema al registrar la solicitud.
- **Consulta por estado (6)**. Introduce `1` para pendiente, `2` para
  en atención, `3` para resuelta o `4` para cancelada.

## 🧪 Pruebas

Ejecuta desde la raíz del repositorio:

```bash
bash pruebas/ejecutar_pruebas.sh
```

| Prueba | Resultado con Java 21 |
|---|---|
| `PruebaCola` | 16 de 16 comprobaciones correctas |
| `PruebaArbol` | 14 de 14 comprobaciones correctas |
| `PruebaSistema` | 32 de 32 comprobaciones correctas |

El script guarda las salidas en `pruebas/evidencias/`. Los tres casos
de consola (normal, límite y error) pasaron con Java 21. El script
comprueba mensajes esperados y la salida normal del menú. Devuelve un
código distinto de cero si alguna ejecución falla o falta un mensaje
esperado.

## 📌 Estado de la entrega

Las ocho operaciones requeridas están conectadas al menú. El árbol
binario de búsqueda y la cola FIFO están implementados con nodos
propios. Los controles de identificadores inexistentes, duplicados y
transiciones inválidas se cubren en las pruebas de las clases Java.

- [ ] Incorporar el informe final en PDF elaborado por el equipo. El
      informe debe incluir diseño, análisis temporal y de memoria,
      evidencias de pruebas, conclusiones y declaración del uso de IA.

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
| Andrés | Andros-Q |
| Carlos | CarlosGuMejia |

## 🤖 Uso de inteligencia artificial

Las herramientas de inteligencia artificial se utilizan como
apoyo para la comprensión de conceptos, planificación,
revisión de código y diseño de casos de prueba.

La implementación de las estructuras de datos y la comprensión
de los algoritmos son responsabilidad de los integrantes
del equipo.

Se usó Codex para revisar el cumplimiento, ejecutar las pruebas y
actualizar este README. El equipo debe revisar e incluir estos aportes
en su declaración de uso de IA en el informe final.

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
