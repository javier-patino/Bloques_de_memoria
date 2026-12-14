# Miniproyecto 3 - Bloques de memoria

- Universidad del Valle
- Programa: Ingeniería de Sistemas
- Asignatura: Fundamentos de Programación Orientada a Eventos
- Profesora: Paola J. Rodríguez Carrillo
- Fecha: 14/12/2026

# Integrantes
- Anderson Yesid Romero Rodríguez - 202537511
- Javier Mauricio Patiño Chapues - 202620317

# Descripción del proyecto
Bloques de memoria es un juego desarrollado en JavaFX en el que
el jugador debe encontrar todas las parejas de símbolos ocultos
en un tablero.
El jugador selecciona dos bloques por turno. Si los símbolos
coinciden, permanecen visibles. Si son diferentes, se ocultan
después de un segundo.
El programa también permite guardar una partida en un archivo
binario y continuarla después de cerrar la aplicación, conservando
el nivel, la distribución del tablero, los intentos y las parejas
encontradas.

# Niveles de dificultad

| Nivel | Tablero | Bloques | Parejas |
|---|---|---|---|
| Fácil | 2 x 4 | 8 | 4 |
| Intermedio | 4 x 4 | 16 | 8 |
| Avanzado | 4 x 6 | 24 | 12 |

## Tecnologías utilizadas
- Java 17.
- JavaFX.
- Scene Builder.
- IntelliJ IDEA.
- Maven.
- Git y GitHub.
- Serialización y deserialización de objetos.

# Requisitos de ejecución
- Tener instalado Java JDK 17.
- Tener instalado IntelliJ IDEA.
- Contar con conexión a internet para descargar las dependencias
  de Maven durante la primera ejecución.

# Instrucciones de ejecución
1. Clonar el repositorio desde GitHub.
2. Abrir el proyecto en IntelliJ IDEA.
3. Configurar el JDK 17.
4. Esperar a que Maven cargue las dependencias.
5. Abrir la clase Launcher.java.
6. Ejecutar el método main.
7. Seleccionar un nivel y pulsar Nueva partida.

# Clases de ejecución
- Launcher.java: inicia el programa.
- MemoriaApplication.java: carga y muestra la interfaz gráfica.

# Pruebas de funcionamiento
Las siguientes pruebas se realizaron manualmente durante
el desarrollo del proyecto.

| N.º | Prueba | Resultado esperado y obtenido | Evidencia |
|---|---|---|---|
| 01 | Nivel fácil | Se generan 8 bloques y 4 parejas. | [Ver evidencia](evidencias/01_Nivel_facil.png) |
| 02 | Nivel intermedio | Se generan 16 bloques y 8 parejas. | [Ver evidencia](evidencias/02_Nivel_intermedio.png) |
| 03 | Nivel avanzado | Se generan 24 bloques y 12 parejas. | [Ver evidencia](evidencias/03_Nivel_avanzado.png) |
| 04 | Pareja correcta | Los bloques permanecen visibles y aumenta el contador de parejas. | [Ver evidencia](evidencias/04_Pareja_correcta.png) |
| 05 | Pareja incorrecta | Los bloques se ocultan después de un segundo. | [Ver video](evidencias/05_Pareja_incorrecta.mp4) |
| 06 | Clic repetido | No aumenta el contador de intentos. | [Ver evidencia](evidencias/06_Clic_repetido.png) |
| 07 | Bloqueo durante la pausa | Se ignoran otras selecciones mientras se muestran dos bloques diferentes. | [Ver video](evidencias/07_Bloqueo_durante_partida.mp4) |
| 08 | Guardado deshabilitado | No se permite guardar con un bloque pendiente de comparación. | [Ver evidencia](evidencias/08_Guardado_deshabilitado.png) |
| 09 | Partida completada | Se muestra el mensaje de felicitaciones y los intentos realizados. | [Ver evidencia](evidencias/09_Partida_completada.png) |
| 10 | Guardar partida | Se muestra la confirmación del guardado. | [Ver evidencia](evidencias/10_Partida_guardada.png) |
| 11 | Archivo binario | Se genera el archivo partida.dat. | [Ver evidencia](evidencias/11_Archivo_binario.png) |
| 12 | Recuperar partida | Se recupera el tablero con los datos guardados. | [Ver evidencia](evidencias/12_Partida_recuperada.png) |
| 13 | Completar partida recuperada | Se permite finalizar la partida normalmente. | [Ver evidencia](evidencias/13_Partida_recuperada_completa.png) |
| 14 | Archivo inexistente | Se informa que no hay una partida guardada. | [Ver evidencia](evidencias/14_Archivo_inexistente.png) |
| 15 | Archivo inválido | Se muestra un mensaje de error. | [Ver evidencia](evidencias/15_Archivo_invalido.png) |
| 16 | Nivel avanzado completado | Se encuentran las 12 parejas y finaliza la partida. | [Ver evidencia](evidencias/16_Nivel_avanzado_completado.png) |
| 17 | Reemplazo del guardado | La nueva partida guardada reemplaza la anterior. | [Ver evidencia](evidencias/17_Reemplazo_partida_guardada.png) |
| 18 | Recuperación después de un error | Se permite iniciar una nueva partida después del error. | [Ver video](evidencias/18_Recuperacion_despues_de_error.mp4) |


Universidad del Valle - 2026