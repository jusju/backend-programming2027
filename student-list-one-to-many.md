---
title: StudentListOneToMany
parent: JPA and databases
nav_order: 3
permalink: /student-list-one-to-many/
---

Students belong to a department. `Department` has `@OneToMany(mappedBy = "department")`. `Student` has `@ManyToOne` and a `departmentid` join column. The add and edit forms load the department list into the model so the template can render a `<select>`.

| Method and path | What it does |
| --- | --- |
| `GET /` and `GET /studentlist` | List students |
| `GET /add` | Form with a department dropdown |
| `POST /save` | Save the student |
| `GET /edit/{id}` | Edit an existing student |
| `GET /delete/{id}` | Delete a student |

SQL bind values are logged at trace level (`org.hibernate.orm.jdbc.bind`).

Run it from [`examples/StudentListOneToMany`](https://github.com/jusju/backend-programming2027/tree/main/examples/StudentListOneToMany):

```bash
cd examples/StudentListOneToMany
./mvnw spring-boot:run
```

Open [http://localhost:8080/studentlist](http://localhost:8080/studentlist).
