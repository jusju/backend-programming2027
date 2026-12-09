---
title: StudentListSignup
parent: Spring Security
nav_order: 4
permalink: /student-list-signup/
---

SecureStudentListUser plus a sign-up form. `/signup` and `POST /saveuser` are public. The form requires a username of 5–30 characters and a password of 7–30 characters, typed twice. If the username is already stored, the form is shown again. A new account is saved with role `USER` and a BCrypt password hash.

The seeded accounts are the same as in SecureStudentListUser: `user` / `user` and `admin` / `admin`. Delete is limited with `hasAuthority('ADMIN')`.

Run it from [`examples/StudentListSignup`](https://github.com/jusju/backend-programming2027/tree/main/examples/StudentListSignup):

```bash
cd examples/StudentListSignup
./mvnw spring-boot:run
```

Open [http://localhost:8080/signup](http://localhost:8080/signup) or [http://localhost:8080/login](http://localhost:8080/login).
