Feature: Signup y login de Demoblaze

  Background:
    * url urlApi
    # Usuario distinto en cada escenario, para que las pruebas se puedan repetir
    * def usuario = 'qa_' + java.util.UUID.randomUUID()
    # La web envía la clave en Base64: estos son "Clave123" e "incorrecta"
    * def clave = 'Q2xhdmUxMjM='
    * def claveMala = 'aW5jb3JyZWN0YQ=='
    * def datos = { username: '#(usuario)', password: '#(clave)' }

  Scenario: 1. Crear un usuario nuevo en signup
    Given path 'signup'
    And request datos
    When method post
    Then status 200
    * karate.write({ entrada: datos, estado: responseStatus, salida: response }, 'salidas/1-signup-nuevo.json')
    # Si se creó, la respuesta no trae errorMessage
    * def error = (response && response.errorMessage ? response.errorMessage : 'ninguno')
    * match error == 'ninguno'

  Scenario: 2. Intentar crear un usuario que ya existe
    # Primero se crea
    Given path 'signup'
    And request datos
    When method post
    Then status 200
    # Después se repite el mismo registro
    Given path 'signup'
    And request datos
    When method post
    Then status 200
    * karate.write({ entrada: datos, estado: responseStatus, salida: response }, 'salidas/2-signup-existente.json')
    And match response.errorMessage == 'This user already exist.'

  Scenario: 3. Login con usuario y clave correctos
    Given path 'signup'
    And request datos
    When method post
    Then status 200
    Given path 'login'
    And request datos
    When method post
    Then status 200
    * karate.write({ entrada: datos, estado: responseStatus, salida: response }, 'salidas/3-login-correcto.json')
    And match response contains 'Auth_token: '

  Scenario: 4. Login con clave incorrecta
    Given path 'signup'
    And request datos
    When method post
    Then status 200
    * def datosMalos = { username: '#(usuario)', password: '#(claveMala)' }
    Given path 'login'
    And request datosMalos
    When method post
    Then status 200
    * karate.write({ entrada: datosMalos, estado: responseStatus, salida: response }, 'salidas/4-login-clave-incorrecta.json')
    And match response.errorMessage == 'Wrong password.'

  Scenario: 5. Login con un usuario que no existe
    Given path 'login'
    And request datos
    When method post
    Then status 200
    * karate.write({ entrada: datos, estado: responseStatus, salida: response }, 'salidas/5-login-usuario-inexistente.json')
    And match response.errorMessage == 'User does not exist.'
