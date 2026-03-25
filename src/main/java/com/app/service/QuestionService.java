package com.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.app.dao.QuestionRepository;
import com.app.pojo.QuizQuestion;

@Service

public class QuestionService {
	
	@Autowired
	private QuestionRepository questRepo;
	
	public ResponseEntity<QuizQuestion> addQuestion(@RequestBody QuizQuestion questions){
		QuizQuestion newQuestion=questRepo.save(questions);
		return ResponseEntity.status(HttpStatus.CREATED).body(newQuestion);
	}

}
