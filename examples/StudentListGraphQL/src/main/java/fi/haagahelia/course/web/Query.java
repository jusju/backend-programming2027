package fi.haagahelia.course.web;

import java.util.ArrayList;
import java.util.List;

import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import fi.haagahelia.course.domain.Student;
import fi.haagahelia.course.domain.StudentRepository;

@Controller
public class Query {

	private final StudentRepository repository;

	public Query(StudentRepository repository) {
		this.repository = repository;
	}

	@QueryMapping
	public List<Student> students() {
		List<Student> students = new ArrayList<>();
		repository.findAll().forEach(students::add);
		return students;
	}
}
