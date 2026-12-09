---
title: SecureStudentListUser
parent: Spring Security
nav_order: 3
permalink: /secure-student-list-user/
---

The same student list, with users loaded from the database instead of memory. `AppUser` is an entity. `UserDetailServiceImpl` loads the user and builds a `UserDetails` object. Passwords in the database are BCrypt hashes.

| Username | Password | Authority stored on the user |
| --- | --- | --- |
| `user` | `user` | `USER` |
| `admin` | `admin` | `ADMIN` |

The authority is the raw role string, so the Delete link and `@PreAuthorize` use `hasAuthority('ADMIN')`.

`/css/**`, `/api/students**`, and `/h2-console/**` are public. Other requests need a login. The login page is `/login`. HTTP Basic is enabled as well, so a client such as Postman can send a username and password. CSRF is turned off for this demo. Do not copy that setting into a production application. Frame options are disabled so the H2 console can be shown.

`GET /students` and `GET /student/{id}` return JSON. `POST /students` saves a JSON student.

Run it from [`examples/SecureStudentListUser`](https://github.com/jusju/backend-programming2027/tree/main/examples/SecureStudentListUser):

```bash
cd examples/SecureStudentListUser
./mvnw spring-boot:run
```

Open [http://localhost:8080/studentlist](http://localhost:8080/studentlist).
