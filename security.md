---
title: Spring Security
nav_order: 5
has_children: true
permalink: /security/
---

Spring Security is configured with a `SecurityFilterChain` bean. The old `WebSecurityConfigurerAdapter` class is not used.

`formLogin` serves the login page. `authorizeHttpRequests` decides which paths are public. Method security (`@EnableMethodSecurity`) turns on `@PreAuthorize`.

How a role is stored differs between examples:

- **In-memory users** are built with `.roles("ADMIN")`. The authority is `ROLE_ADMIN`. In a template or annotation, use `hasRole('ADMIN')`.
- **Database users** store the string `ADMIN` or `USER` and pass it to `AuthorityUtils` as-is. Use `hasAuthority('ADMIN')`. `hasRole('ADMIN')` looks for `ROLE_ADMIN` and will not match.

- [SecurityDemo]({{ '/security-demo/' | relative_url }})
- [SecureStudentList]({{ '/secure-student-list/' | relative_url }})
- [SecureStudentListUser]({{ '/secure-student-list-user/' | relative_url }})
- [StudentListSignup]({{ '/student-list-signup/' | relative_url }})
