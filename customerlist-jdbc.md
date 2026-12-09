---
title: customerlistJDBC
parent: JPA and databases
nav_order: 4
permalink: /customerlist-jdbc/
---

A customer list: name and email, saved through `CustomerRepository`. The directory is still called `customerlistJDBC`, but the implementation is Spring Data JPA, not hand-written JDBC. The database is embedded H2 (`jdbc:h2:mem:customerdb`), so the project starts without MySQL or MariaDB.

Startup data is five customers. The pages are:

| Method and path | What it does |
| --- | --- |
| `GET /index` | Welcome page |
| `GET /customerlist` | Customer table |
| `GET /customerform` | Empty customer form |
| `POST /save` | Save the customer and redirect to the list |

Run it from [`examples/customerlistJDBC`](https://github.com/jusju/backend-programming2027/tree/main/examples/customerlistJDBC):

```bash
cd examples/customerlistJDBC
./mvnw spring-boot:run
```

Open [http://localhost:8080/customerlist](http://localhost:8080/customerlist).

The folder also contains `.github/workflows/deploy.yml`, a sample that copies the built jar to a host over SSH. GitHub only runs workflows stored in the repository-root `.github/workflows` directory, and the job needs the `DEPLOY_*` secrets. It is not active in this course repository.
