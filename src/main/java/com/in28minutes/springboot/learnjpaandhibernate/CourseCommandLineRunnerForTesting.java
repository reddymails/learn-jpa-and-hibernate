package com.in28minutes.springboot.learnjpaandhibernate;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.in28minutes.springboot.learnjpaandhibernate.course.Course;
import com.in28minutes.springboot.learnjpaandhibernate.course.jdbc.CourseJdbcRepository;
import com.in28minutes.springboot.learnjpaandhibernate.course.jpa.CourseJPARepository;
import com.in28minutes.springboot.learnjpaandhibernate.course.springdatajpa.CourseSpringDataJPARepository;

/**
 * @author RReddy
 *  Will run at start up.
 */
@Component
public class CourseCommandLineRunnerForTesting implements CommandLineRunner {

	@Autowired
	private CourseJdbcRepository  courseJDBCRepository;
	
	@Autowired
	private  CourseJPARepository  courseJPArepository;
	
	
	@Autowired
	private  CourseSpringDataJPARepository  courseSpringDataJPARepository;  
	
	@Override
	public void run(String... args) throws Exception {
		
		//JDBC API
		Course  course = new Course(1008L,"How to maintian Aquarium","Neel");
		courseJDBCRepository.insert(course);
		
		Course  course1 = new Course(1009L,"How to platy Cricket","Sanjay");
		courseJDBCRepository.insert(course1);
		
		courseJDBCRepository.delete(1008L);
		
		Course fromDBCourse = courseJDBCRepository.getData(1009L);
		System.out.println("fromDBCourse="+ fromDBCourse);
		
		
		//JPA API. 
		courseJPArepository.insert(new Course(1010L,"Eye on the bottom line","Ram-CFO"));
		Course courseFromDBUsingJPA = courseJPArepository.getData(1010L);
		System.out.println("courseFromDBUsingJPA="+ courseFromDBUsingJPA);
		courseJPArepository.delete(courseFromDBUsingJPA.getId());
		courseFromDBUsingJPA = courseJPArepository.getData(1010L);
		System.out.println("Steps 2 - courseFromDBUsingJPA="+ courseFromDBUsingJPA);
		
		
		// SPRING DATA JPA
		courseSpringDataJPARepository.save(new Course(1011L,"Spring Data in 5 min","Ram-CTO"));
		courseSpringDataJPARepository.save(new Course(1012L,"Finance For future  in 5 days","Ram-CTO"));
		courseSpringDataJPARepository.save(new Course(1013L,"Retire At 55","Ram-CTO"));
		List<Long> coursePrimaryKeysList = new ArrayList<Long>();
		coursePrimaryKeysList.add(1011L);
		List<Course> courseList = courseSpringDataJPARepository.findAllById(coursePrimaryKeysList);
		System.out.println("Spring data JPA ="+ courseList);
		
		courseSpringDataJPARepository.delete(courseList.get(0));
		
		courseList = courseSpringDataJPARepository.findByAuthor("Ram-CTO");
		System.out.println("Spring data FindBy Author ="+ courseList);
	}

}
