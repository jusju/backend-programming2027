package fi.haagahelia.course.web;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

import fi.haagahelia.course.domain.Department;
import fi.haagahelia.course.domain.DepartmentRepository;
import fi.haagahelia.course.domain.Student;
import fi.haagahelia.course.domain.StudentRepository;

@Controller
public class Mutation {

	private final DepartmentRepository departments;
	private final StudentRepository students;

	public Mutation(DepartmentRepository departments, StudentRepository students) {
		this.departments = departments;
		this.students = students;
	}

	@MutationMapping
	public Department createDepartment(@Argument String name) {
		return departments.save(new Department(name));
	}

	@MutationMapping
	public Student createStudent(@Argument String firstName, @Argument String lastName, @Argument String email) {
		return students.save(new Student(firstName, lastName, email));
	}
}
