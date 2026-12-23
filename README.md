# Kata 1: familiarización con IntelliJ IDEA y flujo básico

Microproyecto en Java con una clase de dominio sencilla que calcula un valor derivado y un `Main` que la usa y muestra el resultado por consola.

**Vídeo explicativo (máximo 7 minutos):** PEGAR_AQUI_EL_ENLACE_DE_YOUTUBE

La versión final evaluable está en la rama `main`.

## Requisitos

- JDK 21 o superior. El proyecto compila para Java 21 y se ha comprobado con JDK 25.
- Maven 3.9, o el que incluye IntelliJ IDEA.
- JUnit Jupiter 5.11.4, solo para las pruebas. Maven la descarga automáticamente.

## Compilar y ejecutar

En IntelliJ IDEA: abrir la carpeta del proyecto, esperar a que se importe `pom.xml` y ejecutar `Main`.

Desde la terminal:

```shell
mvn test
java -cp target/classes software.ulpgc.kata1.Main
```

Salida esperada:

```text
Title: Submit kata 1
Due date: 2027-01-15
Completed: false
Status on the due date: PENDING
Status one day later: OVERDUE
```

## Estructura

El paquete base es `software.ulpgc.kata1`.

| Clase | Responsabilidad |
|---|---|
| `Task` | Tarea con título, fecha límite y si está completada. `calculateStatus(date)` calcula su estado en una fecha. |
| `TaskStatus` | Estados posibles: `PENDING`, `OVERDUE` y `COMPLETED`. |
| `Main` | Crea una tarea, llama a sus métodos y muestra el resultado. |
| `TaskTest` | Pruebas automáticas de `Task`. |

Una tarea completada siempre está `COMPLETED`. Si no lo está, pasa a `OVERDUE` a partir del día siguiente a la fecha límite; hasta entonces está `PENDING`.

Los atributos son privados y el constructor rechaza títulos vacíos y fechas ausentes. La fecha de referencia se recibe como parámetro, así que el resultado no depende del día en que se ejecute.

## Repeticiones

La kata se repitió tres veces con el mismo alcance, cada una en su rama. En cada repetición se sustituyó la clase de dominio anterior por una nueva, con su `Main` y sus pruebas.

| Repetición | Rama | Clase | Valor derivado |
|---|---|---|---|
| 1 | `repetition-1-person` | `Person` | Edad en una fecha |
| 2 | `repetition-2-student` | `Student` | Identificador formateado |
| 3 (final) | `repetition-3-task` | `Task` | Estado de la tarea |

## Flujo Git

1. El proyecto se creó en `main`, y de ahí salió `develop`.
2. Cada repetición parte de `develop` en su propia rama.
3. Al terminar, se integra en `develop` y después en `main`.
4. Las ramas se suben a GitHub con `git push`.

Los commits de cada repetición empiezan por `Repetition 1`, `Repetition 2` y `Repetition 3`.

## Atajos de IntelliJ usados

| Atajo (Windows) | Acción |
|---|---|
| `Mayús+F10` | Ejecutar la configuración actual |
| `Mayús+F9` | Depurar la configuración actual |
| `Mayús+F6` | Renombrar mediante refactorización |
| `Alt+Intro` | Mostrar acciones y soluciones rápidas |
| `Ctrl+Alt+L` | Dar formato al código |
| `Alt+Insert` | Generar código, como constructores y métodos de consulta |

## Verificación

- `TaskTest` comprueba los atributos, los tres estados, el cambio de estado al pasar la fecha límite y el rechazo de datos no válidos.
- El proyecto se clonó en otra carpeta y allí se compiló, se pasaron las pruebas y se ejecutó `Main`:

```shell
git clone https://github.com/lucasvillaar/kata1.git
cd kata1
mvn test
java -cp target/classes software.ulpgc.kata1.Main
```

## Nota sobre el JDK

Si `mvn` no se reconoce en la terminal, se puede usar el Maven incluido en IntelliJ IDEA desde su ventana *Maven*. Si IntelliJ no encuentra el JDK, se elige en *File > Project Structure > Project > SDK*.
