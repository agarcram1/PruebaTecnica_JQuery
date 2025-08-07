# language: es
Característica: Automatización de selección de fechas en JQueryUI Datepicker

  Escenario: Reserva de una cita seleccionando una fecha en el calendario
    Dado que el usuario abre la página del Datepicker
    Cuando selecciona el día 15 del mes actual
    Entonces debería ver la fecha seleccionada como el día 15 del mes actual

  Escenario: Selección de una fecha específica en un mes diferente
    Dado que el usuario abre la página del Datepicker
    Cuando selecciona el día 10 del próximo mes
    Entonces debería ver la fecha seleccionada como el día 10 del próximo mes

  Escenario: Validación de campo bloqueado
    Dado que el usuario abre la página del Datepicker
    Cuando intenta escribir una fecha manualmente
    Entonces no debería poder modificar el campo manualmente
