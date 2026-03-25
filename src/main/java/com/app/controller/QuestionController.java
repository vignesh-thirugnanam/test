package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.pojo.QuizQuestion;
import com.app.service.QuestionService;

@RestController
@RequestMapping("/api/question")
public class QuestionController {
	@Autowired
	private QuestionService qService;
	
	@PostMapping
	public ResponseEntity<QuizQuestion> addQuestion(@RequestBody QuizQuestion question){
		
		return qService.addQuestion(question);
		
		
	}

}
