package com.quiz.quizapp.controller;

import com.quiz.quizapp.entity.Question;
import com.quiz.quizapp.entity.QuestionWrapper;
import com.quiz.quizapp.entity.Response;
import com.quiz.quizapp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
@CrossOrigin(origins = "http://localhost:3000")
public class QuizController {

    @Autowired
    QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam int numQ, @RequestParam  String title) {
        return ResponseEntity.ok(quizService.createQuiz(category, numQ, title));
    }

    @GetMapping("/play/{id}")
    public ResponseEntity<List<QuestionWrapper>> playQuiz(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.CREATED).body(quizService.getQuizQuestions(id));
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> responses) {
        return ResponseEntity.status(HttpStatus.CREATED).body(quizService.calculateResult(id, responses));
    }
}
