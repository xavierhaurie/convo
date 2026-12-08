Set the following environment variables:

SERVER_PORT (e.g. 8082)
SPRING_DATASOURCE_URL (e.g. jdbc:mysql://localhost:3306/cvo-persons)
SPRING_DATASOURCE_USERNAME
SPRING_DATASOURCE_PASSWORD

GATEWAY_CVO_FILE_SERVICE_URL (e.g. http://localhost:8080/files)

Don't forget to create the cvo_persons database schema

Flyway will automatically create the conversations table in the cvo_persons database schema when the application starts up

If Flyway's caching gets in the way, run this for each module:
mvn -pl cvo-conversations -am clean compile
