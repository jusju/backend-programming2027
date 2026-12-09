---
title: StudentListCrud
parent: JPA and databases
nav_order: 2
permalink: /student-list-crud/
---

StudentList plus create and delete.

| Method and path | What it does |
| --- | --- |
| `GET /studentlist` and `GET /` | List students |
| `GET /add` | Empty student form |
| `POST /save` | Insert or update the posted student |
| `GET /delete/{id}` | Delete that student and return to the list |

Run it from [`examples/StudentListCrud`](https://github.com/jusju/backend-programming2027/tree/main/examples/StudentListCrud):

```bash
cd examples/StudentListCrud
./mvnw spring-boot:run
```

Open [http://localhost:8080/studentlist](http://localhost:8080/studentlist).
