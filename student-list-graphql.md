---
title: StudentListGraphQL
parent: GraphQL
nav_order: 1
permalink: /student-list-graphql/
---

The schema is `src/main/resources/graphql/studentlist.graphqls`. `Query` and `Mutation` are Spring controllers with `@QueryMapping` and `@MutationMapping`.

```graphql
query {
  students {
    id
    firstName
    lastName
    email
    department {
      name
    }
  }
}
```

```graphql
mutation {
  createDepartment(name: "Design") {
    departmentid
    name
  }
}
```

```graphql
mutation {
  createStudent(firstName: "Ada", lastName: "Lovelace", email: "ada@example.com") {
    id
    firstName
    email
  }
}
```

Identifiers are GraphQL `ID` values because the Java fields are `Long`. Thymeleaf pages are still served at `/studentlist`, `/add`, and `GET /delete/{id}`. `GET /students` and `GET /student/{id}` return JSON.

Run it from [`examples/StudentListGraphQL`](https://github.com/jusju/backend-programming2027/tree/main/examples/StudentListGraphQL):

```bash
cd examples/StudentListGraphQL
./mvnw spring-boot:run
```

Open [http://localhost:8080/graphiql](http://localhost:8080/graphiql). The HTTP endpoint is `POST /graphql`.
