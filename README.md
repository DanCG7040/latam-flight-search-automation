# LATAM Flight Search Automation

Framework de automatización de pruebas UI para el módulo de búsqueda de vuelos de [latam.com](https://www.latam.com), construido con **Java + Serenity BDD + Cucumber**, usando el **patrón Screenplay**.

Desarrollado como parte de la Parte 2 de la prueba técnica de GreenSQA (cliente Latam – PoC Shift Right).

## Arquitectura

```
src/test/java/com/greensqa/latam/
├── runners/            -> Runner de JUnit + Cucumber + Serenity
├── stepdefinitions/     -> Glue code: conecta el Gherkin con el Screenplay
├── screenplay/
│   ├── tasks/           -> Acciones del actor (SRP: una responsabilidad por clase)
│   ├── questions/       -> Consultas sobre el estado de la UI
│   └── ui/              -> Localizadores (Target) de la página
└── utils/               -> Lectura de los datos generados en la Parte 1

src/test/resources/
├── features/            -> Escenarios en Gherkin (español)
└── testdata/             -> CSV de ejemplo con el formato esperado
```

**Por qué Screenplay:** separa claramente *qué hace el actor* (tasks), *qué información se consulta* (questions) y *dónde están los elementos* (ui), lo que permite añadir nuevos casos de prueba componiendo tareas existentes sin modificar las ya probadas (principio Abierto/Cerrado) y facilita pruebas unitarias de cada capa por separado (Responsabilidad Única).

## Casos de prueba implementados

Ver [`TESTCASES.md`](./TESTCASES.md) para el detalle de diseño.

| ID | Caso | Tipo |
|---|---|---|
| TC-01 | Búsqueda de vuelo solo ida con datos válidos | Positivo |
| TC-02 | Búsqueda de vuelo ida y vuelta con datos válidos | Positivo |
| TC-03 | Validación cuando origen y destino son la misma ciudad | Negativo |

## Conexión con los datos de la Parte 1

Los escenarios reciben como entrada el **número de documento** de un registro generado por el desarrollo de la Parte 1. `TestDataReader` lee ese CSV y extrae la `CiudadResidencia` correspondiente, que se usa como ciudad de origen/destino en la búsqueda.

Antes de ejecutar:

1. Genera un CSV con tu desarrollo de la Parte 1 (debe tener, como mínimo, las columnas `Documento` y `CiudadResidencia`).
2. Actualiza los números de documento en `src/test/resources/features/busqueda_vuelos.feature` (sección `Ejemplos`) para que correspondan a registros reales de tu CSV.
3. Apunta el framework a tu archivo con la propiedad del sistema:

```bash
mvn clean verify -Ddatos.generados.path=/ruta/a/tu/datos_generados.csv
```

Si no se especifica, se usa el CSV de ejemplo en `src/test/resources/testdata/datos_generados.csv` (con datos ficticios mínimos para que el proyecto sea ejecutable de inmediato).

## Requisitos previos

- JDK 11+
- Maven 3.8+
- Google Chrome instalado (el framework usa ChromeDriver vía Selenium Manager / autodownload de Serenity)

## Cómo ejecutar

```bash
mvn clean verify
```

El reporte HTML de Serenity se genera en:

```
target/site/serenity/index.html
```

## ⚠️ Importante antes de ejecutar contra el sitio real

Los localizadores en `screenplay/ui/HomePage.java` (IDs, `data-testid`, clases CSS) son **de referencia**, marcados con `// TODO: verificar selector real`. El DOM de latam.com cambia con frecuencia y depende de la región/idioma, así que es necesario:

1. Abrir https://www.latam.com en el navegador.
2. Inspeccionar con DevTools los campos de origen, destino, selector de tipo de viaje, calendario y botón de búsqueda.
3. Actualizar los selectores en `HomePage.java` con los valores reales encontrados.

Esto es deliberado: documenta el diseño completo del framework (arquitectura, datos, Gherkin, Screenplay) de forma que sea fácil de mantener, aun cuando el sitio cambie su markup.

## Principios aplicados

- **POO:** encapsulamiento de la lógica de interacción dentro de cada Task; abstracción vía la interfaz `Task`/`Question`; herencia/polimorfismo en la jerarquía Screenplay (`Performable`, `Task`, `Question`).
- **SOLID:**
  - *SRP*: cada Task hace una sola cosa (seleccionar tipo de viaje, ingresar fechas, etc.).
  - *OCP*: los casos de prueba (TC-01/02/03) se construyen componiendo tasks existentes, sin modificarlas.
  - *DIP*: los step definitions dependen de las abstracciones `Task`/`Question`, no de detalles de Selenium.
- **Patrones de diseño:** Screenplay en sí mismo combina *Builder* (métodos estáticos `from(...)`, `oneWay(...)`) y *Composite* (tasks compuestas por tasks atómicas).
