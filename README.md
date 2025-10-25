# Accounts & Transactions API (Fixed Build)

## How to Run
- start docker deamon if not up
```
colima start
```
```bash

docker-compose up --build
```
- API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html

```
# Connect to the database
 docker container ls
 docker exec -it <postgres container id > psql -U pismo
```

## Notes
This build fixes `no main manifest attribute, in app.jar` by:
- Adding Spring Boot Maven Plugin `repackage` execution in `pom.xml`
- Running `spring-boot:repackage` during Docker build
