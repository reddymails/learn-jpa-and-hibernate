package com.in28minutes.springboot.learnjpaandhibernate.course.jpa;

import org.springframework.stereotype.Repository;

import com.in28minutes.springboot.learnjpaandhibernate.course.Course;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository
@Transactional
//Caused by: jakarta.persistence.TransactionRequiredException: No EntityManager with actual transaction available for current thread.
public class CourseJPARepository {

	//@Autowired  
	@PersistenceContext
	private EntityManager entityManager;

	public void insert(Course course) {
		entityManager.persist(course);
	}

	public void delete(Long courseID) {
		Course foundCourse = getData(courseID);
		entityManager.remove(foundCourse);
	}
	
	
	
	public Course getData(Long courseId) {
		Course course = entityManager.find(Course.class,courseId);
		return course;
	}

}
