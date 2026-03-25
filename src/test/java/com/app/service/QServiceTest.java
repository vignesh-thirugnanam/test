package com.app.service;

import com.app.dao.QuestionRepository;
import com.app.pojo.QuizQuestion;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class QuestionServiceTest {

    @Mock
    private QuestionRepository questionRepository;

    @InjectMocks
    private QuestionService questionService;

    @Test
    void addQuestion_shouldSaveAndReturnCreatedResponse() {
        // Arrange: incoming question (no id yet)
        QuizQuestion input = new QuizQuestion();
        input.setQuestion("What is 2 + 2?");
        input.setAnswer("4");

        // The repository returns a persisted entity (with id, for example)
        QuizQuestion saved = new QuizQuestion();
        saved.setQuestionId(100);
        saved.setQuestion("What is 2 + 2?");
        saved.setAnswer("4");

        when(questionRepository.save(input)).thenReturn(saved);

        // Act
        ResponseEntity<QuizQuestion> response = questionService.addQuestion(input);

        // Assert - status
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);

        // Assert - body
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getQuestionId()).isEqualTo(100);
        assertThat(response.getBody().getQuestion()).isEqualTo("What is 2 + 2?");
        assertThat(response.getBody().getAnswer()).isEqualTo("4");

        // Verify repository interaction
        ArgumentCaptor<QuizQuestion> captor = ArgumentCaptor.forClass(QuizQuestion.class);
        verify(questionRepository, times(1)).save(captor.capture());
        assertThat(captor.getValue().getQuestion()).isEqualTo("What is 2 + 2?");
        assertThat(captor.getValue().getAnswer()).isEqualTo("4");

        verifyNoMoreInteractions(questionRepository);
    }
}