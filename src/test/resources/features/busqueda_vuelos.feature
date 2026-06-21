# language: es
Característica: Búsqueda de vuelos en LATAM Airlines
  Como pasajero
  Quiero buscar vuelos disponibles
  Para poder planear mi viaje

  Antecedentes:
    Dado que Marina ha navegado hasta la página principal de LATAM Airlines

  @TC01 @positivo
  Esquema del escenario: Búsqueda exitosa de vuelo solo ida con datos generados válidos
    Dado que el registro con documento "<documentoOrigen>" indica la ciudad de origen
    Y el registro con documento "<documentoDestino>" indica la ciudad de destino
    Cuando Marina busca un vuelo solo ida desde el origen hacia el destino para una fecha futura válida
    Entonces el sitio debe mostrar al menos un resultado de vuelo disponible

    Ejemplos:
      | documentoOrigen | documentoDestino |
      | 100600002       | 100600005         |

  @TC02 @positivo
  Esquema del escenario: Búsqueda exitosa de vuelo ida y vuelta con datos generados válidos
    Dado que el registro con documento "<documentoOrigen>" indica la ciudad de origen
    Y el registro con documento "<documentoDestino>" indica la ciudad de destino
    Cuando Marina busca un vuelo de ida y vuelta desde el origen hacia el destino para fechas futuras válidas
    Entonces el sitio debe mostrar al menos un resultado de vuelo disponible

    Ejemplos:
      | documentoOrigen | documentoDestino |
      | 100600002       | 100600005         |

  @TC03 @negativo
  Esquema del escenario: Validación cuando origen y destino son la misma ciudad
    Dado que el registro con documento "<documento>" indica tanto el origen como el destino
    Cuando Marina intenta buscar un vuelo usando la misma ciudad como origen y destino
    Entonces el sitio debe mostrar un mensaje de validación indicando que el origen y destino no pueden ser iguales
    Y no debe permitir continuar con la búsqueda

    Ejemplos:
      | documento  |
      | 100600002  |
