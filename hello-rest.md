---
title: HelloRest
parent: REST
nav_order: 1
permalink: /hello-rest/
---

`GET /hello` returns a `Message` as JSON. The optional query parameter `name` defaults to `World`. Each call gets the next id from an `AtomicLong`.

```text
GET /hello?name=Ada
{"id":1,"text":"Hello Ada"}
```

There is no database. Run it from [`examples/HelloRest`](https://github.com/jusju/backend-programming2027/tree/main/examples/HelloRest):

```bash
cd examples/HelloRest
./mvnw spring-boot:run
```

Open [http://localhost:8080/hello](http://localhost:8080/hello).
