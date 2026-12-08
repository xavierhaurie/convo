Set the following environment variables:

SERVER_PORT (e.g. 8083)
SPRING_DATASOURCE_URL (e.g. jdbc:mysql://localhost:3306/cvo_conversations)
SPRING_DATASOURCE_USERNAME
SPRING_DATASOURCE_PASSWORD

GATEWAY_CVO_PERSON_SERVICE_URL (e.g. http://localhost:8080/persons)
CONVERSATION_MODEL (e.g. gpt-4.1)

Don't forget to create the cvo_conversations database schema
Flyway will automatically create the conversations table in the cvo_conversations database schema when the application starts up
