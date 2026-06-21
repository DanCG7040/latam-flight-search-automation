


Los 3 casos cubren un flujo positivo simple, un flujo positivo alterno (ida y vuelta) y un flujo negativo de validación, usando como dato de entrada el campo **Ciudad de residencia** de dos registros generados (para origen y destino).

---

## TC-01 – Búsqueda exitosa de vuelo solo ida

| Campo | Detalle |
|---|---|
| **Objetivo** | Verificar que el sistema retorna resultados de vuelo válidos para una búsqueda solo ida con datos correctos. |
| **Precondición** | El usuario está en la página principal de LATAM. |
| **Datos de entrada** | Ciudad de origen = `CiudadResidencia` del registro con documento X. Ciudad de destino = `CiudadResidencia` del registro con documento Y (X ≠ Y, ciudades distintas). Fecha de salida = hoy + 30 días. |
| **Pasos** | 1. Seleccionar "Solo ida". 2. Ingresar ciudad de origen. 3. Ingresar ciudad de destino. 4. Ingresar fecha de salida. 5. Click en "Buscar". |
| **Resultado esperado** | Se muestra al menos un resultado de vuelo disponible para la ruta y fecha indicadas. |

## TC-02 – Búsqueda exitosa de vuelo ida y vuelta

| Campo | Detalle |
|---|---|
| **Objetivo** | Verificar que el sistema retorna resultados de vuelo válidos para una búsqueda ida y vuelta, incluyendo el manejo del segundo selector de fecha. |
| **Precondición** | El usuario está en la página principal de LATAM. |
| **Datos de entrada** | Mismos campos de origen/destino que TC-01. Fecha de salida = hoy + 30 días. Fecha de regreso = hoy + 37 días. |
| **Pasos** | 1. Seleccionar "Ida y vuelta". 2. Ingresar ciudad de origen. 3. Ingresar ciudad de destino. 4. Ingresar fecha de salida. 5. Ingresar fecha de regreso. 6. Click en "Buscar". |
| **Resultado esperado** | Se muestran resultados para el tramo de ida y para el tramo de regreso. |

## TC-03 – Validación: origen y destino iguales (negativo)

| Campo | Detalle |
|---|---|
| **Objetivo** | Verificar que el sistema impide o advierte cuando el usuario intenta buscar un vuelo usando la misma ciudad como origen y destino. |
| **Precondición** | El usuario está en la página principal de LATAM. |
| **Datos de entrada** | Ciudad de origen = ciudad de destino = `CiudadResidencia` de un único registro generado. |
| **Pasos** | 1. Seleccionar "Solo ida". 2. Ingresar la misma ciudad en origen y destino. 3. Intentar hacer click en "Buscar". |
| **Resultado esperado** | El sitio muestra un mensaje de validación indicando que origen y destino no pueden coincidir, y no avanza a la página de resultados. |

---

