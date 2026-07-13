package com.abccollege.chatbot.repository;
import java.util.*; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import com.abccollege.chatbot.entity.Course;
public interface CourseRepository extends JpaRepository<Course,Long>{ Optional<Course> findByNameIgnoreCase(String name); @Query("select c from Course c where lower(c.name) like lower(concat('%',:query,'%'))") List<Course> search(@Param("query") String query); }
