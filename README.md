## Objetivo de la entrega
La entrega tiene como objetivo exponer una API HTTP en Java utilizando **Javalin**, cargando los datos desde un recurso JSON local (`pokemon.json`) ubicado en `src/main/resources/`, procesando peticiones `GET` con parámetros de consulta (`queryParam`) y de ruta (`pathParam`), serializando respuestas y errores en JSON con `Gson`, y controlando los códigos de estado HTTP (`200`, `400`, `404`), separando dominio, operaciones, puertos y adaptadores HTTP.

## Compilación y ejecución
En el IDE:
1. Descargar el proyecto, o clonarlo en IntelliJ u otro IDE de preferencia.
2. Recargar el proyecto Maven (`pom.xml`) para descargar las dependencias de Javalin y Gson.
3. Situarse sobre el paquete `software.ulpgc.kata4` y ejecutar la clase `Main`.

Usando la terminal:
1. Moverse a la carpeta en la que se ha almacenado la entrega: `cd kata4`
2. `mvn clean compile`
3. Ejecutar: `java -cp target/classes software.ulpgc.kata4.Main`  
   O mejor: `mvn exec:java -Dexec.mainClass="software.ulpgc.kata4.Main"`

## Dependencias y versión de JDK
Para esta cuarta kata se ha utilizado JDK 24, Maven como gestor y las librerías **Javalin** (`io.javalin:javalin`, versión `6.7.0`) para el servidor HTTP y **Gson** (`com.google.code.gson:gson`) para el parseo y la serialización JSON.

## Estructura de la entrega y clases principales  
En todas las repeticiones, la kata sigue la misma estructura:  
El proyecto sigue una Arquitectura Hexagonal dividida en las capas `application` e `infrastructure`:
- **Modelo y clase de dominio** (`Pokemon` y `PokemonCatalog`): `Pokemon` (implementado como `record` por su inmutabilidad) modela cada entrada del catálogo (`number`, `name`), y `PokemonCatalog` encapsula la lista de Pokémon y las consultas sobre ella (`first`, `last`, `at`, `findByName`, `random`).
- **Operaciones** (`Operation`, `ObtainFirstPokemonsOperation`, `ObtainLastPokemonsOperation`, `ObtainExactPokemonOperation`, `SearchPokemonOperation` y `ObtainRandomPokemonOperation`): contienen la lógica de aplicación y validación de entrada (`IllegalArgumentException` para parámetros ausentes, no numéricos o fuera de rango, y `NoSuchElementException` cuando no hay coincidencias o el catálogo está vacío).
- **Puertos** (`PokemonLoader` y `Serializer`): interfaces que definen los contratos para cargar la lista de Pokémon y serializar los objetos de salida a JSON.
- **DTOs de infraestructura** (`PokemonEntryDto`, `PokemonListResponseDto` y `ErrorResponse`): `record` auxiliares para deserializar el fichero `pokemon.json` de `resources` y estructurar las respuestas de error (`{"error": "..."}`).
- **Adaptadores** (`JsonPokemonLoader`, `JsonSerializer` y `endpoints`):
  - `JsonPokemonLoader`: carga `pokemon.json` desde `src/main/resources/` usando `getResourceAsStream`, lee el contenido con `new String(is.readAllBytes(), StandardCharsets.UTF_8)` y deserializa con `Gson` a una lista de objetos `Pokemon`.
  - `JsonSerializer`: serializa tanto resultados como mensajes de error a JSON con `Gson`.
  - `endpoints` (`Endpoint`, `PokemonListEndpoint`, `ExactPokemonEndpoint`, `SearchPokemonEndpoint` y `RandomPokemonEndpoint`): encapsulan la interacción con el `Context` de Javalin, fijan `Content-Type: application/json`, extraen los parámetros HTTP (`queryParam` o `pathParam`), ejecutan la operación correspondiente y traducen las excepciones a códigos de estado HTTP (`200`, `400`, `404`).
- **Clase `Main`**: se encarga de instanciar las dependencias, conectar las capas, registrar las rutas en Javalin (respetando el orden para que `/pokemon/first`, `/pokemon/last` y `/pokemon/random` se registren antes que `/pokemon/{id}` o `/pokemon/{name}`) y arrancar el servidor en el puerto `8080`.

## Servicio expuesto, contrato y ejemplo de entrada/salida
- **Servidor local**: `http://localhost:8080`
- **Fuente de datos**: `src/main/resources/pokemon.json`
- **Contrato**:
  - `GET /pokemon/first?n={n}`: devuelve los `n` primeros Pokémon del catálogo (`200 OK`) o error (`400 Bad Request`) si `n` falta, no es un entero o está fuera de rango.
  - `GET /pokemon/last?n={n}`: devuelve los `n` últimos Pokémon del catálogo (`200 OK`) o error (`400 Bad Request`) en los mismos casos de validación.
  - `GET /pokemon/id/{id}` / `GET /pokemon/{id}` *(Repetición 1)*: devuelve el Pokémon correspondiente al número indicado (`200 OK`), `400 Bad Request` si no es numérico o `404 Not Found` si no existe.
  - `GET /pokemon/{name}` *(Repetición 2)*: devuelve los Pokémon cuyo nombre contiene la cadena indicada (`200 OK`) o error (`404 Not Found`) si no hay coincidencias.
  - `GET /pokemon/random` *(Repetición 3)*: devuelve un Pokémon aleatorio del catálogo (`200 OK`).

