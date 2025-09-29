package com.in28minutes.springboot.learnjpaandhibernate.course.springdatajpa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.in28minutes.springboot.learnjpaandhibernate.course.Course;

public interface CourseSpringDataJPARepository extends JpaRepository<Course, Long> {
	
	//As long as the property of field name in Course object matches , SQL to find will be generated 
	List<Course> findByAuthor(String author);
	
}
