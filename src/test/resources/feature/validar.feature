# language: es
# encoding: UTF-8

Característica: Ingresar a la pagina Banistmo y verificar la información actualizada

  Como usuario de la pagina bancolombia
  Quiero ingresar a la plataforma
  Para validar información actualizada

  @RegistoUtest
  @UserHistory=mitest123

  Escenario: Validación correcta de informacion actualizada

    Dado que el usuario ingresa a la página bancolombia

    Cuando ingresa a la sección corporativa luego en la sección capital inteligente y selecciona la opcion actualidad económica

    Entonces debe ver la lista de la información actualizada y validar archivo descargado.