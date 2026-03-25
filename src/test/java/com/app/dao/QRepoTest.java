package com.app.dao;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.app.pojo.QuizQuestion;

class QRepoTest {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}


	@DataJpaTest
	class QuestionRepositoryTest {

	    @Autowired
	    private QuestionRepository questionRepository;

	    @Test
	    @DisplayName("save(): should persist a new QuizQuestion and generate id")
	    void save_shouldPersist() {
	        QuizQuestion q = new QuizQuestion();
	        // 👇 Replace with your real fields
	        q.setQuestion("What is 2 + 2?");
	        q.setAnswer("4");

	        QuizQuestion saved = questionRepository.save(q);

	        assertThat(saved.getQuestionId()).isNotNull();
	        assertThat(saved.getQuestion()).isEqualTo("What is 2 + 2?");
	        assertThat(saved.getAnswer()).isEqualTo("4");
	    }

	    @Test
	    @DisplayName("findById(): should return existing QuizQuestion")
	    void findById_shouldReturnEntity() {
	        QuizQuestion q = new QuizQuestion();
	        q.setQuestion("Capital of France?");
	        q.setAnswer("Paris");
	        QuizQuestion saved = questionRepository.save(q);

	        Optional<QuizQuestion> found = questionRepository.findById(saved.getQuestionId());

	        assertThat(found).isPresent();
	        assertThat(found.get().getQuestion()).isEqualTo("Capital of France?");
	        assertThat(found.get().getAnswer()).isEqualTo("Paris");
	    }

	    @Test
	    @DisplayName("findAll(): should return all saved QuizQuestions")
	    void findAll_shouldReturnAll() {
	        QuizQuestion q1 = new QuizQuestion();
	        q1.setQuestion("Q1");
	        q1.setAnswer("A1");
	        QuizQuestion q2 = new QuizQuestion();
	        q2.setQuestion("Q2");
	        q2.setAnswer("A2");

	        questionRepository.saveAll(List.of(q1, q2));

	        List<QuizQuestion> all = questionRepository.findAll();

	        assertThat(all).hasSize(2);
	        assertThat(all).extracting(QuizQuestion::getQuestion)
	                       .containsExactlyInAnyOrder("Q1", "Q2");
	    }

	    @Test
	    @DisplayName("delete(): should remove the entity")
	    void delete_shouldRemoveEntity() {
	        QuizQuestion q = new QuizQuestion();
	        q.setQuestion("To be deleted");
	        q.setAnswer("NA");
	        QuizQuestion saved = questionRepository.save(q);

	        questionRepository.delete(saved);

	        Optional<QuizQuestion> afterDelete = questionRepository.findById(saved.getQuestionId());
	        assertThat(afterDelete).isNotPresent();
	    }
	}

}
