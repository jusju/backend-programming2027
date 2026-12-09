---
title: REST
nav_order: 4
has_children: true
permalink: /rest/
---

REST controllers return the object itself. Spring MVC writes it as JSON. The same applications can still serve Thymeleaf pages.

- [HelloRest]({{ '/hello-rest/' | relative_url }}) returns one greeting.
- [StudentListRest]({{ '/student-list-rest/' | relative_url }}) is a student API, plus Spring Data REST under `/api`.
- [Filedemo]({{ '/filedemo/' | relative_url }}) stores an uploaded file on disk.
- [FiledemoDb]({{ '/filedemo-db/' | relative_url }}) stores the file bytes in H2.
