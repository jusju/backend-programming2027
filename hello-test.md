---
title: HelloTest
parent: Testing
nav_order: 1
permalink: /hello-test/
---

`GET /` returns the text `Hello World`. Two tests cover that:

- `HellotestApplicationTests` starts the Spring context and checks that `HelloController` was created.
- `WebLayerTest` starts the context without the HTTP server (`@AutoConfigureMockMvc`) and requests `/`. The status must be 200 and the body must contain `Hello World`.

Run the tests from [`examples/HelloTest`](https://github.com/jusju/backend-programming2027/tree/main/examples/HelloTest):

```bash
cd examples/HelloTest
./mvnw test
```

`./mvnw spring-boot:run` serves [http://localhost:8080/](http://localhost:8080/).
