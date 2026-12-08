Set the following environment variables:

SPRING_PROFILES_ACTIVE (set to gcp for GCP deployment, or local for local deployment)
LOCAL_STORAGE_DIR (set to ./uploads or some other folder)
GCS_BUCKET
SERVER_PORT (e.g. 8081)
SPRING_DATASOURCE_URL (e.g. jdbc:mysql://localhost:3306/cvo_files)
SPRING_DATASOURCE_USERNAME
SPRING_DATASOURCE_PASSWORD

Flyway will automatically create the conversations table in the cvo_files database schema when the application starts up

Don't forget to create the cvo_files database schema
