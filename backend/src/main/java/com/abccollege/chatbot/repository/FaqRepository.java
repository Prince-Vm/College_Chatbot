package com.abccollege.chatbot.repository;
import java.util.*; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import com.abccollege.chatbot.entity.Faq;
public interface FaqRepository extends JpaRepository<Faq,Long>{ @Query("select f from Faq f where lower(f.question) like lower(concat('%',:query,'%'))") List<Faq> search(@Param("query") String query); }
