---
title: Home
nav_order: 1
layout: default
---

# Back End Programming

Haaga-Helia course **SOF003AS3AE-3009 Back End Programming (English)**, spring 2027. Teacher: Jukka Juslin.

Lessons are on **Thursdays 8:00–10:45** in **classroom 4013, Pasila campus**.

| Date | Lesson |
| --- | --- |
| 21 January 2027 | Lesson |
| 28 January 2027 | Lesson |
| 4 February 2027 | Lesson |
| 11 February 2027 | Lesson |
| 18 February 2027 | Lesson |
| 25 February 2027 | No lesson |
| 4 March 2027 | Lesson |
| 11 March 2027 | Lesson |
| 18 March 2027 | Lesson |
| 25 March 2027 | No lesson |
| 1 April 2027 | Lesson |
| 8 April 2027 | Lesson |
| 15 April 2027 | Lesson |

## Stack

The example projects use **Java 21** and **Spring Boot 4.1.3** (Spring Web MVC, Thymeleaf, Spring Data JPA, Spring Security, and Spring for GraphQL). Persistence examples use an embedded H2 database unless a page says otherwise.

Build and run a project from the repository root:

```bash
cd examples/HelloForm
./mvnw spring-boot:run
```

`./mvnw -q -DskipTests package` only builds the jar. The Maven wrapper downloads Maven 3.9.16 on first use.

## Topics

- [Models and views]({{ '/models-and-views/' | relative_url }}) — [HelloForm]({{ '/hello-form/' | relative_url }}), [HelloFormValidation]({{ '/hello-form-validation/' | relative_url }})
- [JPA and databases]({{ '/jpa/' | relative_url }}) — [StudentList]({{ '/student-list/' | relative_url }}), [StudentListCrud]({{ '/student-list-crud/' | relative_url }}), [StudentListOneToMany]({{ '/student-list-one-to-many/' | relative_url }}), [customerlistJDBC]({{ '/customerlist-jdbc/' | relative_url }})
- [REST]({{ '/rest/' | relative_url }}) — [HelloRest]({{ '/hello-rest/' | relative_url }}), [StudentListRest]({{ '/student-list-rest/' | relative_url }}), [Filedemo]({{ '/filedemo/' | relative_url }}), [FiledemoDb]({{ '/filedemo-db/' | relative_url }})
- [Spring Security]({{ '/security/' | relative_url }}) — [SecurityDemo]({{ '/security-demo/' | relative_url }}), [SecureStudentList]({{ '/secure-student-list/' | relative_url }}), [SecureStudentListUser]({{ '/secure-student-list-user/' | relative_url }}), [StudentListSignup]({{ '/student-list-signup/' | relative_url }})
- [Testing]({{ '/testing/' | relative_url }}) — [HelloTest]({{ '/hello-test/' | relative_url }}), [StudentJpaTest]({{ '/student-jpa-test/' | relative_url }})
- [GraphQL]({{ '/graphql/' | relative_url }}) — [StudentListGraphQL]({{ '/student-list-graphql/' | relative_url }})
- [Deployment on Rahti and Pukki]({{ '/deployment/' | relative_url }})

## Credit

The examples are adapted from Juha Hinkula's backend-programming repository (https://github.com/Haaga-Helia-SOF003AS3A/backend-programming). Copyright 2019 Juha Hinkula, Copyright 2027 Jukka Juslin. Licensed under the MIT License; see LICENSE in this repository.
