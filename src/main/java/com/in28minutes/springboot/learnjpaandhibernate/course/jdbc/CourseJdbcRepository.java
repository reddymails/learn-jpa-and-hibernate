package com.in28minutes.springboot.learnjpaandhibernate.course.jdbc;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.in28minutes.springboot.learnjpaandhibernate.course.Course;

@Repository
public class CourseJdbcRepository {

	@Autowired
	private JdbcTemplate  jdbcTemplate;
	
	private String INSERT_QUERY = """
				insert into course(ID,NAME,AUTHOR)
					values(?,?,?);
			""";
			

	private String SELECT_QUERY = """
			SELECT * FROM course WHERE ID = ?;
		""";
	
	public void insert(Course course) {
		jdbcTemplate.update(INSERT_QUERY,course.getId(),course.getName(),course.getAuthor());
	}
	
	
	public void delete(Long courseId) {
		jdbcTemplate.update("Delete from course where ID="+ courseId);
	}
	
	public Course getData(Long courseId) {
		return jdbcTemplate.queryForObject(SELECT_QUERY,new CourseRowMapper(),courseId);
	}
	
	
	private static final class CourseRowMapper implements RowMapper<Course> {
        @Override
        public Course mapRow(ResultSet rs, int rowNum) throws SQLException {
        	Course course = new Course();
        	course.setId(rs.getLong("ID"));
        	course.setName(rs.getString("NAME"));
        	course.setAuthor(rs.getString("AUTHOR"));
            return course;
        }
    }
	
	
	
}
