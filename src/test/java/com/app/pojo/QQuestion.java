package com.app.pojo;

import com.app.dao.QuestionRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class QuizQuestionTest {

    @Autowired
    private QuestionRepository questionRepository;

    @Test
    void testQuizQuestionEntityPersistence() {
        QuizQuestion question = new QuizQuestion();
        question.setQuestion("What is Java?");
        question.setOptionA("Programming Language");
        question.setOptionB("Coffee");
        question.setOptionC("Car Brand");
        question.setOptionD("Animal");
        question.setAnswer("Programming Language");

        
        QuizQuestion saved = questionRepository.save(question);

       
        assertThat(saved.getQuestionId()).isGreaterThan(0);

       
        assertThat(saved.getQuestion()).isEqualTo("What is Java?");
        assertThat(saved.getOptionA()).isEqualTo("Programming Language");
        assertThat(saved.getOptionB()).isEqualTo("Coffee");
        assertThat(saved.getOptionC()).isEqualTo("Car Brand");
        assertThat(saved.getOptionD()).isEqualTo("Animal");
        assertThat(saved.getAnswer()).isEqualTo("Programming Language");
    }
}