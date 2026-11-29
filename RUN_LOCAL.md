1. Start Docker desktop (which will start Docker daemon)
3. If any MySQL data source (not docker container) is running, drop it.
4. Create a new, empty MySQL data source. Set user to root and pw to rootpass.
5. run: docker compose -f docker-compose.local.yaml down
6. run: docker compose -f docker-compose.local.yaml up -d
   (this will grab a MySQL image from Docker Hub if needed, and initialize it as per init/01-database.sql if ou have one)
8. credentials root / rootpass should work.
9. Create 3 schemas: person, converse, file_info

Note: after rebooting the local computer, make sure to run the Docker desktop, which will also run the Docker daemon. Then run the docker compose command again to start the MySQL container.

Also: in your IDE, make the run configuration's working directory the same as the project directory (e.g. cvo-person or cvo-file) so that the secrets.properties file for each module is found.

For cvo-person, put local database credentials in `cvo-person/secrets.properties`.
Copy `cvo-person/secrets.properties.example` to that path if it does not exist,
then update the database URL, username and password. The file is ignored by Git
and is loaded when the working directory is `cvo-person`. The imported file
supplies the datasource properties directly; environment variables such as
`SPRING_DATASOURCE_PASSWORD` can still override them.

For cvo-file, copy `cvo-file/secrets.properties.example` to
`cvo-file/secrets.properties` and update its database URL, username and password.
The file is ignored by Git and loaded when the working directory is `cvo-file`;
set the IDE run configuration's working directory accordingly. Datasource
environment variables such as `SPRING_DATASOURCE_PASSWORD` can override it.
