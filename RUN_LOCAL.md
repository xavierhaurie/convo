1. Start Docker desktop (which will start Docker daemon)
3. If any MySQL data source (not docker container) is running, drop it.
4. Create a new, empty MySQL data source. Set user to root and pw to rootpass.
5. run: docker compose -f docker-compose.local.yaml down
6. run: docker compose -f docker-compose.local.yaml up -d
   (this will grab a MySQL image from Docker Hub if needed, and initialize it as per init/01-database.sql if ou have one)
8. credentials root / rootpass should work.
9. Create 3 schemas: cvo_persons, cvo_conversations, cvo_files. They will get populated by Flyway when the microservices start up

Note: after rebooting the local computer, make sure to run the Docker desktop, which will also run the Docker daemon. Then run the docker compose command again to start the MySQL container.

See the CONFIG_NOTES.md files in each module, especially on setting the environment variables. There are no default values for these environment variables, so you must set them even before running locally. 

The PostMan/ directory contains a collection of API requests for testing the microservices.
