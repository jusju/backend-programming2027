---
title: HelloForm
parent: Models and views
nav_order: 1
permalink: /hello-form/
---

A small form that posts a message and shows it back. There is no database and no validation.

`MessageController` handles `GET /newmessage` and `POST /newmessage`. The `Message` object has an id and a text field. `form.html` binds the form to that object, and `result.html` prints the submitted values.

Run it from [`examples/HelloForm`](https://github.com/jusju/backend-programming2027/tree/main/examples/HelloForm):

```bash
cd examples/HelloForm
./mvnw spring-boot:run
```

Open [http://localhost:8080/newmessage](http://localhost:8080/newmessage).
