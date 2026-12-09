---
title: SecureStudentList
parent: Spring Security
nav_order: 2
permalink: /secure-student-list/
---

The student list with two in-memory users:

| Username | Password | Roles |
| --- | --- | --- |
| `user` | `user` | `USER` |
| `admin` | `admin` | `USER`, `ADMIN` |

Passwords are stored with a delegating encoder (`{bcrypt}...`). CSS is public. Everything else requires a login. After login the browser goes to `/studentlist`.

Delete is limited to administrators with `@PreAuthorize("hasRole('ADMIN')")`. The Delete link in the template uses the same check, so a user logged in as `user` does not see it. Log in as `admin` to delete.

The list, add, and save mappings match the other student applications. `GET /students` and `GET /student/{id}` return JSON and also require a login.

Run it from [`examples/SecureStudentList`](https://github.com/jusju/backend-programming2027/tree/main/examples/SecureStudentList):

```bash
cd examples/SecureStudentList
./mvnw spring-boot:run
```

Open [http://localhost:8080/studentlist](http://localhost:8080/studentlist).
