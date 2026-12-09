---
title: Models and views
nav_order: 2
has_children: true
permalink: /models-and-views/
---

Thymeleaf renders HTML on the server. A controller puts a Java object in the model, and the template reads it with `th:object` and `th:field`.

- [HelloForm]({{ '/hello-form/' | relative_url }}) is a form with no checks.
- [HelloFormValidation]({{ '/hello-form-validation/' | relative_url }}) adds Bean Validation.
