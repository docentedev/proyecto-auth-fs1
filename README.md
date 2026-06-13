Proyectos en Java 25 con Gradle y Springboot

Generar un docker-compose.yml que levante postgres 17
Conecta el servicio auth con postgres
genera las siguientes capas para auh
Controller, Service, Repository
Utiliza entre el controller y el service DTOs con record
Genera la siguiente entidad para JPA
La creacion de las tablas es a partir de migraciones con Flyway (instalalo)
Ademas genera otro archivo de micracion como semilla agregando 10 usuarios con el password hasheado abcd.1234 los email seran
user1@mail.cl
user2@mail.cl
... Asi hasta los 10
user
    email: String
    password: String
    active: boolean
por defecto la entidad solo exige el email y el password, 
por defecto active es true

El password debe estar hasheado
creare en controller de AuthController con los siguientes endpoint
/login
    retorna el jwt al momento de hacer login exitosamente
/register
    retorna el jwt al momento de registrarse

el bff y el auth deben tener el mismo secret
el secret es: $&miSercreto.SuperSeguro!1988
el jwt tiene un tiempo de expiracion de 24 horas
Agrega la dependencia para crear los jwt

el bff tiene las siguientes capas
controller
services
client

implementa en el bff los siguientes enpoint
/login
    Envia las credenciales al ms auth con un un client
/register
    Envia los datos al ms auth con un client