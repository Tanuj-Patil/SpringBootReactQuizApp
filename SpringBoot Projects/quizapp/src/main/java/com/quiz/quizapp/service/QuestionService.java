package com.quiz.quizapp.service;

import com.quiz.quizapp.entity.Question;
import com.quiz.quizapp.repository.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionRepo questionRepo;

    public List<Question> getAllQuestions() {
        return questionRepo.findAll();
    }

    public List<Question> getByCategory(String category) {
        return questionRepo.findByCategory(category);
    }

    public Question addQuestion(Question question) {
        return questionRepo.save(question);
    }

    public List<Question> addQuestions(List<Question> questions) {
        return questionRepo.saveAll(questions);
    }

    public void deleteQuestion(Integer id) {
        questionRepo.deleteById(id);
    }

    public Question updateQuestion(Integer id, Question question) {
        Question previous = questionRepo.findById(id).get();
        if(question != null) {
            previous.setQuestionTitle(question.getQuestionTitle());
            previous.setOption1(question.getOption1());
            previous.setOption2(question.getOption2());
            previous.setOption3(question.getOption3());
            previous.setOption4(question.getOption4());
            previous.setRightAnswer(question.getRightAnswer());
            previous.setDifficultyLevel(question.getDifficultyLevel());
            previous.setCategory(question.getCategory());

            return questionRepo.save(previous);
        }
        return null;
    }

}
