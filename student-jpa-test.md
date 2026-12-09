---
title: StudentJpaTest
parent: Testing
nav_order: 2
permalink: /student-jpa-test/
---

The secured student list, with repository tests in `StudentRepositoryTest`.

`@DataJpaTest` starts only the JPA slice and rolls each test back. The tests use the students created at startup (John Johnson in IT, Katy Kateson in Business):

- `findByLastName("Johnson")` returns one student, John.
- A new student can be saved and then has an id.
- Changing Johnson's last name to Jackson is visible on the next query.
- Deleting Johnson leaves no Johnson row.

The web application is the secured student list. Login uses the generated form. Seeded users are `user` / `user` and `admin` / `admin`, with authorities `USER` and `ADMIN`. Delete uses `hasAuthority('ADMIN')`.

Run the tests from [`examples/StudentJpaTest`](https://github.com/jusju/backend-programming2027/tree/main/examples/StudentJpaTest):

```bash
cd examples/StudentJpaTest
./mvnw test
```

The application itself:

```bash
./mvnw spring-boot:run
```

Open [http://localhost:8080/studentlist](http://localhost:8080/studentlist).
