package com.app.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.pojo.QuizQuestion;

public interface QuestionRepository extends JpaRepository<QuizQuestion, Integer>{

}
