---
title: StudentListRest
parent: REST
nav_order: 2
permalink: /student-list-rest/
---

Two ways to read and change students.

The hand-written `StudentRestController` maps:

| Method and path | What it does |
| --- | --- |
| `GET /students` | All students |
| `GET /students/{id}` | One student |
| `POST /students` | Create. Send JSON. |
| `PUT /students/{id}` | Replace the student with that id |
| `DELETE /students/{id}` | Delete, then return the remaining students |

Thymeleaf pages are still there: `/studentlist`, `/add`, `POST /save`, `GET /delete/{id}`.

Spring Data REST is also on the classpath, with `spring.data.rest.base-path=/api`. Repository endpoints are therefore under `/api`, separate from the controller above.

Run it from [`examples/StudentListRest`](https://github.com/jusju/backend-programming2027/tree/main/examples/StudentListRest):

```bash
cd examples/StudentListRest
./mvnw spring-boot:run
```

Try [http://localhost:8080/students](http://localhost:8080/students) and [http://localhost:8080/api](http://localhost:8080/api).