**Ejemplo de JSON de entrada (`src/main/resources/pokemon.json`):**
```json
{
  "results": [
    {
      "name": "bulbasaur",
      "url": "[https://pokeapi.co/api/v2/pokemon/1/](https://pokeapi.co/api/v2/pokemon/1/)"
    },
    {
      "name": "ivysaur",
      "url": "[https://pokeapi.co/api/v2/pokemon/2/](https://pokeapi.co/api/v2/pokemon/2/)"
    }
  ]
}
```

**Ejemplo de JSON de salida (`GET /pokemon/first?n=2`):**
```json
[
  {
    "number": 1,
    "name": "bulbasaur"
  },
  {
    "number": 2,
    "name": "ivysaur"
  }
]
```

**Ejemplo de JSON de salida de Pokémon único (`GET /pokemon/random`):**
```json
{
  "number": 25,
  "name": "pikachu"
}
```

**Ejemplo de JSON de salida de error (`GET /pokemon/first?n=abc` o `GET /pokemon/zzzz`):**
```json
{
  "error": "Debe proporcionarse un número válido."
}
```

## Flujo Git usado
El flujo Git consistió durante todo el desarrollo de la kata en el salto entre dos ramas principales: master y develop. 
En la rama develop se realizaban los cambios al código, y al terminar y comprobar el correcto funcionamiento de la implementación y los casos de prueba, se hacía el merge hacia la rama principal para posteriormente hacer el push.

Cada repetición se llevó a cabo en una rama develop distinta (develop, develop2 y develop3, concretamente). Se han subido también al repositorio para facilitar la visualización de la evolución del código conforme se iban realizando las repeticiones. La última repetición comparte, evidentemente, todos los commits con la rama master, dado el merge que se realizó antes del push.

De todas formas, por si no fuese lo suficientemente claro, se ha indicado en los commits el comienzo de cada una de las repeticiones.

## Repeticiones de la kata
- Repetición 1: API con `/pokemon/first?n=...`, `/pokemon/last?n=...` y `/pokemon/{id}` (búsqueda exacta por número)
- Repetición 2: Sustitución de la búsqueda exacta por número (`ExactPokemonEndpoint`) por `/pokemon/{name}` (`SearchPokemonEndpoint`, búsqueda por subcadena en el nombre)
- Repetición 3: Incorporación del endpoint `/pokemon/random` (`RandomPokemonEndpoint`).

## Evidencias de verificación o pruebas realizadas
Se probó el código realizando verificaciones manuales con `curl.exe` en PowerShell mientras el servidor estaba en ejecución en `http://localhost:8080`, comprobando tanto el flujo normal de cada operación como los distintos escenarios de error controlados:

- **Primeros Pokémon (`200 OK`)**: `curl.exe http://localhost:8080/pokemon/first?n=5` → devuelve los 5 primeros (`id` 1 al 5: `bulbasaur` hasta `charmeleon`).
- **Últimos Pokémon (`200 OK`)**: `curl.exe http://localhost:8080/pokemon/last?n=5` → devuelve los 5 últimos (`id` 1021 al 1025: `raging-bolt` hasta `pecharunt`).
- **Pokémon aleatorio (`200 OK`)**: `curl.exe http://localhost:8080/pokemon/random` → devuelve un Pokémon distinto en cada petición (por ejemplo, `lumineon`, `rapidash`, `koraidon`). También ignora parámetros innecesarios si se envían (`?n=5` devuelve igualmente un único Pokémon aleatorio, como `natu` o `mr-mime`).
- **Parámetro `n` ausente (`400 Bad Request`)**: `curl.exe http://localhost:8080/pokemon/first` y `curl.exe http://localhost:8080/pokemon/last` → `{"error":"Debe proporcionarse un número."}`.
- **Parámetro `n` no numérico (`400 Bad Request`)**: `curl.exe http://localhost:8080/pokemon/last?n=hola` y `curl.exe http://localhost:8080/pokemon/first?n=hola` → `{"error":"Debe proporcionarse un número válido."}`.
- **Parámetro `n` fuera de rango (`400 Bad Request`)**: `n=0`, `n=10978` o `n=10238` en `/pokemon/first` y `/pokemon/last` → `{"error":"El número debe de estar entre 1 y 1025."}`.
- **Ruta inexistente (`404 Not Found`)**: `curl.exe http://localhost:8080/pokemon/` → `Endpoint GET /pokemon/ not found` (respuesta por defecto de Javalin).

A continuación se muestran los resultados de ejecución obtenidos:

**Peticiones válidas (`first`, `random` y `last`)**  
<img width="1319" height="247" alt="Captura de pantalla 2026-12-30 155326" src="https://github.com/user-attachments/assets/a1aa87ad-3a10-4a41-8c32-9b83375fa535" />  

**Peticiones inválidas: parámetro no numérico (`hola`) y fuera de rango (`0`, `10978`, `10238`)**  
<img width="1234" height="284" alt="Captura de pantalla 2026-12-30 155406" src="https://github.com/user-attachments/assets/6287b2e3-f25e-4a6c-9709-3e48ec823e55" />  

**Ruta inexistente (`/pokemon/`), parámetro ausente (`first` / `last` sin `n`) y `random` con parámetro extra (`?n=5`)**  
<img width="1197" height="247" alt="Captura de pantalla 2026-12-30 155426" src="https://github.com/user-attachments/assets/aceb978f-f774-4d4e-aab4-091b212c1dff" />  

## Enlace al vídeo explicativo  
https://drive.google.com/file/d/1D1jLodEU5p3iIS2sObVVvsDgIjNfwwkd/view?usp=sharing
