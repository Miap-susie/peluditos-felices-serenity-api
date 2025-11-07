Feature: Gestion integral de usuarios en Petstore para habilitar acceso y mantenimiento

  Scenario Outline: Usuario creado, consultado, actualizado, autenticado y eliminado exitosamente
    Given que la API de Petstore esta configurada
    When creo un usuario con numero de identificacion "<numero_identificacion>", nombre "<nombre>" y correo "<correo_electronico>"
    And consulto el usuario por su numero de identificacion "<numero_identificacion>"
    And actualizo el usuario "<numero_identificacion>" a numero de identificacion "<numero_identificacion>", nombre "<nombre_actualizado>" y correo "<correo_electronico_actualizado>"
    And inicio sesion con el usuario "<numero_identificacion>"
    And elimino el usuario "<numero_identificacion>"
    Then el codigo de respuesta debe ser 200

    Examples:
      | numero_identificacion | nombre | correo_electronico     | nombre_actualizado | correo_electronico_actualizado |
      | 1023456789            | Ana    | ana@example.com        | Ana Gomez          | ana.gomez@example.com          |
