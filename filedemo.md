---
title: Filedemo
parent: REST
nav_order: 3
permalink: /filedemo/
---

A multipart form uploads one file and writes it under the directory in `upload.path` (`uploads/` in the working directory). The directory is created if it is missing. Only the file name is used, so a browser path cannot be written outside that directory.

`GET /` shows the form. `POST /upload` saves the file and shows a status message. The upload limit is 128 MB.

Run it from [`examples/Filedemo`](https://github.com/jusju/backend-programming2027/tree/main/examples/Filedemo):

```bash
cd examples/Filedemo
./mvnw spring-boot:run
```

Open [http://localhost:8080/](http://localhost:8080/).
