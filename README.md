# 🧩 Control Check 2 – Grupo G3 

## 🧾 Enunciado

En este ejercicio, añadiremos la funcionalidad de **gestión de análisis de partidas, incluyendo comentarios y recomendaciones de entrenamiento para jugadores**. 

Concretamente, se proporciona una clase `Commentary` que representa los comentarios cualitativos realizados por un aficionado, experto o entrenador acerca de una partida. La clase `EngineEvaluation` representa la evaluación generada por un motor automático o una IA para ajedrez (por ejemplo, Stockfish) en un momento concreto de la partida. Finalmente, la clase `TrainingType` representa los tipos de recomendación de entrenamiento que se pueden sugerir a partir de tendencias detectadas en partidas previas de un jugador.

Estas clases se relacionan a su vez con las clases existentes en el dominio como son `User`, `ChessEvent` y `ChessMatch` (esta última representa una partida).

El diagrama UML que describe las clases y relaciones con las que vamos a trabajar es el siguiente: 

![Class diagram](https://kroki.io/plantuml/svg/bLLDRzim3BqRy7yWiaEtGmhtq678kg9DwWq1ihHeslEWMBGjr9OCIMwHVVptKNRYoh6BOJc5vECZ-KWbLyOoRUko28CJMB6TgcqO59XQi0gqo78BN6XCh50o3CoJa1NJh8IaOCPSMwl5jhQuJ9JSY9y8aOynEUFgHSWCKbOOz4Ey4d1sJkXSS0HZKQEokmhtZaJef233DRNfWjCjCyWXKONIZlMz9kkBQxHarMVO5ZMIoGgDZE-ShqB-OT0q_0e3W3bBdZAjQiaNZkxYuZw-kRo4TscQHcdK89JcgFlH98deCve_Npt63K6KVapJ0S4X7B7pJmaBWpzkk31eErgp4daihR2xfZj9zcnZtP1xP8jxDAYXutB8cZmD6Wvmg0ZvGgLVNHx38aTZucUKji_JNC4CLYfXnGsp-21AaXzI8ON9X_w2R7SHepM-8etTX7irUXCtVNndDiaFaF_lmYiPoqn8Z9zPKHyADnjhLWt0iRAKlvGMCzIjhoIUfJnsgcVqNBvmgYn9DQPtFZTjhF2rfsTW2ULxw1WjykkHiNhySpfjxm84Fsu3PLt2WsQaXSmUw3N0VhZRktYzN7zhZSNgTjCPy-lDSl7Z_d4LRphvlGEOHAUdSW8NqsdpzMpYRMu6IcTCqfCsNLQpBfWGhikXz5TXPaxJ97Vuvb0TSXG8C8EgO3itsu3RonYk5TwgqHNfo6RmaWkBT_iw_qHl2thH0_JRv49AXpnflNF5D6_1FLBdTg0xWGds53-R-9aaY4EO8pcE5-HjRwy46hgZeKxJwUzBxwQ8zbNz9kOVN1ZuFq0ZuKQE4R_NJXlrUCB0-nqOYLwXvFItynS0)

<!-- 
@startuml
' Layout
left to right direction
skinparam classAttributeIconSize 0
skinparam shadowing false
skinparam dpi 150
hide stereotype
hide circle

' Stereotype-based coloring (red = to map; blue = already mapped)
skinparam class {
  BackgroundColor<<RED>> #fff0f0
  BorderColor<<RED>> #cc0000
  BackgroundColor<<BLUE>> #f0f6ff
  BorderColor<<BLUE>> #0a58ca
}


class NamedEntity {
 name:String
}

class User <<BLUE>> {
 username: String
 password: String
}

class ChessEvent <<BLUE>> {
 start: LocalDateTime
 finish: LocalDateTime
 location: String
}

class Federation <<BLUE>> {
}


class ChessMatch<<BLUE>>{
 start: LocalDateTime
 finish: LocalDateTime
}

class EngineEvaluation <<RED>>{
    depth: Integer
    mateIn: Integer
    move: Integer
}

class Commentary <<RED>>{
 title: String
 content: String
 createdAt: LocalDateTime
 
}

class BaseEntity {
 id: Integer
}

enum TrainingType {
    OPENING
    CLOSING
    BASIC_RULES
}

ChessEvent "0..n" <-- "0..1" Federation: organizes

ChessMatch "1"  <-- "0..n" Commentary: match

User "1" <-- "0..n" Commentary  : player

ChessMatch "1" <-- "0..n"  EngineEvaluation  : match

User "1" <--  "0..n" ChessMatch: whitePlayer
User "1" <--  "0..n" ChessMatch: blackPlayer
User "1"  <--  "0..n" ChessMatch: winner
' ChessBoard <--  ChessMatch: board
' Piece "0..n" <-- "1" ChessBoard : pieces
ChessMatch "1..n" <-- "0..1" ChessEvent : matches 
EngineEvaluation  --|> BaseEntity
Commentary --|>  BaseEntity 
NamedEntity --|>  BaseEntity 
User --|>  BaseEntity 
ChessEvent --|>  NamedEntity
Federation --|>  NamedEntity
@enduml
-->
Las clases marcadas en **rojo** deben ser mapeadas por el alumno como entidades JPA; las clases **azules** son entidades que ya están mapeadas pero que se usarán en algún ejercicio del presente control.


## 🧪 Instrucciones

Tu primera tarea en este control será clonar este repositorio. Si estás utilizando los ordenadores del aula, tendrás que usar un token de autenticación de GitHub como contraseña. En el propio repositorio se incluye un documento de ayuda que explica cómo configurar dicho token. A continuación, deberás importar el proyecto en tu entorno de desarrollo preferido y comenzar a trabajar en los ejercicios que se detallan más abajo. Al importar el proyecto, es posible que inicialmente aparezcan errores de compilación; no te preocupes. Estos errores irán desapareciendo a medida que implementes los ejercicios requeridos para este control.

La funcionalidad implementada en cada uno de los ejercicios será validada mediante pruebas unitarias. Las pruebas pueden ejecutarse desde tu IDE o utilizando:

```bash
./mvnw test
```

Cada ejercicio vale **2 puntos**. En número de casos de prueba varía de un ejericio a otro. Tu nota en cada ejericio dependerá del porcentaje de tests que pasan (no fallan). Por ejemplo:

| Test que pasan | Nota |
|---------------|--------|
| 100% | 2.0 |
| 50% | 1.0 |
| 10% | 0.2 |


### 📤 Envío

La entrega de este control se realizará en **dos pasos:**
1. **Sube la actividad en la plataforma EV asociada al control, proporcionando como texto la URL de tu repositorio personal.** Puedes hacerlo al inicio de la sesión.
2. **Realiza un único *git push* a tu repositorio individual** (el que contiene este documento) una vez que hayas completado todos los ejercicios.

Recuerda que **debes hacer *push* de tu trabajo antes de cerrar sesión en el ordenador y abandonar el aula;** de lo contrario, tu intento será calificado como no entregado.


### ⚠️ Notas importantes

1. **No cambies los nombres de las clases, los nombres de los métodos, los tipos de retorno ni los parámetros.**  
   Las pruebas dependen de que las firmas sean exactamente las mismas.
2. **No modifiques las pruebas unitarias.**  
   Cualquier cambio local en las pruebas será ignorado; tu repositorio se volverá a evaluar desde cero.
3. Mientras los ejercicios no estén completos, **algunas pruebas fallarán** — esto es lo esperado.  
   Solo los proyectos con una calificación de 10 puntos ejecutan todas las pruebas sin fallos.
4. **El uso de Git forma parte de la evaluación.** No se permite pedir ayuda sobre el uso de Git o GitHub.
5. Los proyectos que **no compilen o no arranquen Spring** recibirán **0 puntos**.
6. Excepto el **Ejercicio 2** (depende del 1), los ejercicios son **independientes**. Puedes resolverlos en cualquier orden.
---

## 🧩 Ejercicio 1 – Creación de las entidades Commentary y EngineEvaluation, sus repositorios asociados y relaciones (2 puntos)

### Parte 1.a Commentary, Engine evaluation y repositorios (1 punto)
Modifique las clases `Commentary` y `EngineEvaluation` para que sean entidades. Estas clases están alojadas en el paquete `es.us.dp1.chess.tournament.analysis` y deben tener los siguientes atributos.

Para la clase `Commentary`:

 * El atributo de tipo entero (`Integer`) llamado '**id**' actuará como clave primaria en la tabla de la base de datos relacional asociada a la entidad.
 * El atributo de tipo cadena de texto (`String`) obligatorio llamado '**title**', que almacenará un título para el comentario. Es un atributo con un tamaño mínimo de `3` caracteres y un tamaño máximo de `50` caracteres, y que no puede estar formado por espacios o tabuladores.
 * El atributo de tipo cadena de texto (`String`) obligatorio llamado '**content**', que almacenará el texto del comentario. Es un atributo con un tamaño mínimo de `5` caracteres, y que no puede estar formado por espacios o tabuladores.
 * Un atributo de tipo instante temporal (`LocalDateTime`) obligatorio llamado '**createdAt**', que almacenará el momento de creación del comentario.

Para la clase `EngineEvaluation`:

 * El atributo de tipo entero (`Integer`) llamado '**id**' actuará como clave primaria en la tabla de la base de datos relacional asociada a la entidad.
 * El atributo de tipo entero (`Integer`) obligatorio llamado '**depth**', cuyo valor debe estar entre `1` y `60`.
 * El atributo de tipo entero (`Integer`) llamado '**mateIn**', que indica el número estimado por el motor hasta mate, cuyo valor debe ser positivo.
 * El atributo de tipo entero (`Integer`)  obligatorio llamado '**move**', que indica el moviento concreto de la partida en el que se realizó la evaluación, su valor debe ser positivo.

No modifique por ahora las anotaciones `@Transient` de las clases. 
Modifique las interfaces `CommentaryRepository` y `EngineEvaluationRepository` alojadas en el paquete `es.us.dp1.chess.analysis` respectivamente para que extiendan de `CrudRepository`. No olvide especificar sus parámetros de tipo. 


### Parte 1.b Creación de relaciones entre las entidades (1 punto)

Elimine las anotaciones `@Transient` de los métodos y atributos que las tengan en las entidades creadas en el ejercicio anterior, se pide crear las siguientes relaciones:

Para la entidad `Commentary` cree dos relaciones unidireccionales, una hacia `ChessMatch` usando el atributo `match` y otra hacia `user` usando el atributo `player` que expresen las relaciones que aparecen en el diagrama UML (mostrado en la primera página de este enunciado).

Para la entidad `EngineEvaluation` una relación unidireccional hacia `ChessMatch` usando el atributo `match` que expresen las relaciones que aparecen en el diagrama UML (mostrado en la primera página de este enunciado).

Debe asegurarse de que todas las relaciones expresan adecuadamente la cardinalidad que muestra el diagrama UML considerando que algunos atributos pueden ser nulos puesto que la cardinalidad en el extremo navegable es `0..1` u obligatorios si la cardinalidad es `1`.

## 🧩 Ejercicio 2 – Modificación del script de inicialización de la base de datos (2 puntos)
Modifique el script para crear los siguientes análisis y comentarios:

### Comentarios:

#### Commentary 1
```text
id: 1
title: What a fault of White!
content: In the middlegame, White missed a critical tactical sequence.
createdAt: 2024-01-10 15:23
```
El comentario debe estar asociado a la partida con id = 5

El comentario debe estar dirigido al usuario (player) con id = 4

#### Commentary 2
```text
id: 2
title: A promising set of final moves
content: The endgame technique needs refinement, especially king activity.
createdAt: 2024-01-11 12:01
```
El comentario debe estar asociado a la partida con  id = 5

El comentario debe estar dirigido al usuario (player) con id = 5

### EngineEvaluations

#### EngineEval 1
```text
id: 1
depth: 28
mateIn: null
move: 14
```
Asociada con la partida con id = 5

#### EngineEval 2
```text
id: 2
depth: 32
mateIn: 4
move: 23
```
La evaluación debe estar asociada con la partida con id = 5

> ⚠️ **Recuerde:** el orden en la inserciones es importante para el correcto funcionamiento del script de inicialización de base de datos, especialmente cuando se insertan los datos relativos a las relaciones entre las entidades.

## 🧩 Ejercicio 3 – Controlador y componente frontend para visualizar análisis (2 puntos)

### Parte 3A – Controlador GameAnalysisController (1 punto)

Modificar la clase `GameAnalysisController` para responder a:

```bash
GET /api/v1/games/{gameId}/analysis
```

El controlador debe usar GameAnalysisService para obtener todos los dato necesarios (de la partida, de los comentarios, evaluaciones y el evento al que está asociada la partida), y debe devolver datos con siguiente formato en JSON:

```json
{
  "gameId": 5,
  "event": "European Rapid Championship 2025",
  "players": ["player3", "player12"],
  "commentaries": [
    {"title":"a title","text": "...", "toPlayer": "playerUserName", "createdAt": "..."},
    ...
  ],
  "evaluations": [
    {"depth": 32, "mateIn": 4, "move": 23},
    ...
  ]
}
```

Nótese que en el atributo event aparece el nombre del evento al que pertenece la partida (o null en su defecto). En el array players aparecen los nombre de usuario de los jugadores de la partida (primero el jugador con blancas y después el jugador con negras). 

>⚠️ **Nota importante:** ES posible que necesite modificar las consultas de los repositorios de comentarios y análisis para que devuelvan los datos adecuados.

#### Requisitos:

Endpoint disponible solo para usuarios tipo `ADMIN` o `COACH`, en caso contrario debe devolverse un código forbidden (403).
Si no existe la partida, devolver un código not found (404).

### 3.B - Componente React (1 punto)

Modificar el componente `frontend/src/games/analysis/index.js` para que:

Reciba un id como propiedad (con nombre gameId), y haga una petición `GET` a `/api/v1/games/{gameId}/analysis`.


El componente debe mostrar un título `<h1>` con el texto 'Game analysis - \<Nombre del Evento\>', donde el nombre del evento corresponde con la propiedad event del análisis proporcionado por la API.

Además el componente debe mostrar dos tablas (con reactstrap), una para mostrar los comentarios realizados por humanos y otra para mostrar las evaluaciones generadas por motores de ajedrez o IAs. Las tablas deben mostrarse en ese orden, y si no existen comentarios o evaluaciones la tabla correspondiente no debe mostrarse.

La tabla de comentarios debe contener las siguientes columnas: 'Date', 'Title', 'Comment'.

La tabla de los análisis debe contener las siguientes columnas:   'Move', 'Depth', 'Mate'.

Para ejecutar las pruebas asociadas a este ejercicio y comprobar su resultado debe colocarse en la carpeta frontend y ejecutar el comando:

```bash
npm test
```
Una vez se muestre el menú de ejecución de pruebas de Jest, pulse 'a' para ejecutar todas las pruebas.

Tenga en cuenta que debe haber ejecutado antes el comando :
```bash
npm install
```
al menos una vez, de manera que todas las librerías de Node necesarias estén instaladas.

## 🧩 Ejercicio 4 – Consulta compleja en GameAnalysisRepository (2 puntos)

Modifique la consulta `findPlayersLosingMatches` en `GameAnalysisRepository`.
La signatura de la consulta es la siguiente:

```java
Set<User> findPlayersLosingMatches(
    Set<Federation> federations,
    LocalDate from,
    int numberOfMatchesLost
)
```
Debe devolver todos los usuarios que, en partidas de eventos de las federaciones indicadas, a partir de la fecha dada, presenten un número de partidas perdidas mayor o igual al límite indicado en orden descendiente por número de partidas perdidas (para determinar si el usuario ha perdido la partida debe cumplirse que el instante de fin de la partida no sea nulo y que el atributo winner de la partida donde participa el jugador no sea nulo ni el propio jugador, sino su contrincante). 


## 🧩 Ejercicio 5 – Creación de pruebas unitarias para el algoritmo de recomendación de entrenamiento (2 puntos).

Se proporciona la interfaz `TrainingRecommendationAlgorithm`
que produce un conjunto de tipos de ejercicios de entrenamiento para el ususario mediante el siguiente método:
```java
Set<TrainingType> recommendTrainingsForUser(Integer userId);
```
 Concretamente, se supone que si en el conjunto de partidas del jugador, ha ganado las mismas o más de las que ha perdido no se genera ninguna recomendación (el conjunto de tipos de ejercicio entrenamiento devuelto estará vacío). Si el usuario ha ganado entre un `49.9%` y un `15%` de las partidas jugadas se le recomienda un entrenamiento básico de aperturas y cierres (el conjunto de entrenamiento contendra los tipos `OPENING` y `CLOSING`). Si el jugador gana menos el `15%` de las partidas jugadas, el tipo de entrenamiento recomendado contendrá únicamente el tipo `BASIC_RULES`.
Si el usuario no ha jugado niguna partida se le recomienda el entrenamiento de tipo `BASIC_RULES` únicamente también para iniciarse en el ajedrez.
Si el usuario tiene partidas sin ganador todavía, se considerarán perdidas (aunque el ganador sea null).
Su prueba debe ser capaz de comprobar el comportamiento y fallar para las implementaciones incorrectas del algoritmo (hay al menos una correcta). Para ello debe completar la clase `TrainingRecommendationAlgorithmTest`.
Recuerde que la prueba de ejecutarse sin hacer uso de mocks, ni Spring (`@DataJpaTest`, `@SpringBootTest`, etc.).

Además los métodos anotados con `@Test` que cree deben ser sin parámetros.
