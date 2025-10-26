Feature: Yo como PO quiero agendar un viaje en línea con el filtro de precios para entregar
  independencia a mis clientes

  Background:
    Given que el usuario ingresa a la pagina web "https://demo.testim.io"

  @CriticalRute
    @ValidarCantidadAPagar
  Scenario Outline: Validar el precio total a pagar deacuerdo con la cantidad de pasajeros y el precio del destino
    When el usuario ingresa los datos del viaje con fecha de partida "<fecha_partida>", fecha de regreso "<fecha_regreso>", <adultos> adultos y <ninos> ninos
    And el usuario selecciona el destino "<destino>" con el precio maximo "<precio_max>"
    Then el sistema muestra el precio total para el destino seleccionado correctamente sin descuentos

    Examples:
      | fecha_partida | fecha_regreso | adultos | ninos | destino | precio_max | precio_total |
      | 2025-11-10    | 2025-11-20    | 4       | 2     | Shenji  | 1800       | $7,623.49    |
      | 2025-12-01    | 2025-12-15    | 3       | 2     | Tongli  | 1800       | $963.20      |

  @CriticalRute
    @ValidarCompraExitosa
  Scenario Outline: Validar la correcta compra exitosa con datos validos
    When el usuario ingresa los datos del viaje con fecha de partida "<fecha_partida>", fecha de regreso "<fecha_regreso>", <adultos> adultos y <ninos> ninos
    And el usuario carga mas viajes
    And el usuario selecciona el destino "<destino>" con el precio maximo "<precio_max>"
    And completa la informacion de pago requerida con nombre "<nombre>", correo "<correo>", numero de seguridad social "<ssn>", telefono "<telefono>", codigo promocional "<codigo_promo>" y carga el archivo "<archivo>"
    Then el sistema muestra el mensaje "Destination Booked"

    Examples:
      | fecha_partida | fecha_regreso | adultos | ninos | destino  | precio_max | nombre      | correo            | ssn         | telefono     | archivo       | codigo_promo |
      | 2025-11-10    | 2025-11-20    | 2       | 1     | Madan    | 1500       | John Doe    | john@example.com  | 123-45-6789 | +34612345678 | insurance.txt | PROMO2025    |
      | 2025-12-01    | 2025-12-15    | 3       | 2     | Babahoyo | 1000       | Alice Smith | alice@example.com | 987-65-4321 | +34911223344 | tickets.pdf   | TRAVEL50     |

    #Escenarios de pruebas manuales

  @manual
  Scenario: Validar filtro color del planeta visitado
    When el usuario filtra por el color del planeta desado
    Then el sistema muestra el planeta con el color deseado por el usuario

  @manual
  Scenario: Validar el cargado exitoso de las imagenes en la pagina
    When el usuario se encuentra en el inicio de la pagina web
    Then el sistema muestra las imagenes de todos los destinos correctamente