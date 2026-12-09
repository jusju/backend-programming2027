---
title: Testing
nav_order: 6
has_children: true
permalink: /testing/
---

Tests use JUnit 5 and `spring-boot-starter-test` (or the Boot 4 test starters, such as `spring-boot-starter-webmvc-test` and `spring-boot-data-jpa-test`).

- [HelloTest]({{ '/hello-test/' | relative_url }}) loads the web layer and checks the response body.
- [StudentJpaTest]({{ '/student-jpa-test/' | relative_url }}) tests a Spring Data repository with `@DataJpaTest`.
