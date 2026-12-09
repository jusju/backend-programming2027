---
title: HelloFormValidation
parent: Models and views
nav_order: 2
permalink: /hello-form-validation/
---

The same form as HelloForm, with Jakarta Bean Validation. `Message.msg` must be 5–30 characters (`@Size`) and `Message.id` is `@NotNull`. The controller takes `@Valid Message` and a `BindingResult`. If validation fails, the form is shown again and `th:errors` prints the message.

Run it from [`examples/HelloFormValidation`](https://github.com/jusju/backend-programming2027/tree/main/examples/HelloFormValidation):

```bash
cd examples/HelloFormValidation
./mvnw spring-boot:run
```

Open [http://localhost:8080/newmessage](http://localhost:8080/newmessage). Submit a message shorter than 5 characters to see the error.
