Feature: Yo como PO quiero agendar un viaje en línea con el filtro de precios para entregar
  independencia a mis clientes

  Background:
    Given que el usuario ingresa a la pagina web "https://demo.testim.io"

  @ValidarCantidadDePasajerosYFecha
  Scenario: Validar la cantidad de pasajeros y fechas al momento de realizar un filtro
    When el usuario ingresa los datos del viaje con fecha de partida "2025-11-15", fecha de regreso "2025-11-28", 3 adultos y 2 ninos
    Then el sistema muestra la cantidad de viajeros y fechas correspondiente

  @ValidarFiltroDestino
  Scenario: Validar filtro por destino correctamente
    When el usuario aplica el filtro por el destino deseado
    Then el sistema muestra correctamente el filtro aplicado por destino