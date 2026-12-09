---
title: JPA and databases
nav_order: 3
has_children: true
permalink: /jpa/
---

These projects use Spring Data JPA and Hibernate. An interface that extends `CrudRepository` gets `save`, `findAll`, `findById`, and `deleteById` without SQL. The database is an embedded H2 instance, created when the application starts and discarded when it stops.

The H2 console is at [http://localhost:8080/h2-console](http://localhost:8080/h2-console). Use JDBC URL `jdbc:h2:mem:testdb` (or `jdbc:h2:mem:customerdb` for the customer example), user `sa`, and an empty password.

- [StudentList]({{ '/student-list/' | relative_url }}) lists students.
- [StudentListCrud]({{ '/student-list-crud/' | relative_url }}) adds create and delete.
- [StudentListOneToMany]({{ '/student-list-one-to-many/' | relative_url }}) adds departments.
- [customerlistJDBC]({{ '/customerlist-jdbc/' | relative_url }}) is a customer list. The folder name says JDBC; the code is Spring Data JPA.
