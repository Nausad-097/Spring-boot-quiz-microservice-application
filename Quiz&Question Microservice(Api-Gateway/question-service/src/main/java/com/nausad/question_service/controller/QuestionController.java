package com.nausad.question_service.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nausad.question_service.model.Question;
import com.nausad.question_service.model.QuestionWrapper;
import com.nausad.question_service.model.Response;
import com.nausad.question_service.service.QuestionService;
@RestController
@RequestMapping("question")
public class QuestionController {
	
	@Autowired
    QuestionService questionService;
	
	@GetMapping(value = "testing")
	public ResponseEntity<String> test() {
		return new ResponseEntity<>(questionService.test(),HttpStatus.CREATED);
	}
  @GetMapping("allQuestions")
  public ResponseEntity<List<Question>> getAllQuestions(){
      return questionService.getAllQuestions();
	//return new ResponseEntity<>(new ArrayList<>(),HttpStatus.CREATED);
  }

  @GetMapping("category/{category}")
  public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category){
     // return questionService.getQuestionsByCategory(category);
	return new ResponseEntity<>(new ArrayList<>(),HttpStatus.CREATED);
  }

  @PostMapping("add")
  public ResponseEntity<String> addQuestion(@RequestBody Question question){
     // return  questionService.addQuestion(question);
	return new ResponseEntity<>("Success",HttpStatus.CREATED);
  }

  @GetMapping("generate")
  public ResponseEntity<List<Integer>> getQuestionsForQuiz
          (@RequestParam String categoryName, @RequestParam Integer numQuestions ){
      //return questionService.getQuestionsForQuiz(categoryName, numQuestions);
	return new ResponseEntity<>(new ArrayList<>(),HttpStatus.CREATED);
  }

  @PostMapping("getQuestions")
  public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds){
      //System.out.println(environment.getProperty("local.server.port"));
      //return questionService.getQuestionsFromId(questionIds);
	return new ResponseEntity<>(new ArrayList<>(),HttpStatus.CREATED);
  }

  @PostMapping("getScore")
  public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses)
  {
      //return questionService.getScore(responses);
	return new ResponseEntity<>(1,HttpStatus.CREATED);
}


}
