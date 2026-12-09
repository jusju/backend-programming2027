---
title: StudentList
parent: JPA and databases
nav_order: 1
permalink: /student-list/
---

The student-list skeleton. `Student` is a JPA entity. `StudentRepository` extends `CrudRepository`. On startup a `CommandLineRunner` saves three departments (IT, Business, Law) and two students, then logs them.

The only page is the list. There is no add or delete yet.

Run it from [`examples/StudentList`](https://github.com/jusju/backend-programming2027/tree/main/examples/StudentList):

```bash
cd examples/StudentList
./mvnw spring-boot:run
```

Open [http://localhost:8080/studentlist](http://localhost:8080/studentlist). `/` shows the same page.
