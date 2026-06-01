# 🚀 Space Engine 2D - Motor de Videojuego

## 1. Título y Temática Elegida
**Space Engine 2D** es un motor lógico por consola para un videojuego de cuadrícula bidimensional de temática espacial. El jugador controla una nave que debe navegar esquivando asteroides. El objetivo de este proyecto es simular las interacciones, colisiones, y gestión de estados de un entorno de juego antes de la implementación de una interfaz gráfica completa.

## 2. Arquitectura del Software
Se ha optado por una arquitectura minimalista orientada a objetos respetando el límite estricto de máximo 6 clases establecido en la rúbrica.
* **MotorJuego:** Es el cerebro central. Gestiona la lista de entidades, controla el estado del juego (Menú, Jugando, Game Over) y ejecuta el bucle de juego (Game Loop). También incluye la lógica avanzada de detección de colisiones y la serialización a formato JSON (Quick Save).
* **EntidadVideojuego:** Clase base para todos los objetos del juego (Naves y Asteroides). Encapsula estrictamente las coordenadas, dimensiones, energía y el tipo de elemento.
* **GestorEntradas:** Aísla el procesamiento de inputs, modificando el estado o la posición de la entidad jugador según los comandos simulados (ej. "ARRIBA" o "DERECHA").
* **Main:** Clase conductora principal que actúa como punto de entrada, ejecutando la simulación por consola y forzando las pruebas de colisión y guardado.

## 3. Diagrama de Clases UML
A continuación, se muestra el modelo de clases utilizando código Mermaid para representar sus atributos encapsulados, métodos públicos y relaciones:

```mermaid
classDiagram
    class MotorJuego {
        - EstadoJuego estadoActual
        - List~EntidadVideojuego~ entidades
        + MotorJuego()
        + setEstado(EstadoJuego)
        + getEstadoActual()
        + agregarEntidad(EntidadVideojuego)
        + eliminarEntidad(EntidadVideojuego)
        + verificarColisiones()
        + generarQuickSave() String
        + actualizar()
    }
    class EntidadVideojuego {
        - String id
        - String tipo
        - int x
        - int y
        - int w
        - int h
        - int energia
        - String icono
        + getId() String
        + getTipo() String
        + getX() int
        + getY() int
        + getW() int
        + getH() int
        + getEnergia() int
        + setX(int)
        + setY(int)
        + setEnergia(int)
        + renderizar()
    }
    class GestorEntradas {
        + procesarComando(String, EntidadVideojuego)
    }
    class Main {
        + main(String[])
    }
    MotorJuego "1" *-- "*" EntidadVideojuego : contiene
    Main ..> MotorJuego : inicializa
    Main ..> GestorEntradas : utiliza
```

## 4. Diagrama de Casos de Uso UML
El siguiente diagrama refleja las interacciones principales simuladas entre el jugador y el sistema:

```mermaid
flowchart LR
    Jugador((Jugador))
    CU1([Iniciar Partida y Bucle])
    CU2([Mover Nave / Input])
    CU3([Guardar Partida Quick Save])
    Jugador --> CU1
    Jugador --> CU2
    Jugador --> CU3
```

## 5. Especificación de Casos de Uso

| Campo | Descripción |
| --- | --- |
| **Nombre** | **CU-01 Mover Nave (Input)** |
| Objetivo | Cambiar las coordenadas (X, Y) de la nave en la cuadrícula del juego. |
| Actor Principal | Jugador |
| Precondiciones | El Motor de Juego debe estar instanciado y en estado `JUGANDO`. |
| Flujo Principal | 1. El usuario envía un comando direccional (Ej: DERECHA).<br>2. El `GestorEntradas` procesa el string del comando.<br>3. Se actualiza la coordenada correspondiente (ej. X+1) de la entidad. |
| Flujos Alternativos | Si se envía un comando no reconocido, el sistema imprime un aviso por consola y no altera las coordenadas de la entidad. |
| Postcondiciones | La entidad del jugador tiene sus coordenadas actualizadas listas para ser procesadas en el siguiente frame del Game Loop. |
| Reglas de Negocio | No se puede alterar la posición si la entidad tiene 0 de energía (destruida) o el juego está en pausa. |

<br>

| Campo | Descripción |
| --- | --- |
| **Nombre** | **CU-02 Guardado Rápido (Quick Save)** |
| Objetivo | Exportar el estado actual de la partida a un formato serializado para poder restaurarlo o analizarlo. |
| Actor Principal | Jugador |
| Precondiciones | Debe existir al menos una entidad registrada en el motor de juego. |
| Flujo Principal | 1. El jugador solicita el guardado rápido.<br>2. El motor recopila el estado global y recorre la colección de entidades.<br>3. Se formatea toda la información en un String simulando una estructura JSON.<br>4. Se devuelve e imprime el texto resultante por consola. |
| Flujos Alternativos | Si la lista de entidades está vacía, el array JSON de `entities_snapshot` se exportará vacío sin romper el formato. |
| Postcondiciones | El estado de la partida queda impreso en consola de forma estandarizada sin alterar la ejecución del bucle actual. |
| Reglas de Negocio | El guardado refleja de forma inmutable el estado de los objetos en el fotograma exacto en el que fue invocado. |

## 6. Bitácora del Uso de Inteligencia Artificial
* **Herramienta utilizada y rol asignado:** Se ha utilizado **Gemini** asumiendo un rol de Asistente de Desarrollo y Copiloto experto en Java, UML y Git-Flow.
* **Muestra de Prompts exactos:**
  1. *"Se pide diseñar e implementar de forma asistida por IA la lógica interna de control de un motor básico para un videojuego 2D. Actúa como mi guía paso a paso, necesito un simulador espacial y debes respetar estrictamente la restricción de un máximo de 6 clases."*
  2. *"Ayúdame a implementar un detector de colisiones simple matemático (AABB) entre la nave y los asteroides y añádelo directamente dentro de la clase MotorJuego."*
* **Control de Errores de la IA y Corrección Manual:** Durante la fase inicial de arquitectura, la IA tenía la tendencia natural a sobre-estructurar el proyecto, sugiriendo crear clases heredadas separadas para `Nave`, `Asteroide` y una clase externa llamada `JSONFormatter` para el guardado rápido. Esto nos habría llevado a exceder el límite de 6 clases permitido en la rúbrica. Para solucionarlo, tuve que dar instrucciones estrictas para consolidar el formateo JSON y la matemática de colisiones dentro del propio `MotorJuego`, y unificar las entidades en una sola clase base `EntidadVideojuego` diferenciada únicamente por un atributo `String tipo`.
* **Reflexión Crítica:**
  Programar este motor asistido por IA bajo presión de tiempo ha demostrado ser una ventaja competitiva enorme. Elimina por completo el síndrome de la hoja en blanco y acelera drásticamente la creación de código repetitivo (getters, setters, constructores y formato de tablas Markdown). Sin embargo, el principal riesgo es delegar completamente la arquitectura sin supervisar las restricciones del proyecto. Las IAs generativas tienden hacia la sobre-ingeniería aplicando patrones de diseño (como *Factory* o *State*) que, aunque son correctos a nivel de industria, en un examen acotado te hacen suspender por saltarte los requisitos. El flujo de trabajo ideal requiere actuar como un "Director Técnico", analizando el código propuesto y forzando a la IA a simplificar sus soluciones.