---
title: SecurityDemo
parent: Spring Security
nav_order: 1
permalink: /security-demo/
---

The smallest security setup. `/` and `/home` are public. Every other request must be authenticated. The login page is `/login`, and a successful login returns to `/home`.

No user is defined in the code. On startup Spring Boot creates the user `user` and prints a generated password in the log. Look for `Using generated security password`.

`GET /hello` is the protected page. It shows the authenticated name.

Run it from [`examples/SecurityDemo`](https://github.com/jusju/backend-programming2027/tree/main/examples/SecurityDemo):

```bash
cd examples/SecurityDemo
./mvnw spring-boot:run
```

Open [http://localhost:8080/](http://localhost:8080/) and then [http://localhost:8080/hello](http://localhost:8080/hello).
