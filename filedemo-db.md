---
title: FiledemoDb
parent: REST
nav_order: 4
permalink: /filedemo-db/
---

The same upload form, but the bytes are stored in H2 on `FileModel` (`fileName`, `mimeType`, and a `@Lob` byte array). Nothing is written to `c:\temp` or to the local disk.

| Method and path | What it does |
| --- | --- |
| `GET /` | Upload form |
| `POST /upload` | Save the file and redirect to the list |
| `GET /files` | List stored files |
| `GET /file/{id}` | Download that file |

The H2 console is enabled at `/h2-console` with JDBC URL `jdbc:h2:mem:testdb`.

Run it from [`examples/FiledemoDb`](https://github.com/jusju/backend-programming2027/tree/main/examples/FiledemoDb):

```bash
cd examples/FiledemoDb
./mvnw spring-boot:run
```

Open [http://localhost:8080/](http://localhost:8080/).
