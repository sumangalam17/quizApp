package com.sumangalam.quizApp.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.sumangalam.quizApp.Entity.Question;

@Repository
public interface QuestionDao extends JpaRepository<Question,Integer>{
    List<Question> findByCategory(String category);

    @Query(value = "SELECT * FROM question WHERE category = :category " +
               "ORDER BY RANDOM() LIMIT :noQues",
       nativeQuery = true)
    List<Question> getRandomQuestionByCategory(String category, Integer noQues, String title);
}
